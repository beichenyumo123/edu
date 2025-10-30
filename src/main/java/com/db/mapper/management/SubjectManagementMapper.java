package com.db.mapper.management;

import com.db.pojo.Course;
import com.db.pojo.Subject;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SubjectManagementMapper {

    @Select("select * from subjects order by subject_id")
    List<Subject> findAll();

    @Select("SELECT * FROM subjects WHERE subject_name LIKE concat(#{name},'%')")
    List<Subject> findByName(String name);

    @Delete("DELETE FROM subjects WHERE subject_id=#{subjectId}")
    Integer deleteById(Integer subjectId);

    //更新
    Integer updateSubject(Subject subject);

    @Insert("INSERT INTO subjects(subject_id,subject_name) VALUES (#{subjectId},#{subjectName})")
    Integer insert(Subject subject);

    Subject findById(Integer id);

    @Insert("insert into courses(course_name, description, teacher_id, subject_id, thumbnail_url) VALUES " +
            "(#{courseName},#{description},#{teacherId},#{subjectId},#{thumbnailUrl})")
    Integer insertCourse(Course course);

}
