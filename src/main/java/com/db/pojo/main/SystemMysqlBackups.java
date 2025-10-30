package com.db.pojo.main;

import lombok.Data;
import java.util.Date;

@Data
public class SystemMysqlBackups {
    /** 主键id */
    private Long id;

    /** 数据库IP（默认localhost） */
    private String mysqlIp = "localhost";

    /** 数据库端口（默认3306） */
    private String mysqlPort = "3306";

    /** 数据库名称 */
    private String databaseName;

    /** 备份文件存储路径（Windows路径） */
    private String backupsPath;

    /** 备份文件名称（含.sql后缀） */
    private String backupsName;

    /** 备份命令 */
    private String mysqlCmd;

    /** 备份时间 */
    private Date createTime;

    /** 数据状态（1正常，0无效） */
    private Integer status = 1;
}