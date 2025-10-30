package com.db.mapper.management;

import com.db.pojo.Chapter;
import com.db.pojo.list.ChapterList;
import com.db.pojo.Material;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ChapterManagementMapper {
    @Select("SELECT chapter_id,courses.course_id, courses.course_name,chapter_title, chapter_order " +
            "FROM chapters " +
            "LEFT JOIN courses ON chapters.course_id = courses.course_id")
    List<ChapterList> findAll();

    @Select("SELECT * FROM chapters")
    List<Chapter> findAllChapter();

    @Select("SELECT chapter_id,courses.course_id,  courses.course_name,chapter_title, chapter_order " +
            "FROM chapters " +
            "LEFT JOIN courses ON chapters.course_id = courses.course_id " +
            "WHERE chapter_title LIKE CONCAT(#{chapterTitle},'%')")
    List<ChapterList> findByTitle(String chapterTitle);

    @Select("SELECT chapter_id,courses.course_id,  courses.course_name,chapter_title, chapter_order " +
            "FROM chapters " +
            "LEFT JOIN courses ON chapters.course_id = courses.course_id " +
            "WHERE courses.course_id=#{courseId}")
    List<ChapterList> findByCourse(Integer courseId);

    @Delete("DELETE FROM chapters WHERE chapter_id=#{chapterId}")
    Integer deleteChapter(Integer chapterId);

    @Insert("INSERT INTO materials(chapter_id, material_type, title, url) VALUES " +
            "(#{chapterId},#{materialType},#{title},#{url})")
    Integer insertMaterial(Material material);

    @Select("SELECT * FROM chapters")
    List<Chapter> selectAll();

    Integer updateChapter(Chapter chapter);

    @Insert("INSERT INTO chapters(course_id, chapter_title, chapter_order) VALUES (#{courseId},#{chapterTitle},#{chapterOrder})")
    Integer insertChapter(Chapter chapter);
}
