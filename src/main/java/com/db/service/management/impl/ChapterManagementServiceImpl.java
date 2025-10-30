package com.db.service.management.impl;

import com.db.mapper.management.ChapterManagementMapper;
import com.db.pojo.Chapter;
import com.db.pojo.list.ChapterList;
import com.db.pojo.Material;
import com.db.service.management.ChapterManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChapterManagementServiceImpl implements ChapterManagementService {

    @Autowired
    private ChapterManagementMapper chapterMapper;

    @Override
    public List<ChapterList> findByCourse(Integer courseId)
    {
        return chapterMapper.findByCourse(courseId);
    }
    @Override
    public List<ChapterList> findAll() {
        return chapterMapper.findAll();
    }

    @Override
    public List<ChapterList> findByTitle(String title) {
        return chapterMapper.findByTitle(title);
    }

    @Override
    public Integer updateChapter(Chapter chapter) {
        return chapterMapper.updateChapter(chapter);
    }

    @Override
    public Integer deleteChapter(Integer chapterId) {
        return chapterMapper.deleteChapter(chapterId);
    }

    @Override
    public  Integer insertMaterial(Material material)
    {
        return chapterMapper.insertMaterial(material);
    }

    @Override
    public List<Chapter> selectAll()
    {
        return chapterMapper.selectAll();
    }
}
