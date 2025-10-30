package com.db.pojo.main;

import lombok.Data;

@Data
public class RolePermission {
    private Integer id;
    private String role;
    private String permissionCode;
}
