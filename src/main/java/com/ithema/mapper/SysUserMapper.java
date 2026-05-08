package com.ithema.mapper;

import com.ithema.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SysUserMapper {

    SysUser login(SysUser user);
}