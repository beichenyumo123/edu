package com.db.service.management;

import com.db.pojo.main.SystemMysqlBackups;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

public interface BackupService {
    /**
     * 插入备份记录
     */
    boolean insertBackupRecord(SystemMysqlBackups backup);

    /**
     * 查询所有正常备份
     */
    List<SystemMysqlBackups> getAllNormalBackups();

    /**
     * Windows环境下执行数据库备份
     */
    String doWindowsBackup(String winBackupPath, String dbUrl, String dbUser, String dbPwd);

    /**
     * Windows环境下执行数据库还原（按备份ID）
     */
    String doWindowsRollback(Long backupId, String dbUser, String dbPwd);

    void exportExcel(HttpServletResponse response) throws IOException;
}
