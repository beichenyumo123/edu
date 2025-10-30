package com.db.service.management;

import com.db.pojo.Chapter;
import com.db.pojo.list.ChapterList;
import com.db.pojo.Material;

import java.util.List;

public interface ChapterManagementService {
    List<ChapterList> findAll();
    List<ChapterList> findByTitle(String title);
    List<ChapterList> findByCourse(Integer courseId);

    List<Chapter> selectAll();
    Integer insertMaterial(Material material);

    Integer updateChapter(Chapter chapter);

    Integer deleteChapter(Integer chapterId);
}
