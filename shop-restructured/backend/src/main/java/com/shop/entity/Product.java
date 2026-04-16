package com.shop.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class Product implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Integer productId;
    
    @NotBlank(message = "商品名称不能为空")
    @Size(max = 255, message = "商品名称长度不能超过255")
    private String productName;
    
    @NotNull(message = "售价不能为空")
    @DecimalMin(value = "0.01", message = "售价必须大于0")
    private BigDecimal salePrice;
    
    @NotNull(message = "成本价不能为空")
    @DecimalMin(value = "0.01", message = "成本价必须大于0")
    private BigDecimal costPrice;
    
    private String picture;
    
    @Size(max = 255, message = "商品描述长度不能超过255")
    private String description;
    
    private Boolean isHot;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    
    @NotNull(message = "库存数量不能为空")
    @Min(value = 0, message = "库存数量不能小于0")
    private Integer stockQuantity;
}
