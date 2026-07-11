package com.lanou.xfcsh.service.impl;

import com.lanou.xfcsh.entity.User;
import com.lanou.xfcsh.mapper.UserMapper;
import com.lanou.xfcsh.service.UserService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author hangchenglanou
 * @since 2026-07-10
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

}
