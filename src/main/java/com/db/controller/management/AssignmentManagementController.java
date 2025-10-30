package com.db.controller.management;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckRole;
import com.db.pojo.Assignment;
import com.db.pojo.PageResult;
import com.db.pojo.Result;
import com.db.pojo.list.AssignmentList;
import com.db.service.management.AssignmentManagementService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.time.Instant;
@Slf4j
@RestController
@SaCheckLogin
@SaCheckRole("admin")
@RequestMapping("api/management/assignment")
public class AssignmentManagementController {
    @Autowired
    private AssignmentManagementService assignmentManagementService;

    @GetMapping
    public Result<PageResult<AssignmentList>> findAll(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    )
    {
        return Result.handlePagination(pageNum,pageSize,
                ()->assignmentManagementService.findAll());
    }

    @GetMapping("/{i}")
    public Result<PageResult<AssignmentList>> find(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @PathVariable Integer i
    )
    {
        // 获取当前时间的Instant对象
        Instant instant = Instant.now();
        // 转换为Timestamp
        Timestamp timestamp = Timestamp.from(instant);
        System.out.println(timestamp);
        if(i==1)
        {
            return Result.handlePagination(pageNum,pageSize,
                    ()->assignmentManagementService.isPassed(timestamp));
        }
        else if(i==2)
        {
            return Result.handlePagination(pageNum,pageSize,
                    ()->assignmentManagementService.notPassed(timestamp));
        }
        else
        {
            return Result.error("无效的参数");
        }
    }

    @GetMapping("/select/{title}")
    public Result<PageResult<AssignmentList>> findByTitle(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @PathVariable String title
    )
    {
        return Result.handlePagination(pageNum,pageSize,
                ()->assignmentManagementService.findByTitle(title));
    }

    @PutMapping("/update")
    public Result<Assignment> updateAssignment(@RequestBody Assignment assignment)
    {
        try{
            if(assignmentManagementService.updateAssignment(assignment)==1)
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

    @PostMapping("/insert")
    public Result<Assignment> insertAssignment(@RequestBody Assignment assignment)
    {
        try{
            if(assignmentManagementService.insertAssignment(assignment)==1)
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

    @DeleteMapping("/delete/{assignmentId}")
    public Result<Assignment> deleteAssignment(@PathVariable Integer assignmentId)
    {
        try{
            if(assignmentManagementService.deleteAssignment(assignmentId)==1)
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
}
