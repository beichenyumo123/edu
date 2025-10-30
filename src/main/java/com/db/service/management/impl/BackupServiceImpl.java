package com.db.service.management.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.db.mapper.BackupMapper;
import com.db.mapper.CourseMapper;
import com.db.mapper.management.*;
import com.db.pojo.*;
import com.db.pojo.main.SystemMysqlBackups;
import com.db.service.management.BackupService;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import org.apache.logging.log4j.core.jackson.MapEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.text.html.parser.Entity;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

@Slf4j
@Service
public class BackupServiceImpl implements BackupService {
    @Resource
    private BackupMapper backupsMapper;
    // 单数据库操作锁 - 确保同一时间只有一个备份/还原操作
    private final ReentrantLock databaseLock = new ReentrantLock(true); // 公平锁

    // 导出操作信号量 - 限制并发导出数量
    private final Semaphore exportSemaphore = new Semaphore(3, true); // 最大3个并发导出

    // 常量：备份文件后缀、日期格式
    private static final String SQL_SUFFIX = ".sql";
    private static final String DATE_FORMAT = "yyyyMMddHHmmss";

    @Override
    @Transactional
    public boolean insertBackupRecord(SystemMysqlBackups backup) {
        // 插入前处理
        if (backup.getCreateTime() == null) {
            backup.setCreateTime(new Date());
        }
        if (backup.getStatus() == null) {
            backup.setStatus(1); // 默认状态为正常
        }
        return backupsMapper.insert(backup) > 0;
    }

    @Override
    public List<SystemMysqlBackups> getAllNormalBackups() {
        return backupsMapper.selectAllNormalBackups();
    }

    /**
     * Windows备份核心逻辑
     */
    @Override
    public String doWindowsBackup(String winBackupPath, String dbUrl, String dbUser, String dbPwd) {

        // 尝试获取锁，避免长时间等待
        if (!databaseLock.tryLock()) {
            return "系统正在执行其他数据库操作（备份或还原），请稍后重试";
        }

        try {
            return executeBackupInternal(winBackupPath, dbUrl, dbUser, dbPwd);
        } finally {
            databaseLock.unlock();
        }


    }
    private String executeBackupInternal(String winBackupPath, String dbUrl, String dbUser, String dbPwd)
    {
        try {
            // 1. 正确解析数据库名（剔除URL参数）
            int paramIndex = dbUrl.indexOf("?");
            String dbName;
            if (paramIndex > -1) {
                dbName = dbUrl.substring(dbUrl.lastIndexOf("/") + 1, paramIndex);
            } else {
                dbName = dbUrl.substring(dbUrl.lastIndexOf("/") + 1);
            }

            // 2. 生成无特殊字符的备份文件名
            String backupFileName = dbName + "_" + DateUtil.format(new Date(), DATE_FORMAT) + SQL_SUFFIX;

            // 3. 拼接完整备份路径（确保Windows路径格式正确）
            String fullBackupPath = winBackupPath.endsWith("\\") ? winBackupPath : winBackupPath + "\\";
            String fullBackupFile = fullBackupPath + backupFileName;

            // 生成带绝对路径的备份命令（路径已用双引号包裹）
            String mysqldumpPath = "C:\\Program Files\\MySQL\\MySQL Server 9.3\\bin\\mysqldump.exe";
            StringBuilder backupCmd = new StringBuilder();
            backupCmd.append("\"").append(mysqldumpPath).append("\" ") // 路径带双引号
                    .append("-hlocalhost -P3306 -udongbo -pdongbo@886 ")
                    .append("--ignore-table=").append(dbName).append(".mysql_backups ")
                    .append(dbName)
                    .append(" > \"").append(fullBackupFile).append("\"");

            // 5. 校验并创建备份目录
            if (!FileUtil.exist(fullBackupPath)) {
                FileUtil.mkdir(fullBackupPath);
                log.info("创建备份目录：{}", fullBackupPath);
            }

            // 6. 执行命令
            String cmd = backupCmd.toString();
            log.info("执行的备份命令：{}", cmd); // 打印命令
            // 1. 构建完整的命令字符串（包含所有参数）
            String fullCmd = "cmd /c \"" + backupCmd.toString() + "\"";
            // 2. 直接将完整命令作为单个字符串执行（不拆分）
            Process process = Runtime.getRuntime().exec(fullCmd);



//            // 捕获错误流（关键：获取失败原因）
//            new Thread(() -> {
//                try (BufferedReader br = new BufferedReader(
//                        new InputStreamReader(process.getErrorStream(), StandardCharsets.UTF_8))) {
//                    String line;
//                    while ((line = br.readLine()) != null) {
//                        log.error("mysqldump错误输出：{}", line);
//                    }
//                } catch (IOException e) {
//                    log.error("读取错误流异常", e);
//                }
//            }).start();



            int exitCode = process.waitFor();
            log.info("备份命令退出码：{}", exitCode);
            // 7. 处理结果
            if (exitCode == 0) {
                SystemMysqlBackups backup = new SystemMysqlBackups();
                backup.setDatabaseName(dbName);
                backup.setBackupsPath(fullBackupPath);
                backup.setBackupsName(backupFileName);
                backup.setMysqlCmd(backupCmd.toString());

                boolean insertSuccess = insertBackupRecord(backup);
                return insertSuccess ? "备份成功：" + fullBackupFile : "备份文件生成成功，但记录插入失败";
            } else {
                log.error("备份失败，退出码：{}，命令：{}", exitCode, backupCmd);
                return "备份命令执行失败，退出码：" + exitCode;
            }
        } catch (Exception e) {
            log.error("备份异常", e);
            return "备份失败：" + e.getMessage();
        }
    }

    /**
     * Windows还原核心逻辑
     */
    @Override
    public String doWindowsRollback(Long backupId, String dbUser, String dbPwd) {

        // 尝试获取锁，避免长时间等待
        if (!databaseLock.tryLock()) {
            return "系统正在执行其他数据库操作（备份或还原），请稍后重试";
        }

        try {
            SystemMysqlBackups backup = backupsMapper.selectNormalBackupById(backupId);
            if (backup == null) {
                return "还原失败：未找到ID为" + backupId + "的有效备份记录";
            }
            return executeRollbackInternal(backup, dbUser, dbPwd);
        } finally {
            databaseLock.unlock();
        }
    }
    private String executeRollbackInternal(SystemMysqlBackups backup, String dbUser, String dbPwd)
    {
        try {

            //  校验备份文件是否存在
            String fullBackupFile = backup.getBackupsPath() + backup.getBackupsName();
            if (!FileUtil.exist(fullBackupFile)) {
                log.error("Windows还原文件不存在：{}", fullBackupFile);
                return "还原失败：备份文件不存在（" + fullBackupFile + "）";
            }

            // 生成还原命令
            String mysqlPath = "C:\\Program Files\\MySQL\\MySQL Server 9.3\\bin\\mysql.exe"; // 绝对路径
            StringBuilder rollbackCmd = new StringBuilder();
            rollbackCmd.append("\"").append(mysqlPath).append("\" ") // 路径用双引号包裹
                    .append("-hlocalhost -P3306 -u").append(dbUser)
                    .append(" -p").append(dbPwd)
                    .append(" ").append(backup.getDatabaseName())
                    .append(" < \"").append(fullBackupFile).append("\""); // 备份文件路径用双引号

            // 构建完整命令（让cmd处理带空格的路径）
            String fullCmd = "cmd /c \"" + rollbackCmd.toString() + "\"";
            log.info("执行的还原命令：{}", fullCmd);

            // 执行命令
            Process process = Runtime.getRuntime().exec(fullCmd);

            // 捕获错误流（关键：获取详细错误）
            new Thread(() -> {
                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(process.getErrorStream(), StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        log.error("mysql还原错误输出：{}", line); // 打印错误详情
                    }
                } catch (IOException e) {
                    log.error("读取还原错误流异常", e);
                }
            }).start();

            int exitCode = process.waitFor();
            log.info("还原命令退出码：{}", exitCode);

            // 5. 处理执行结果
            if (exitCode == 0) {
                log.info("Windows MySQL还原成功！文件：{}", fullBackupFile);
                return "还原成功，使用备份文件：" + fullBackupFile;
            } else {
                log.error("Windows还原命令执行失败，退出码：{}，命令：{}", exitCode, rollbackCmd);
                return "还原失败，命令执行异常";
            }
        } catch (Exception e) {
            log.error("Windows还原异常", e);
            return "还原失败：" + e.getMessage();
        }
    }

    @Autowired
    private UserManagementMapper userManagementMapper;
    @Autowired
    private AssignmentManagementMapper assignmentManagementMapper;
    @Autowired
    private ChapterManagementMapper chapterManagementMapper;
    @Autowired
    private MaterialManagementMapper materialManagementMapper;
    @Autowired
    private SubjectManagementMapper subjectManagementMapper;
    @Autowired
    private CourseMapper courseMapper;
    @Override

    public void exportExcel(HttpServletResponse response) throws IOException {

        // 导出操作可以与其他导出并发，但不能与备份/还原同时进行
        if (!exportSemaphore.tryAcquire()) {
            response.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
            response.getWriter().write("导出操作繁忙，请稍后重试");
            return;
        }

        try {
            // 检查是否有备份/还原操作在进行
            if (databaseLock.isLocked()) {
                response.setStatus(HttpServletResponse.SC_CONFLICT);
                response.getWriter().write("系统正在执行数据库维护操作，请稍后导出");
                return;
            }

            doExportExcelInternal(response);
        } finally {
            exportSemaphore.release();
        }


    }
    private void doExportExcelInternal(HttpServletResponse response) throws IOException {
        // 获取多表数据（键：表名，值：包含实体类和数据的对象）
        List<TableData> tableDataList = getTableDataList();

        ExcelWriter writer = null;
        try {
            writer = EasyExcel.write(response.getOutputStream()).build();
            int sheetIndex = 0;

            for (TableData tableData : tableDataList) {
                // 1. 创建Sheet（指定索引、表名、表头类）
                WriteSheet sheet = EasyExcel.writerSheet(sheetIndex++, tableData.getTableName())
                        .head(tableData.getEntityClass()) // 传入正确的实体类（如User.class）
                        .build();

                // 2. 写入数据（传入List集合）
                writer.write(tableData.getDataList(), sheet);
            }

        } finally {
            if (writer != null) {
                writer.finish();
            }
        }
    }

    /**
     * 封装多表数据：包含表名、实体类Class、数据列表
     */
    private List<TableData> getTableDataList() {
        List<TableData> result = new ArrayList<>();

        // 1. 用户表
        List<User> users = userManagementMapper.findAll();
        if (users == null) users = new ArrayList<>();
        result.add(new TableData("用户表", User.class, users));

        // 2. 作业表
        List<Assignment> assignments = assignmentManagementMapper.findAllAssignment();
        if (assignments == null) assignments = new ArrayList<>();
        result.add(new TableData("作业表", Assignment.class, assignments));

        // 3. 章节表
        List<Chapter> chapters = chapterManagementMapper.findAllChapter();
        if (chapters == null) chapters = new ArrayList<>();
        result.add(new TableData("章节表", Chapter.class, chapters));

        // 4. 资料表
        List<Material> materials = materialManagementMapper.findAllMaterial();
        if (materials == null) materials = new ArrayList<>();
        result.add(new TableData("资料表", Material.class, materials));

        // 5. 学科表
        List<Subject> subjects = subjectManagementMapper.findAll();
        if (subjects == null) subjects = new ArrayList<>();
        result.add(new TableData("学科表", Subject.class, subjects));

        // 6. 课程表
        List<Course> courses = courseMapper.findAll();
        if (courses == null) courses = new ArrayList<>();
        result.add(new TableData("课程表", Course.class, courses));

        return result;
    }

    /**
     * 辅助类：封装每个表的信息（表名、实体类、数据）
     */
    private static class TableData {
        private String tableName; // 表名（Sheet名称）
        private Class<?> entityClass; // 实体类Class（用于表头）
        private List<?> dataList; // 数据列表

        public TableData(String tableName, Class<?> entityClass, List<?> dataList) {
            this.tableName = tableName;
            this.entityClass = entityClass;
            this.dataList = dataList;
        }

        // getter
        public String getTableName() { return tableName; }
        public Class<?> getEntityClass() { return entityClass; }
        public List<?> getDataList() { return dataList; }
    }

}
