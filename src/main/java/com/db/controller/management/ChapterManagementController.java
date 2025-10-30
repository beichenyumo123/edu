package com.db.controller.management;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckRole;
import com.db.pojo.*;
import com.db.pojo.list.ChapterList;
import com.db.service.management.ChapterManagementService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@SaCheckLogin
@SaCheckRole("admin")
@RequestMapping("api/management/chapter")
public class ChapterManagementController {

    @Autowired
    private ChapterManagementService chapterManagementService;
    @GetMapping
    public Result<PageResult<ChapterList>> findAll(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    )
    {
        try {
            return Result.handlePagination(pageNum,pageSize,
                    ()->chapterManagementService.findAll());
        } catch (Exception e) {
            return Result.error("ERROR:"+e.getMessage());
        }
    }

    @GetMapping("/findByCourse/{courseId}")
    public Result<PageResult<ChapterList>> findByCourse(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @PathVariable Integer courseId
    )
    {
        try {
            return Result.handlePagination(pageNum,pageSize,
                    ()->chapterManagementService.findByCourse(courseId));
        } catch (Exception e) {
            return Result.error("ERROR:"+e.getMessage());
        }
    }

    @GetMapping("/selectAll")
    public Result<List<Chapter>> selectAll()
    {
        try{
            return Result.success(chapterManagementService.selectAll());
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/{title}")
    public Result<PageResult<ChapterList>> findByTitle(
            @PathVariable String title,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize)
    {
        try {
            return Result.handlePagination(pageNum,pageSize,
                    ()->chapterManagementService.findByTitle(title));
        } catch (Exception e) {
            return Result.error("ERROR:"+e.getMessage());
        }
    }

    @PostMapping("/insertMaterial/{chapterId}")
    public Result<Chapter> insertMaterial(
            @PathVariable Integer chapterId,
            @RequestBody Material material
    )
    {
        material.setChapterId(chapterId);
        try{
            if(chapterManagementService.insertMaterial(material)==1)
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

    @PutMapping("/update")
    public Result<Chapter> updateChapter(@RequestBody Chapter chapter)
    {
        try {
            chapterManagementService.updateChapter(chapter);
            return Result.success(null);
        } catch (Exception e) {
            return Result.error("ERROR:"+e.getMessage());
        }
    }


    @DeleteMapping("/delete/{chapterId}")
    public Result<Chapter> deleteChapter(@PathVariable Integer chapterId)
    {
        try{
            chapterManagementService.deleteChapter(chapterId);
            return Result.success(null);

        } catch (Exception e) {
            return Result.error("ERROR:"+e.getMessage());
        }
    }



}
