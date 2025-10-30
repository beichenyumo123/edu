package com.db.controller.management;


import com.db.pojo.PageResult;
import com.db.pojo.Result;
import com.db.pojo.main.SystemMysqlBackups;
import com.db.service.management.BackupService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;


import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
//@SaCheckLogin
@RequestMapping("/api/backup")
public class BackupController {

    // 从配置文件读取参数
    @Value("${spring.datasource.username}")
    private String dbUser;

    @Value("${spring.datasource.password}")
    private String dbPwd;

    @Value("${spring.datasource.url}")
    private String dbUrl;

    @Value("${spring.datasource.win-backup-path}")
    private String winBackupPath;

    @Autowired
    private BackupService backupsService;

    /**
     * 查询所有正常备份记录
     */

    @GetMapping("/list")
    public Result<PageResult<SystemMysqlBackups>> getBackupList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        return Result.handlePagination(pageNum,pageSize,()->
                backupsService.getAllNormalBackups());
    }

    @PostMapping("/export-excel")
    public void exportExcel(HttpServletResponse response)
    {
        try {
            // 设置响应头
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("备份记录", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-Disposition", "attachment;filename*=UTF-8''" + fileName + ".xlsx");

            // 调用服务层导出
            backupsService.exportExcel(response);

        } catch (Exception e) {
            // 关键修复：检查响应是否已提交，避免调用reset()
            if (!response.isCommitted()) {
                try {
                    response.setContentType("application/json");
                    response.setCharacterEncoding("utf-8");
                    Map<String, Object> errorMap = new HashMap<>();
                    errorMap.put("code", 500);
                    errorMap.put("msg", "导出失败：" + e.getMessage());
                    response.getWriter().write(new ObjectMapper().writeValueAsString(errorMap));
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            } else {
                // 响应已提交，无法返回JSON，只能打印日志
                log.error("导出失败（响应已提交）：", e);
            }
        }
    }

    /**
     * 执行Windows备份
     */

    @PostMapping("/do-backup")
    public Result<String> doBackup() {
        try{
            return Result.success(backupsService.doWindowsBackup(winBackupPath, dbUrl, dbUser, dbPwd));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }

    }

    /**
     * 执行Windows还原（按备份ID）
     */

    @PostMapping("/do-rollback/{backupId}")
    public Result<String> doRollback(@PathVariable Long backupId) {
        try {
            return Result.success(backupsService.doWindowsRollback(backupId, dbUser, dbPwd));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }



}
