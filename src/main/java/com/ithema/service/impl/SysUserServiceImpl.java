package com.ithema.service.impl;

import com.ithema.dto.LoginDTO;
import com.ithema.entity.SysUser;
import com.ithema.mapper.SysUserMapper;
import com.ithema.service.SysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SysUserServiceImpl implements SysUserService {

    private final SysUserMapper sysUserMapper;

    @Override
    public SysUser login(LoginDTO dto) {

        SysUser user = new SysUser();

        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());

        return sysUserMapper.login(user);
    }
}