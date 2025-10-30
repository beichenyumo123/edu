package com.db;

import com.db.mapper.CourseMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class CourseTest {
    @Autowired
    CourseMapper courseMapper;

    @Test
    public void testCourseViewList() {
        System.out.println(courseMapper.courseViewList());
    }

    @Test
    public void testCourseDetailView() {
        System.out.println(courseMapper.courseDetailView(45));
    }
}
