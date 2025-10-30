package com.db.controller.management;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckRole;
import com.db.pojo.PageResult;
import com.db.pojo.Result;
import com.db.pojo.User;
import com.db.service.management.UserManagementService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@SaCheckLogin
@SaCheckRole("admin")
@RequestMapping("api/management/users")
public class UserManagementController {
    @Autowired
    private UserManagementService userManagementService;

    @GetMapping
    public Result<PageResult<User>> findAll(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize)
    {

        return Result.handlePagination(pageNum,pageSize,
                ()->userManagementService.findAll());
    }

    @GetMapping("/ID/{userId}")
    public Result<User> findById(@PathVariable Integer userId)
    {
        try{
            return Result.success(userManagementService.findById(userId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/{role}")
    public Result<PageResult<User>> findByRole(
            @PathVariable String role,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize)
    {
        return Result.handlePagination(pageNum,pageSize,
                ()->userManagementService.findByRole(role));
    }
    // 按用户名查询
    @GetMapping("/username/{username}")
    public Result<PageResult<User>> findByUsername(
            @PathVariable String username,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {
        return Result.handlePagination(pageNum,pageSize,
                ()->userManagementService.findByUsername(username));
    }

    // 按姓名查询
    @GetMapping("/name/{name}")
    public Result<PageResult<User>> findByName(
            @PathVariable String name,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ) {
        return Result.handlePagination(pageNum,pageSize,
                ()->userManagementService.findByName(name));
    }

    // 按邮箱查询
    @GetMapping("/email/{email}")
    public Result<User> findByEmail(@PathVariable String email) {
        try {
            User users = userManagementService.findByEmail(email);
            return Result.success(users);
        } catch (Exception e) {
            return Result.error("ERROR:" + e.getMessage());
        }
    }

    @GetMapping("/update/authorize/{userId}/{role}")
    public Result<User> authorizeUser(@PathVariable Integer userId,@PathVariable String role)
    {
        try {
            Integer row=userManagementService.authorizeUser(userId,role);
            if(row==1)
            {
                return Result.success(null);
            }
            else
            {
                return Result.error("用户不存在");
            }
        } catch (Exception e) {
            return Result.error("ERROR:" + e.getMessage());
        }
    }

    @GetMapping("/select/{userId}")
    public Result<User> selectById(@PathVariable Integer userId)
    {
        try {
            return Result.success(userManagementService.findById(userId));
        } catch (Exception e) {
            return Result.error("ERROR:" + e.getMessage());
        }
    }

    @PutMapping("/update")
    public Result<User> update(@RequestBody User user)
    {
        try
        {
            Integer row=userManagementService.updateUser(user);
            if(row==1)
            {
                return Result.success(null);
            }
            else
            {
                return Result.error("用户不存在");
            }
        } catch (Exception e) {
            return Result.error("ERROR:" + e.getMessage());
        }
    }

    @PostMapping("/insert")
    public Result<User> insertUser(@RequestBody User user)
    {
        try
        {
            if(userManagementService.insertUser(user)==1)
            {
                return Result.success(user);
            }
            else
            {
                return Result.error("插入失败");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{userID}")
    public Result<User> deleteUser(@PathVariable Integer userID)
    {
        try {
            Integer row=userManagementService.deleteUser(userID);
            if(row==1)
            {
                return Result.success(null);
            }
            else
            {
                return Result.error("用户不存在");
            }
        } catch (Exception e) {
            return Result.error("ERROR:" + e.getMessage());
        }
    }



}
