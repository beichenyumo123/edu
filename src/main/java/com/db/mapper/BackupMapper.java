package com.db.mapper;

import com.db.pojo.main.SystemMysqlBackups;
import org.apache.ibatis.annotations.Mapper;


import java.util.List;

@Mapper
public interface BackupMapper {
    /**
     * 插入备份记录
     */
    int insert(SystemMysqlBackups backup);

    /**
     * 查询所有正常的备份记录（按备份时间倒序）
     */
    List<SystemMysqlBackups> selectAllNormalBackups();

    /**
     * 按ID查询正常备份记录
     */
    SystemMysqlBackups selectNormalBackupById(Long id);

}
