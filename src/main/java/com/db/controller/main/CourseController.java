package com.db.controller.main;


import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckRole;
import com.db.pojo.*;
import com.db.pojo.main.CourseDetailView;
import com.db.pojo.main.CourseView;
import com.db.service.main.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@SaCheckLogin
@RequestMapping("api/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/basic/{courseId}")
    public Result<CourseView> courseBasicInfo(
            @PathVariable Integer courseId)
    {

        return Result.success(courseService.selectCourseById(courseId));
    }
    @GetMapping("/list")
    public Result<PageResult<CourseView>> courseViewList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Boolean isFavorite,
            @RequestParam(required = false) Integer userId
    )
    {
        if(isFavorite!=null)
        {
            log.info("收藏：");
            return Result.handlePagination(pageNum,pageSize,()->
                courseService.selectFavoriteCourse(userId));
        }
        else
        {
            if(name==null)
            {
                return Result.handlePagination(pageNum, pageSize, ()->courseService.courseViewList());
            }
            else
            {
                return Result.handlePagination(pageNum,pageSize,()->
                        courseService.selectCourse(name));
            }
        }
    }

    @GetMapping("/detail/{courseId}")
    public Result<PageResult<CourseDetailView>> courseDetailView(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @PathVariable Integer courseId
    ){
        return Result.handlePagination(pageNum, pageSize, ()->courseService.courseDetailView(courseId));
    }

    @GetMapping("/select")
    public Result<PageResult<CourseView>> selectCourse(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam String name)
    {
        return Result.handlePagination(pageNum,pageSize,()->
                courseService.selectCourse(name));
    }

    @GetMapping("/material/{chapterId}")
    public Result<List<Material>> getMaterial(@PathVariable Integer chapterId)
    {
        return Result.success(courseService.getMaterial(chapterId));
    }
    @PostMapping("/collect-course")
    public Result<User> collectCourse(@RequestParam Integer userId,@RequestParam Integer courseId)
    {

        if(courseService.collectCourse(userId, courseId)==1)
        {
            return Result.success(null);
        }
        else
        {
            return  Result.error("收藏课程失败");
        }
    }

    @PostMapping("/drop-course")
    public Result<User> dropCourse(@RequestParam Integer userId,@RequestParam Integer courseId)
    {
        if(courseService.dropCourse(userId, courseId)==1)
        {
            return Result.success(null);
        }
        else
        {
            return  Result.error("服务器异常");
        }
    }


    @PostMapping("/join-course")
    public Result<User> joinCourse(@RequestParam Integer userId,@RequestParam Integer courseId)
    {
        if(courseService.joinCourse(userId, courseId)==1)
        {
            return Result.success(null);
        }
        else
        {
            return  Result.error("服务器异常");
        }
    }


    @PostMapping("/quit-course")
    public Result<User> quitCourse(@RequestParam Integer userId,@RequestParam Integer courseId)
    {
        if(courseService.quitCourse(userId, courseId)==1)
        {
            return Result.success(null);
        }
        else
        {
            return  Result.error("服务器异常");
        }
    }

    @GetMapping("/checkJoin")
    public Result<Boolean> checkJoin(@RequestParam Integer userId,@RequestParam Integer courseId)
    {
        try {
            if(courseService.checkJoin(userId, courseId)!=null)
            {
                return Result.success(true);
            }
            else
            {
                return  Result.success(false);
            }
        } catch (Exception e) {
            return Result.error("服务器异常");
        }
    }
    @GetMapping("/checkFavorite")
    public Result<Boolean> checkFavorite(@RequestParam Integer userId,@RequestParam Integer courseId)
    {
        log.info("收藏：用户Id[{}],课程Id[{}]",userId,courseId);
        try {
            if(courseService.checkFavorite(userId, courseId)!=null)
            {
                return Result.success(true);
            }
            else
            {
                return  Result.success(false);
            }
        } catch (Exception e) {
            return Result.error("服务器异常");
        }
    }

    @SaCheckRole("teacher")
    @PostMapping("/createCourse")
    public Result<Boolean> createCourse(@RequestBody Course course)
    {
        try{
            if(courseService.createCourse(course)==1)
            {
                return Result.success(true);
            }
            else
            {
                return Result.success(false);
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
