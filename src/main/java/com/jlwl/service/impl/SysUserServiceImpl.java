package com.jlwl.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.common.exception.BusinessException;
import com.jlwl.common.utils.JwtUtil;
import com.jlwl.entity.SysUser;
import com.jlwl.mapper.SysUserMapper;
import com.jlwl.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.security.MessageDigest;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${wechat.mini.app-id}")
    private String appId;

    @Value("${wechat.mini.app-secret}")
    private String appSecret;

    @Override
    public SysUser findByUsername(String username) {
        return baseMapper.selectOne(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<SysUser>()
                .eq("username", username));
    }

    @Override
    public SysUser findByOpenid(String openid) {
        return baseMapper.selectOne(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<SysUser>()
                .eq("openid", openid));
    }

    @Override
    public Map<String, Object> wxLogin(String code) {
        String url = String.format(
                "https://api.weixin.qq.com/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=authorization_code",
                appId, appSecret, code);
        String result = restTemplate.getForObject(url, String.class);
        JSONObject json = JSON.parseObject(result);
        String openid = json.getString("openid");
        if (openid == null) {
            throw new BusinessException("微信登录失败");
        }

        SysUser user = findByOpenid(openid);
        Map<String, Object> data = new HashMap<>();
        if (user == null) {
            data.put("needBind", true);
            data.put("openid", openid);
        } else {
            String token = jwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());
            data.put("token", token);
            data.put("user", user);
        }
        return data;
    }

    @Override
    public Map<String, Object> accountLogin(String username, String password) {
        SysUser user = findByUsername(username);
        if (user == null) {
            throw new BusinessException("用户名或密码错误");
        }
        String md5Password = md5(password);
        if (!user.getPassword().equals(md5Password)) {
            throw new BusinessException("用户名或密码错误");
        }
        if (user.getStatus() == 0) {
            throw new BusinessException("账号已被禁用");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("user", user);
        return data;
    }

    private String md5(String str) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] bytes = md.digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
