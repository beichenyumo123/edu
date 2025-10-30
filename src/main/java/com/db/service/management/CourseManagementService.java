package com.db.service.management;

import com.db.pojo.Chapter;
import com.db.pojo.Course;
import com.db.pojo.list.CourseList;

import java.util.List;

public interface CourseManagementService {
    List<Course> findAll();

    List<CourseList> findByName(String courseName);
    List<CourseList> findByTeacher(Integer teacherId);
    List<CourseList> findBySubject(Integer subjectId);

    List<CourseList> courseList();

    Integer update(Course course);

    Integer insertCourse(Course course);

    Integer deleteCourse(Integer courseId);

    Integer insertChapter(Chapter chapter);
}
