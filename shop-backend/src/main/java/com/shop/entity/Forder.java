package com.shop.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("zk_forder")
public class Forder implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "fid", type = IdType.AUTO)
    private Integer id;

    private String name;

    private String phone;

    private String remark;

    private LocalDateTime date;

    private Double total;

    private String post;

    private String address;

    private Integer status;

    private Integer uid;

    @TableField(exist = false)
    private List<Sorder> sorderList;
}
