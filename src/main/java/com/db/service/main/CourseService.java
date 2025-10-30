package com.db.service.main;

import com.db.pojo.Course;
import com.db.pojo.Favorite;
import com.db.pojo.JoinedCourse;
import com.db.pojo.Material;
import com.db.pojo.main.CourseDetailView;
import com.db.pojo.main.CourseView;

import java.util.List;

public interface CourseService {
    List<CourseView> courseViewList();

    List<CourseDetailView> courseDetailView(Integer courseId);

    List<Material> getMaterial(Integer chapterId);

    Integer collectCourse(Integer userId,Integer courseId);

    Integer dropCourse(Integer userId,Integer courseId);

    List<CourseView> selectCourse(String name);

    Integer joinCourse(Integer userId,Integer courseId);

    Integer quitCourse(Integer userId,Integer courseId);

    JoinedCourse checkJoin(Integer userId, Integer courseId);

    Favorite checkFavorite(Integer userId, Integer courseId);

    CourseView selectCourseById(Integer courseId);

    List<CourseView> selectFavoriteCourse(Integer userId);

    List<Course> selectCourseByTeacher(Integer teacherId);

    Integer createCourse(Course course);

    Course getCourseById(Integer courseId);
}
