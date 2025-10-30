package com.db.controller.management;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckRole;
import com.db.pojo.Chapter;
import com.db.pojo.Course;
import com.db.pojo.list.CourseList;
import com.db.pojo.PageResult;
import com.db.pojo.Result;
import com.db.service.management.CourseManagementService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@SaCheckLogin
@SaCheckRole("admin")
@RequestMapping("api/management/course")
public class CourseManagementController {

    @Autowired
    private CourseManagementService courseManagementService;

    @PostMapping("/insertChapter")
    public Result<Object> insertChapter(@RequestBody Chapter chapter)
    {
        try{
            return Result.success(courseManagementService.insertChapter(chapter));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    @GetMapping("/findAll")
    public Result<List<Course>> findAll()
    {
        try {
            return Result.success(courseManagementService.findAll());
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/list")
    public Result<PageResult<CourseList>> courseList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    )
    {
        return Result.handlePagination(pageNum,pageSize,
                ()->courseManagementService.courseList());
    }

    @GetMapping("/select")
    public Result<PageResult<CourseList>> findByName(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam String courseName
    )
    {
        return Result.handlePagination(pageNum, pageSize,
                () -> courseManagementService.findByName(courseName));
    }

    @GetMapping("/selectBySubject")
    public Result<PageResult<CourseList>> findBySubject(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam Integer subjectId
    )
    {
        return Result.handlePagination(pageNum, pageSize,
                () -> courseManagementService.findBySubject(subjectId));
    }

    @GetMapping("/selectByTeacher")
    public Result<PageResult<CourseList>> findByTeacher(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam Integer teacherId
    )
    {
        return Result.handlePagination(pageNum, pageSize,
                () -> courseManagementService.findByTeacher(teacherId));
    }

    @PutMapping("/update")
    public Result<Course> update(@RequestBody Course course)
    {
       // System.out.println(course);
        try {
            courseManagementService.update(course);
            return Result.success(null);
        } catch (Exception e) {
            return Result.error("ERROR:"+e.getMessage());
        }
    }

    @PostMapping("/insert")
    public Result<Course> insertCourse(@RequestBody Course course)
    {
        try{
            if(courseManagementService.insertCourse(course)==1)
            {
                return Result.success(null);
            }
            else {
                return Result.error("ERROR");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{courseId}")
    public Result<Course> deleteCourse(@PathVariable Integer courseId)
    {
        try{
            courseManagementService.deleteCourse(courseId);
            return Result.success(null);

        } catch (Exception e) {
            return Result.error("ERROR:"+e.getMessage());
        }
    }

}
