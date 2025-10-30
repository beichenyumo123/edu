package com.db.service.management.impl;

import com.db.mapper.CourseMapper;
import com.db.mapper.management.ChapterManagementMapper;
import com.db.pojo.Chapter;
import com.db.pojo.Course;
import com.db.pojo.list.CourseList;
import com.db.service.management.CourseManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseManagementServiceImpl implements CourseManagementService {

    @Autowired
    private CourseMapper courseMapper;
    @Autowired
    private ChapterManagementMapper chapterManagementMapper;
    @Override
    public List<CourseList> courseList()
    {
        return courseMapper.courseList();
    }
    @Override
    public List<Course> findAll() {
        return courseMapper.findAll();
    }

    @Override
    public List<CourseList> findBySubject(Integer subjectId) {
        return courseMapper.findBySubject(subjectId);
    }

    @Override
    public List<CourseList> findByName(String courseName) {
        return courseMapper.findByName(courseName);
    }

    @Override
    public List<CourseList> findByTeacher(Integer teacherId) {
        return courseMapper.findByTeacher(teacherId);
    }

    @Override
    public Integer update(Course course) {
        return courseMapper.updateCourse(course);
    }


    @Override
    public Integer deleteCourse(Integer courseId) {
        return courseMapper.deleteCourse(courseId);
    }

    @Override
    public Integer insertCourse(Course course)
    {
        return courseMapper.insertCourse(course);
    }

    @Override
    public Integer insertChapter(Chapter chapter) {

        return chapterManagementMapper.insertChapter(chapter);
    }
}
