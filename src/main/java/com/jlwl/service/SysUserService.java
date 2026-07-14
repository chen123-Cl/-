package com.jlwl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jlwl.entity.SysUser;

import java.util.Map;

public interface SysUserService extends IService<SysUser> {
    SysUser findByUsername(String username);
    SysUser findByOpenid(String openid);
    Map<String, Object> wxLogin(String code);
    Map<String, Object> accountLogin(String username, String password);
}
