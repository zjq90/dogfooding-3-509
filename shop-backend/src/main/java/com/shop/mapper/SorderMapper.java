package com.shop.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shop.entity.Sorder;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface SorderMapper extends BaseMapper<Sorder> {

    List<Sorder> selectByForderId(@Param("fid") Integer fid);

    int batchInsert(@Param("list") List<Sorder> list);
}
