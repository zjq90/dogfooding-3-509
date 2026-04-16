package com.shop.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class Product {
    private Integer pid;
    private String pname;
    private Double sprice;
    private Double cprice;
    private String pic;
    private String pdesc;
    private Boolean isHot;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date pdate;
    private Integer number;
}
