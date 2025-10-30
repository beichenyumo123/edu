package com.db.mapper.management;

import com.db.pojo.Assignment;
import com.db.pojo.list.AssignmentList;
import org.apache.ibatis.annotations.*;

import java.sql.Timestamp;
import java.util.List;
@Mapper
public interface AssignmentManagementMapper {

    @Select("SELECT * FROM assignments")
    List<Assignment> findAllAssignment();

    @Select("SELECT assignment_id, courses.course_name, courses.course_id, " +
            "assignments.title,assignments.description, assignments.deadline, assignments.attachment_url " +
            "FROM assignments " +
            "LEFT JOIN courses ON assignments.course_id = courses.course_id")
    List<AssignmentList> findAll();

    @Select("SELECT assignment_id, courses.course_name, courses.course_id, " +
            "assignments.title,assignments.description, assignments.deadline, assignments.attachment_url " +
            "FROM assignments " +
            "LEFT JOIN courses ON assignments.course_id = courses.course_id "+
            "WHERE assignments.deadline < #{time}")
    List<AssignmentList> isPassed(Timestamp time);
    @Select("SELECT assignment_id, courses.course_name, courses.course_id, " +
            "assignments.title,assignments.description, assignments.deadline, assignments.attachment_url " +
            "FROM assignments " +
            "LEFT JOIN courses ON assignments.course_id = courses.course_id "+
            "WHERE assignments.deadline > #{time}")
    List<AssignmentList> notPassed(Timestamp time);

    @Select("SELECT assignment_id, courses.course_name, courses.course_id, " +
            "assignments.title,assignments.description, assignments.deadline, assignments.attachment_url " +
            "FROM assignments " +
            "LEFT JOIN courses ON assignments.course_id = courses.course_id " +
            "WHERE title LIKE CONCAT(#{title},'%')")
    List<AssignmentList> findByTitle(String title);

    @Insert("INSERT INTO assignments (course_id, title, description, deadline, attachment_url) VALUES " +
            "(#{courseId},#{title},#{description},#{deadline},#{attachmentUrl})")
    Integer insertAssignment(Assignment assignment);

    Integer updateAssignment(Assignment assignment);

    @Delete("DELETE FROM assignments where assignment_id = #{assignmentId}")
    Integer deleteAssignment(Integer assignmentId);

}
