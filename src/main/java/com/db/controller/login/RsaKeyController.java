package com.db.controller.login;

import cn.dev33.satoken.annotation.SaIgnore;
import com.db.pojo.Result;
import com.db.service.login.RsaKeyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * RSA密钥对生成接口
 */
@SaIgnore
@RestController
@RequestMapping("/api/login")
public class RsaKeyController {


    @Autowired
    RsaKeyService rsaKeyService;


    /**
     * 获取公钥接口
     */
    @GetMapping("/public-key")
    public Result<Object> getPublicKey() {
        Map<String,Object> data=rsaKeyService.getPublicKey();
        if(data!=null)
        {
            return Result.success(data);
        }
        else {
            return Result.error("获取公钥失败");
        }
    }

}
