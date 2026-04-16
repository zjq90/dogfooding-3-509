package com.shop.mapper;

import com.shop.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AdminMapper {
    
    int deleteByPrimaryKey(Integer adminId);
    
    int insert(Admin record);
    
    int insertSelective(Admin record);
    
    Admin selectByPrimaryKey(Integer adminId);
    
    int updateByPrimaryKeySelective(Admin record);
    
    int updateByPrimaryKey(Admin record);
    
    Admin selectByUsernameAndPassword(@Param("username") String username, @Param("password") String password);
}
