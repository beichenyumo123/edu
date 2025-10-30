package com.db.pojo;

import lombok.Data;
import java.util.List;

@Data
public class PageResult<T> {
    private Long total; // 总记录数
    private Integer pageNum; // 当前页码
    private Integer pageSize; // 每页条数
    private Integer totalPages; // 总页数
    private List<T> items; // 当前页数据

    public PageResult(Long total, Integer pageNum, Integer pageSize, List<T> items) {
        this.total = total;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.items = items;
        this.totalPages = (int) Math.ceil((double) total / pageSize);
    }
}