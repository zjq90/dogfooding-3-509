package com.shop.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("zk_product")
public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "pid", type = IdType.AUTO)
    private Integer id;

    private String pname;

    private Double sprice;

    private Double cprice;

    private String pic;

    private String pdesc;

    private Boolean isHot;

    private LocalDateTime pdate;

    private Integer number;
}
