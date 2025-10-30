package com.db.controller.main;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.db.pojo.Course;
import com.db.pojo.PageResult;
import com.db.pojo.Result;
import com.db.pojo.main.CourseProgress;
import com.db.pojo.main.MaterialDetail;
import com.db.service.main.CourseService;
import com.db.service.main.ProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@SaCheckLogin
@SaCheckPermission("progress:*")
@RequestMapping("api/progress")
public class ProgressController {
    @Autowired
    private ProgressService progressService;
    @Autowired
    private CourseService courseService;

    @PostMapping("/add")
    public Result<Object> addProgress(
            @RequestParam Integer userId,
            @RequestParam Integer materialId
    ){
        try{
            if(progressService.addProgress(userId,materialId)==1)
            {
                return Result.success(null);
            }
            return Result.error("服务器异常");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    @GetMapping("/isCompleted")
    public Result<Object> isCompleted(
            @RequestParam Integer userId,
            @RequestParam Integer materialId
    ){
        try {
            return Result.success(progressService.getProgress(userId,materialId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/progress-of-course")
    public Result<CourseProgress> getCourseProgress(
            @RequestParam Integer userId,
            @RequestParam Integer courseId
    ){
        try{
            return Result.success(progressService.getCourseProgress(userId,courseId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/finished")
    public Result<PageResult<MaterialDetail>> getFinishedMaterial(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam Integer userId,
            @RequestParam Integer courseId
    ){
        try{
            return Result.handlePagination(pageNum,pageSize,()->
                    progressService.getFinishedMaterial(userId,courseId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/unfinished")
    public Result<PageResult<MaterialDetail>> getUnfinishedMaterial(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam Integer userId,
            @RequestParam Integer courseId
    ){
        try{
            return Result.handlePagination(pageNum,pageSize,()->
                    progressService.getUnfinishedMaterial(userId,courseId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/joined-course/{userId}")
    public Result<List<Course>> getJoinedCourse(@PathVariable Integer userId)
    {
        try{
            return Result.success(progressService.getJoinedCourse(userId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    @GetMapping("/detail/{courseId}")
    public Result<Course> getCourseById(@PathVariable Integer courseId)
    {
        try{
            return Result.success(courseService.getCourseById(courseId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
