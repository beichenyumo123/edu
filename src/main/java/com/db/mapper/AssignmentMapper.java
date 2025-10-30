package com.db.mapper;

import com.db.pojo.Assignment;
import com.db.pojo.main.AssignmentView;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;


import java.util.List;
@Mapper
public interface AssignmentMapper {

    @Select("SELECT * FROM assignments_list WHERE student_id=#{studentId}")
    List<AssignmentView> findAssignmentList(Integer studentId);

    @Select("SELECT * FROM assignments_list_teacher WHERE teacher_id=#{teacherId}")
    List<Assignment> findAssignmentByTeacher(Integer teacherId);

    @Insert("INSERT INTO assignments(course_id, title, description, deadline, attachment_url) VALUES " +
            "(#{courseId},#{title},#{description},#{deadline},#{attachmentUrl})")
    Integer addAssignment(Assignment assignment);

    @Select("SELECT * FROM assignments WHERE assignment_id=#{assignmentId}")
    Assignment findAssignmentById(Integer assignmentId);
}
