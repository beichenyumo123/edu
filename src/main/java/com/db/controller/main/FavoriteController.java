package com.db.controller.main;

import com.db.pojo.PageResult;
import com.db.pojo.Result;
import com.db.pojo.main.CourseView;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//@RestController
//@RequestMapping("/api/collection")
public class FavoriteController {

    @GetMapping
    public Result<PageResult<CourseView>> favoriteCourseList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    )
    {
        return null;
    }

}

