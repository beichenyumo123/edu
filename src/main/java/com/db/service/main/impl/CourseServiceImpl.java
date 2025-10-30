package com.db.service.main.impl;

import com.db.mapper.CourseMapper;
import com.db.mapper.FavoriteMapper;
import com.db.mapper.MaterialMapper;
import com.db.pojo.Course;
import com.db.pojo.Favorite;
import com.db.pojo.JoinedCourse;
import com.db.pojo.Material;
import com.db.pojo.main.CourseDetailView;
import com.db.pojo.main.CourseView;
import com.db.service.main.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    @Autowired
    private CourseMapper courseMapper;
    @Autowired
    MaterialMapper materialMapper;
    @Autowired
    FavoriteMapper favoriteMapper;
    @Override
    public List<CourseView> courseViewList() {
        return courseMapper.courseViewList();
    }

    @Override
    public List<CourseDetailView> courseDetailView(Integer courseId) {
        return courseMapper.courseDetailView(courseId);
    }

    @Override
    public List<Material> getMaterial(Integer chapterId) {
        return materialMapper.getMaterial(chapterId);
    }

    @Override
    @Transactional
    public Integer collectCourse(Integer userId, Integer courseId) {
        if(favoriteMapper.selectFavoriteByUserAndCourse(userId, courseId)!=null)
        {
            return 1;
        }

        try{
            return favoriteMapper.collectCourse(userId, courseId);
        } catch (DuplicateKeyException e) {
            // 捕获唯一索引冲突异常（并发插入时可能触发）
            return 1; // 视为成功（已存在）
        }
    }

    @Override
    @Transactional
    public Integer dropCourse(Integer userId, Integer courseId) {
        return favoriteMapper.dropCourse(userId, courseId);
    }

    @Override
    public List<CourseView> selectCourse(String name) {
        return courseMapper.selectCourse(name);
    }

    @Override
    @Transactional
    public Integer joinCourse(Integer userId, Integer courseId) {
        if(courseMapper.selectJoinedCourseByCourseAndStudent(userId, courseId)!=null)
        {
            return 1;
        }

        try{
            return courseMapper.joinCourse(userId, courseId);
        } catch (DuplicateKeyException e) {
            // 捕获唯一索引冲突异常（并发插入时可能触发）
            return 1; // 视为成功（已存在）
        }

    }

    @Override
    @Transactional
    public Integer quitCourse(Integer userId, Integer courseId) {
        return courseMapper.quitCourse(userId, courseId);
    }

    @Override
    public JoinedCourse checkJoin(Integer userId, Integer courseId) {
        return courseMapper.checkJoin(userId, courseId);
    }

    @Override
    public Favorite checkFavorite(Integer userId, Integer courseId) {
        return courseMapper.checkFavorite(userId, courseId);
    }

    @Override
    public CourseView selectCourseById(Integer courseId) {
        return courseMapper.selectCourseById(courseId);
    }

    @Override
    public List<CourseView> selectFavoriteCourse(Integer userId) {
        return courseMapper.selectFavoriteCourse(userId);
    }

    @Override
    public List<Course> selectCourseByTeacher(Integer teacherId) {
        return courseMapper.selectCourseByTeacher(teacherId);
    }

    @Override
    public Integer createCourse(Course course) {
        return courseMapper.insertCourse(course);
    }

    @Override
    public Course getCourseById(Integer courseId) {
        return courseMapper.findById(courseId);
    }
}
