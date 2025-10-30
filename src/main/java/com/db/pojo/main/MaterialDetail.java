package com.db.pojo.main;

import lombok.Data;

@Data
public class MaterialDetail {
    private Integer userId;
    private Integer materialId;
    private String materialTitle;
    private Integer courseId;
    private String url;
}
