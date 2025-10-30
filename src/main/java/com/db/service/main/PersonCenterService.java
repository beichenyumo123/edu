package com.db.service.main;

import com.db.pojo.User;
import com.db.pojo.main.ChangePasswordParm;

public interface PersonCenterService {
    User selectByUserId(Integer userId);
    User updateUserInformation(User user);
    Integer applyForTeacher(Integer userId);
    Integer updatePassword(ChangePasswordParm changePasswordParm);

    Integer deleteUser(Integer userId);
}
