package com.db.controller.login;

import cn.dev33.satoken.annotation.SaIgnore;
import com.wf.captcha.SpecCaptcha;
import com.wf.captcha.base.Captcha;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.websocket.server.HandshakeRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@Slf4j
@SaIgnore
public class CaptureController {


    public void capture(@RequestParam String key, HttpServletResponse  response, HandshakeRequest request)
    {
        log.info("capture");
        SpecCaptcha captcha = new SpecCaptcha(130, 48, 4);
        captcha.setCharType(Captcha.TYPE_NUM_AND_UPPER);
        
    }
}
