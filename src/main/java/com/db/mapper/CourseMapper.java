package com.db.mapper;

import com.db.pojo.Course;
import com.db.pojo.Favorite;
import com.db.pojo.JoinedCourse;
import com.db.pojo.Material;
import com.db.pojo.list.CourseList;
import com.db.pojo.main.CourseDetailView;
import com.db.pojo.main.CourseView;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
@Mapper
public interface CourseMapper {
    @Select("SELECT * FROM courses")
    List<Course> findAll();

    @Select("SELECT course_id, course_name, courses.description, " +
            "users.real_name AS teacherName, users.user_id AS teacherId, subjects.subject_name, subjects.subject_id," +
            "thumbnail_url " +
            "FROM courses " +
            "LEFT JOIN users ON courses.teacher_id = users.user_id " +
            "JOIN subjects ON courses.subject_id = subjects.subject_id")
    List<CourseList> courseList();



    @Select("SELECT course_id, course_name, courses.description, " +
            "users.real_name AS teacherName, users.user_id AS teacherId, subjects.subject_name, subjects.subject_id," +
            "thumbnail_url " +
            "FROM courses " +
            "LEFT JOIN users ON courses.teacher_id = users.user_id " +
            "JOIN subjects ON courses.subject_id = subjects.subject_id " +
            "WHERE course_name LIKE CONCAT(#{courseName},'%')")
    List<CourseList> findByName(String courseName);

    @Select("SELECT course_id, course_name, courses.description, " +
            "users.real_name AS teacherName, users.user_id AS teacherId, subjects.subject_name, subjects.subject_id," +
            "thumbnail_url " +
            "FROM courses " +
            "JOIN users ON courses.teacher_id = users.user_id AND users.user_id=#{teacherId} " +
            "JOIN subjects ON courses.subject_id = subjects.subject_id")
    List<CourseList> findByTeacher(Integer teacherId);



    @Select("SELECT course_id, course_name, courses.description, " +
            "users.real_name AS teacherName, users.user_id AS teacherId, subjects.subject_name, subjects.subject_id," +
            "thumbnail_url " +
            "FROM courses " +
            "JOIN users ON courses.teacher_id = users.user_id " +
            "JOIN subjects ON courses.subject_id = subjects.subject_id AND subjects.subject_id=#{subjectId}")
    List<CourseList> findBySubject(Integer subjectId);



    @Select("SELECT * FROM courses WHERE course_id=#{id}")
    Course findById(Integer id);


    Integer updateCourse(Course course);

    @Insert("INSERT INTO courses(course_name, description, teacher_id, subject_id, thumbnail_url) VALUES " +
            "(#{courseName},#{description},#{teacherId},#{subjectId},#{thumbnailUrl})")
    Integer insertCourse(Course course);

    @Delete("DELETE FROM courses WHERE course_id=#{courseId}")
    Integer deleteCourse(Integer courseId);
    //
    @Select("SELECT * FROM course_list")
    List<CourseView> courseViewList();

    @Select("SELECT * FROM course_detail_view WHERE course_id=#{courseId}")
    List<CourseDetailView> courseDetailView(Integer courseId);

    @Select("SELECT * FROM course_list WHERE course_name LIKE CONCAT('%',#{name},'%')")
    List<CourseView> selectCourse(String name);

    @Select("SELECT course_id, course_name, thumbnail_url, teacher_name FROM favorite_course_list WHERE user_id=#{userId}")
    List<CourseView> selectFavoriteCourse(Integer userId);

    @Insert("INSERT INTO joined_course(course_id, student_id) VALUES (#{courseId},#{userId})")
    Integer joinCourse(Integer userId,Integer courseId);

    @Select("SELECT course_id FROM joined_course WHERE course_id=#{courseId} AND student_id=#{studentId}")
    Integer selectJoinedCourseByCourseAndStudent(Integer studentId,Integer courseId);

    @Delete("DELETE FROM joined_course WHERE course_id=#{courseId} AND student_id=#{userId}")
    Integer quitCourse(Integer userId,Integer courseId);

    @Select("SELECT * FROM joined_course WHERE student_id=#{userId} AND course_id=#{courseId}")
    JoinedCourse checkJoin(Integer userId, Integer courseId);

    @Select("SELECT * FROM favorites WHERE course_id=#{courseId} AND user_id=#{userId}")
    Favorite checkFavorite(Integer userId, Integer courseId);

    @Select("SELECT * FROM course_list WHERE course_id=#{courseId}")
    CourseView selectCourseById(Integer courseId);

    @Select("SELECT course_id,course_name FROM courses WHERE teacher_id=#{teacherId}")
    List<Course> selectCourseByTeacher(Integer teacherId);


    @Select("SELECT courses.course_id,course_name FROM courses " +
            "JOIN joined_course ON courses.course_id = joined_course.course_id " +
            "WHERE student_id=#{userId}")
    List<Course> selectJoinedCourse(Integer userId);

}
