package com.db.service.management.impl;

import com.db.mapper.management.MaterialManagementMapper;
import com.db.pojo.Material;
import com.db.pojo.list.MaterialList;
import com.db.service.management.MaterialManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaterialManagementServiceImpl implements MaterialManagementService {

    @Autowired
    private MaterialManagementMapper materialMapper;
    @Override
    public List<MaterialList> findAll() {
        return materialMapper.findAll();
    }

    @Override
    public List<MaterialList> find(Integer chapterId, String name) {
        return materialMapper.find(chapterId,name);
    }

    @Override
    public List<MaterialList> findByName(String name) {
        return materialMapper.findByName(name);
    }

    @Override
    public List<MaterialList> findByChapter(Integer chapterId) {
        return materialMapper.findByChapter(chapterId);
    }

    @Override
    public Integer insertMaterial(Material material) {
        return materialMapper.insertMaterial(material);
    }

    @Override
    public Integer updateMaterial(Material material) {
        return materialMapper.updateMaterial(material);
    }

    @Override
    public Integer deleteMaterial(Integer materialId) {
        return materialMapper.deleteMaterial(materialId);
    }
}
