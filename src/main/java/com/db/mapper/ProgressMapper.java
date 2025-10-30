package com.db.mapper;

import com.db.pojo.Progress;
import com.db.pojo.main.CourseProgress;
import com.db.pojo.main.MaterialDetail;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ProgressMapper {
    @Insert("INSERT INTO progress(user_id, material_id, is_completed) VALUES (" +
            "#{userId},#{materialId},#{isCompleted})")
    Integer insertProgress(Progress progress);


    @Select("SELECT * FROM progress WHERE user_id=#{userId} AND material_id=#{materialId}")
    Progress selectProgressByMaterialAndUser(Integer userId,Integer materialId);

    @Select("SELECT is_completed FROM progress WHERE user_id=#{userId} AND material_id=#{materialId}")
    Progress getProgress(Integer userId,Integer materialId);

    @Select("SELECT * FROM course_progress WHERE user_id=#{userId} AND course_id=#{courseId}")
    CourseProgress getCourseProgress(Integer userId,Integer courseId);

    @Select("SELECT  material_id, material_title, url FROM material_finished WHERE course_id=#{courseId} AND user_id=#{userId}")
    List<MaterialDetail> getFinishedMaterial(Integer userId, Integer courseId);

    @Select("SELECT material_id, material_title, url FROM material_unfinished WHERE user_id=#{userId} AND course_id=#{courseId}")
    List<MaterialDetail> getUnfinishedMaterial(Integer userId,Integer courseId);

}
