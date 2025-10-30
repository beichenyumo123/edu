package com.db.service.main.impl;

import com.db.mapper.CourseMapper;
import com.db.mapper.ProgressMapper;
import com.db.pojo.Course;
import com.db.pojo.Progress;
import com.db.pojo.main.CourseProgress;
import com.db.pojo.main.MaterialDetail;
import com.db.service.main.ProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProgressServiceImpl implements ProgressService {
    @Autowired
    private ProgressMapper progressMapper;
    @Autowired
    private CourseMapper courseMapper;

    @Transactional
    @Override
    public Integer addProgress(Integer userId, Integer materialId) {

        // 先查询是否已存在
        Progress existing = progressMapper.selectProgressByMaterialAndUser(userId, materialId);
        if (existing != null) {
            return 1; // 已存在，直接返回成功
        }
        // 不存在则插入
        try {
            Progress progress = new Progress();
            progress.setUserId(userId);
            progress.setMaterialId(materialId);
            progress.setIsCompleted(true);
            return progressMapper.insertProgress(progress);
        } catch (DuplicateKeyException e) {
            // 捕获唯一索引冲突异常（并发插入时可能触发）
            return 1; // 视为成功（已存在）
        }
    }

    @Override
    public Progress  getProgress(Integer userId, Integer materialId) {
        return progressMapper.getProgress(userId,materialId);
    }

    @Override
    public CourseProgress getCourseProgress(Integer userId, Integer courseId) {
        return progressMapper.getCourseProgress(userId,courseId);
    }

    @Override
    public List<MaterialDetail> getFinishedMaterial(Integer userId, Integer courseId) {
        return progressMapper.getFinishedMaterial(userId,courseId);
    }

    @Override
    public List<MaterialDetail> getUnfinishedMaterial(Integer userId, Integer courseId) {
        return progressMapper.getUnfinishedMaterial(userId,courseId);
    }

    @Override
    public List<Course> getJoinedCourse(Integer userId) {
        return courseMapper.selectJoinedCourse(userId);
    }
}
