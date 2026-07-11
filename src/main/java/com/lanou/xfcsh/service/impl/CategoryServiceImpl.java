package com.lanou.xfcsh.service.impl;

import com.lanou.xfcsh.entity.Category;
import com.lanou.xfcsh.mapper.CategoryMapper;
import com.lanou.xfcsh.service.CategoryService;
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
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {

}
