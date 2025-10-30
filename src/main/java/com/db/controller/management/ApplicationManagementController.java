package com.db.controller.management;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckRole;
import com.db.pojo.PageResult;
import com.db.pojo.Result;
import com.db.pojo.main.Application;
import com.db.pojo.main.ApplicationView;
import com.db.service.management.ApplicationManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/management/application")
@SaCheckLogin
@SaCheckRole("admin")
public class ApplicationManagementController {
    @Autowired
    private ApplicationManagementService applicationManagementService;
    @GetMapping
    public Result<PageResult<ApplicationView>> getAllApplication(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    )
    {
        try{
            return Result.handlePagination(pageNum,pageSize,()->
                    applicationManagementService.getAllApplication());
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/select")
    public Result<PageResult<ApplicationView>> getApplicationByPosition(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam Boolean isHandled)
    {
        try{
            return Result.handlePagination(pageNum,pageSize,()->
                    applicationManagementService.getApplicationByPosition(isHandled));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/handle")
    public Result<Object> handleApplication(@RequestBody Application application)
    {
        try{
            if(applicationManagementService.handleApplication(application)==1)
            {
                return Result.success(null);
            }
            return Result.error("服务器异常");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
