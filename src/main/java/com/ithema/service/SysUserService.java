package com.ithema.service;

import com.ithema.dto.LoginDTO;
import com.ithema.entity.SysUser;

public interface SysUserService {

    SysUser login(LoginDTO dto);
}