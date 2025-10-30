package com.db.controller.main;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.dev33.satoken.annotation.SaCheckRole;
import cn.dev33.satoken.annotation.SaMode;
import cn.dev33.satoken.stp.StpUtil;
import com.db.pojo.Result;
import com.db.pojo.User;
import com.db.pojo.main.ChangePasswordParm;
import com.db.service.main.PersonCenterService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@SaCheckLogin
@SaCheckRole(value={"teacher","student"},mode = SaMode.OR)
@RequestMapping("/api/personal-center")
public class PersonCenterController {

    @Autowired
    private PersonCenterService personCenterService;

    @GetMapping("/{userId}")
    public Result<User> selectByUserId(@PathVariable Integer userId)
    {
        try{
            return Result.success(personCenterService.selectByUserId(userId));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }


    @PutMapping("/update")
    public Result<User> updatePersonInformation(@RequestBody User user)
    {
        try {
            return Result.success(personCenterService.updateUserInformation(user));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }


    @PutMapping("/apply-for-teacher/{userId}")
    public Result<User> applyForTeacher(@PathVariable Integer userId)
    {
        try{
            if(personCenterService.applyForTeacher(userId)==1)
            {
                return Result.success(null);
            }
            return Result.error("申请失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/updatePassword")
    public Result<User> updatePassword(@RequestBody ChangePasswordParm changePasswordParm)
    {
        try{
            if(personCenterService.updatePassword(changePasswordParm)==1)
            {
                return Result.success(null);
            }
            return Result.error("修改失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/logout")
    public Result<User> logout(){
        StpUtil.logout();
        return Result.success(null);
    }



    @DeleteMapping("/deleteAccount/{userId}")
    public Result<User> deleteAccount(@PathVariable Integer userId)
    {
        try{
            if(personCenterService.deleteUser(userId)==1)
            {
                return Result.success(null);
            }
            return Result.error("服务端异常");
        } catch (Exception e) {
            log.info("注销出错：{}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }



}
