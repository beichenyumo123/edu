package com.db.service.management.impl;

import com.db.mapper.ApplicationMapper;
import com.db.mapper.management.UserManagementMapper;
import com.db.pojo.main.Application;
import com.db.pojo.main.ApplicationView;
import com.db.service.management.ApplicationManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class ApplicationManagementServiceImpl implements ApplicationManagementService {
    @Autowired
    private ApplicationMapper applicationMapper;
    @Autowired
    private UserManagementMapper userManagementMapper;
    @Override
    public List<ApplicationView> getAllApplication() {
        return applicationMapper.getAllApplication();
    }

    @Override
    public List<ApplicationView> getApplicationByPosition(Boolean isHandled) {
        return applicationMapper.findApplicationByPosition(isHandled);
    }

    @Override
    @Transactional
    public Integer handleApplication(Application application) {
        Integer userId=applicationMapper.findApplicant(application.getId());
        if (userId == null) {
            throw new RuntimeException("获取申请人ID失败，userId为null");
        }
        String role="student";
        if(application.getIsPassed())
        {
            role="teacher";
        }
        userManagementMapper.authorizeUser(role,userId);
        return applicationMapper.handleApplication(application);
    }
}
