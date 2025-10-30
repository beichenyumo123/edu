package com.db.mapper.management;

import com.db.pojo.Material;

import com.db.pojo.list.MaterialList;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
@Mapper
public interface MaterialManagementMapper {

    @Select("SELECT * FROM materials")
    List<Material> findAllMaterial();

    @Select("SELECT material_id,chapters.chapter_id,chapter_title,material_type,title,url " +
            "FROM materials " +
            "LEFT JOIN chapters ON materials.chapter_id = chapters.chapter_id")
    List<MaterialList> findAll();

    @Select("SELECT material_id,chapters.chapter_id,chapter_title,material_type,title,url " +
            "FROM materials " +
            "LEFT JOIN chapters ON materials.chapter_id = chapters.chapter_id " +
            "WHERE title LIKE CONCAT(#{name},'%')")
    List<MaterialList> findByName(String name);

    @Select("SELECT material_id,chapters.chapter_id,chapter_title,material_type,title,url " +
            "FROM materials " +
            "LEFT JOIN chapters ON materials.chapter_id = chapters.chapter_id " +
            "WHERE materials.chapter_id=#{chapterId}")
    List<MaterialList> findByChapter(Integer chapterId);

    @Select("SELECT material_id,chapters.chapter_id,chapter_title,material_type,title,url " +
            "FROM materials " +
            "LEFT JOIN chapters ON materials.chapter_id = chapters.chapter_id " +
            "WHERE materials.chapter_id=#{chapterId} AND title LIKE CONCAT(#{name},'%')")
    List<MaterialList> find(Integer chapterId,String name);

    @Insert("INSERT INTO materials(chapter_id, material_type, title, url) " +
            "VALUES (#{chapterId},#{materialType},#{title},#{url})")
    Integer insertMaterial(Material material);

    //更新
    Integer updateMaterial(Material material);

    @Delete("DELETE FROM materials where material_id=#{materialId}")
    Integer deleteMaterial(Integer materialId);

}
