package com.db.controller.main;


import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.db.pojo.Result;
import com.db.pojo.Subject;
import com.db.service.main.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("api/subject")
@SaCheckLogin
public class SubjectController {
    @Autowired
    private SubjectService subjectService;

    @SaCheckPermission("subject:view")
    @GetMapping
    public Result<List<Subject>> findAll()
    {
        try{
            return Result.success(subjectService.findAll());
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }



}
