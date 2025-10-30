package com.db.service.main.impl;

import cn.dev33.satoken.stp.StpInterface;
import com.db.mapper.PermissionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class StpInterfaceImpl implements StpInterface {
    @Autowired
    private PermissionMapper permissionMapper;
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        try {
            // 1. 获取用户角色列表
            List<String> roleList = this.getRoleList(loginId, loginType);

            // 2. 如果用户没有角色，返回空权限列表
            if (roleList == null || roleList.isEmpty()) {
                return Collections.emptyList();
            }

            // 3. 假设一个用户只有一个角色，取第一个角色查询权限
            String role = roleList.get(0);

            // 4. 根据角色查询权限列表
            List<String> permissionList = permissionMapper.getPermissionList(role);

            // 5. 确保不会返回null
            return permissionList != null ? permissionList : Collections.emptyList();

        } catch (Exception e) {
            // 记录日志
            e.printStackTrace();
            // 发生异常时返回空列表，避免影响认证流程
            return Collections.emptyList();
        }
    }

    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        try {
            // 1. 参数验证
            if (loginId == null) {
                return Collections.emptyList();
            }

            // 2. 将loginId转换为Integer（根据您的用户ID类型调整）
            Integer userId;
            if (loginId instanceof Integer) {
                userId = (Integer) loginId;
            } else if (loginId instanceof String) {
                // 如果是字符串，尝试解析为整数
                userId = Integer.parseInt((String) loginId);
            } else {
                // 其他类型（如Long），先转为字符串再解析
                userId = Integer.parseInt(loginId.toString());
            }


            // 3. 查询用户角色
            List<String> roleList = permissionMapper.getRoleList(userId);

            // 4. 确保不会返回null
            return roleList != null ? roleList : Collections.emptyList();

        } catch (Exception e) {
            // 记录日志
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}
