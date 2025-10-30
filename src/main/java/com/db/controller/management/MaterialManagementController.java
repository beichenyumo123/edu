package com.db.controller.management;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckRole;
import com.db.pojo.Material;
import com.db.pojo.list.MaterialList;
import com.db.pojo.PageResult;
import com.db.pojo.Result;
import com.db.service.management.MaterialManagementService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@Slf4j
@RestController
@SaCheckLogin
@SaCheckRole("admin")
@RequestMapping("api/management/material")
public class MaterialManagementController {

    @Autowired
    private MaterialManagementService materialManagementService;
    @GetMapping
    public Result<PageResult<MaterialList>> findAll(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    )
    {
        try {
            return Result.handlePagination(pageNum,pageSize,
                    ()->materialManagementService.findAll());
        } catch (Exception e) {
            return Result.error("ERROR:"+e.getMessage());
        }

    }



    @GetMapping("/select")
    public Result<PageResult<MaterialList>> find(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer chapterId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    )
    {
        if(name!=null && chapterId!=null)
        {
            try {
                return Result.handlePagination(pageNum,pageSize,
                        ()->materialManagementService.find(chapterId,name));
            } catch (Exception e) {
                return Result.error("ERROR:"+e.getMessage());
            }
        }
        else if(name!=null)
        {
            try {
                return Result.handlePagination(pageNum,pageSize,
                        ()->materialManagementService.findByName(name));
            } catch (Exception e) {
                return Result.error("ERROR:"+e.getMessage());
            }
        }
        else if(chapterId!=null)
        {
            try {
                return Result.handlePagination(pageNum,pageSize,
                        ()->materialManagementService.findByChapter(chapterId));
            } catch (Exception e) {
                return Result.error("ERROR:"+e.getMessage());
            }
        }
        else
        {
                return Result.error("ERROR:");
        }
    }


    @PostMapping("/insert")
    public Result<Material> insertMaterial(@RequestBody Material material)
    {
        // 添加日志打印
        System.out.println("接收到的chapterId: " + material.getChapterId());
        try{
            if(materialManagementService.insertMaterial(material)==1)
            {
                return Result.success(null);
            }
            else
            {
                return Result.error("ERROR");
            }

        } catch (Exception e) {
            return Result.error("ERROR:"+e.getMessage());
        }
    }

    @PutMapping("/update")
    public Result<Material> updateMaterial(@RequestBody Material material)
    {

        try{
            if(materialManagementService.updateMaterial(material)==1)
            {
                return Result.success(null);
            }
            else
            {
                return Result.error("ERROR");
            }

        } catch (Exception e) {
            return Result.error("ERROR:"+e.getMessage());
        }
    }
    @DeleteMapping("/delete/{materialId}")
    public Result<Material> deleteMaterial(@PathVariable Integer materialId)
    {
        try{
            if(materialManagementService.deleteMaterial(materialId)==1)
            {
                return Result.success(null);
            }
            else
            {
                return Result.error("ERROR");
            }

        } catch (Exception e) {
            return Result.error("ERROR:"+e.getMessage());
        }
    }



}
