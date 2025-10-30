package com.db.service.management;

import com.db.pojo.Material;
import com.db.pojo.list.MaterialList;

import java.util.List;

public interface MaterialManagementService {
    List<MaterialList> findAll();
    List<MaterialList> find(Integer chapterId,String  name);
    List<MaterialList> findByName(String name);
    List<MaterialList> findByChapter(Integer chapterId);

    Integer insertMaterial(Material material);
    Integer updateMaterial(Material material);

    Integer deleteMaterial(Integer materialId);
}
