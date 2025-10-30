package com.db.service.main;


import com.db.pojo.Course;
import com.db.pojo.Progress;
import com.db.pojo.main.CourseProgress;
import com.db.pojo.main.MaterialDetail;

import java.util.List;

public interface ProgressService {
    Integer addProgress(Integer userId,Integer materialId);
    Progress getProgress(Integer userId, Integer materialId);

    CourseProgress getCourseProgress(Integer userId,Integer courseId);

    List<MaterialDetail> getFinishedMaterial(Integer userId,Integer courseId);
    List<MaterialDetail> getUnfinishedMaterial(Integer userId,Integer courseId);

    List<Course> getJoinedCourse(Integer userId);
}
