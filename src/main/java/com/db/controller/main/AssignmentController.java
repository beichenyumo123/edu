package com.db.controller.main;


import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaCheckRole;
import com.db.pojo.*;
import com.db.pojo.main.AssignmentView;
import com.db.pojo.main.SubmissionView;
import com.db.service.main.AssignmentService;
import com.db.service.main.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@SaCheckLogin
@RequestMapping("api/assignment")
public class AssignmentController {
    @Autowired
    private AssignmentService assignmentService;
    @Autowired
    private CourseService courseService;

    @SaCheckRole({"student"})
    @SaCheckPermission("assignment:view")

    //学生查看自己的作业
    @GetMapping("/student/{userId}")
    public Result<PageResult<AssignmentView>> assignmentList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @PathVariable Integer userId
    )
    {
        try {
            return Result.handlePagination(pageNum,pageSize,()->
            assignmentService.findAssignmentList(userId));
        } catch (Exception e) {
            return Result.error("服务器错误");
        }
    }

    @SaCheckPermission("course:view")
    @GetMapping("/getCourses/{userId}")
    public Result<List<Course>> getCourses(@PathVariable Integer userId)
    {
        try{
            return Result.success(courseService.selectCourseByTeacher(userId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @SaCheckRole({"teacher"})
    //教师查看自己布置的作业
    @GetMapping("/teacher/{userId}")
    public Result<PageResult<Assignment>> assignmentListTeacher(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @PathVariable Integer userId
    )
    {
        try {
            return Result.handlePagination(pageNum,pageSize,()->
                    assignmentService.findAssignmentByTeacher(userId));
        } catch (Exception e) {
            return Result.error("服务器错误");
        }
    }
    @SaCheckRole({"teacher"})
    //布置作业
    @PostMapping("/addAssignment")
    public Result<Assignment> addAssignment(@RequestBody Assignment assignment)
    {
        try{
            if(assignmentService.addAssignment(assignment)==1)
            {
                return Result.success(null);
            }
            else
            {
                return Result.error("插入失败");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }

    }

    @SaCheckPermission("submission:view")
    @GetMapping("/submissionList/{assignmentId}")
    public Result<PageResult<SubmissionView>> submissionList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @PathVariable Integer assignmentId)
    {
        try{
            log.info("作业列表:[{}]",assignmentId);
            return Result.handlePagination(pageNum,pageSize,()->
                    assignmentService.submissionList(assignmentId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @SaCheckPermission("submission:view")
    @GetMapping("/submission/{submissionId}")
    public Result<Submission> selectSubmissionByAssignment(@PathVariable Integer submissionId)
    {
        try{
            return Result.success(assignmentService.selectSubmissionById(submissionId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @SaCheckPermission("assignment:view")
    @GetMapping("/detail/{assignmentId}")
    public Result<Assignment> findAssignmentById(
            @PathVariable Integer assignmentId)
    {
        try{
            return Result.success(assignmentService.findAssignmentById(assignmentId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @SaCheckPermission("submission:view")
    @GetMapping("/detail")
    public Result<Submission> findSubmissionContent(
            @RequestParam Integer assignmentId,
            @RequestParam Integer studentId)
    {
        try {
            return Result.success(assignmentService.findSubmissionContent(assignmentId,studentId));        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @SaCheckRole("teacher")
    //批改作业
    @PutMapping("/gradeAssignment")
    public Result<Submission> gradeAssignment(@RequestBody Submission submission)
    {
        try{
            assignmentService.gradeAssignment(submission);
            return Result.success(null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @SaCheckRole("student")
    //提交作业
    @PostMapping("/submitAssignment")
    public Result<Submission> submitAssignment(@RequestBody Submission submission)
    {
        try{
            assignmentService.submitAssignment(submission);
            return Result.success(null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }



}
