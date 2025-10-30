package com.db;

import com.db.mapper.management.SubjectManagementMapper;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SubjectServiceTest {

    private static final Logger log= LoggerFactory.getLogger(SubjectServiceTest.class);
    @Autowired
    private SubjectManagementMapper subjectMapper;
    @Test
    public void testFindAll(){
        log.debug("开始查找");
        subjectMapper.findAll().forEach(System.out::println);
        log.info("wc");
    }
    @Test
    public void testFindById(){
        System.out.println(subjectMapper.findById(1056));

    }
}
