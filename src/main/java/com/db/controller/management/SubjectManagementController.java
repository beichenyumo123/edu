package com.db.controller.management;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckRole;
import com.db.pojo.Course;
import com.db.pojo.PageResult;
import com.db.pojo.Result;
import com.db.pojo.Subject;
import com.db.service.management.SubjectManagementService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@Slf4j
@RestController
@SaCheckLogin
@SaCheckRole("admin")
@RequestMapping("api/management/subject")
public class SubjectManagementController {
    @Autowired
    private SubjectManagementService subjectManagementService;

    @GetMapping
    public Result<PageResult<Subject>> findAll(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    )
    {
        return Result.handlePagination(pageNum, pageSize,
                () -> subjectManagementService.findAll());
    }

    @GetMapping("/{name}")
    public Result<PageResult<Subject>> findByName(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @PathVariable String name
    )
    {
        return Result.handlePagination(pageNum, pageSize,
                () -> subjectManagementService.findByName(name));
    }


    //删除学科
    @DeleteMapping("/delete/{subjectId}")
    public Result<Subject> deleteSubject(@PathVariable Integer subjectId)
    {
        try {
            Integer row=subjectManagementService.deleteSubject(subjectId);
            if(row==1)
            {
                return Result.success(null);
            }
            else
            {
                return Result.error("学科不存在");
            }
        } catch (Exception e) {
            return Result.error("ERROR:" + e.getMessage());
        }
    }

    //更新学科
    @PutMapping("/update")
    public Result<Subject> updateSubject(@RequestBody Subject subject)
    {
        try {
            Integer row=subjectManagementService.updateSubject(subject);
            if(row==1)
            {
                return Result.success(null);
            }
            else
            {
                return Result.error("学科不存在");
            }
        } catch (Exception e) {
            return Result.error("ERROR:" + e.getMessage());
        }
    }

    //新增学科
    @PostMapping("/insert")
    public Result<Subject> insert(@RequestBody Subject subject)
    {
        try{
            Integer row= subjectManagementService.insert(subject);
            if(row==1)
            {
                return Result.success(null);
            }
            else
            {
                return Result.error("ERROR");
            }
        } catch (Exception e) {
            return Result.error("ERROR:" + e.getMessage());
        }
    }

    @PostMapping("/insertCourse/{subjectId}/{teacherId}")
    public Result<Subject> insertCourse(
            @PathVariable Integer subjectId,
            @PathVariable Integer teacherId,
            @RequestBody Course course)
    {
        course.setSubjectId(subjectId);
        if(teacherId==0) course.setTeacherId(null);
        else course.setTeacherId(teacherId);
        try{
            if(subjectManagementService.insertCourse(course)==1)
            {
                return Result.success(null);
            }
            else
            {
                return Result.error("ERROR");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }

    }
}
