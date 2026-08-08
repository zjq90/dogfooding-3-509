package com.shop.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class PageResult<T> implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Long total;
    private List<T> list;
    private Integer pageNum;
    private Integer pageSize;
    private Integer pages;
    private Integer size;
    
    public PageResult() {}
    
    public PageResult(Long total, List<T> list, Integer pageNum, Integer pageSize, Integer pages, Integer size) {
        this.total = total;
        this.list = list;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.pages = pages;
        this.size = size;
    }
}
