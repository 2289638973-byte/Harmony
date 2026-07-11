package com.lanou.xfcsh.service.impl;

import com.lanou.xfcsh.entity.Product;
import com.lanou.xfcsh.mapper.ProductMapper;
import com.lanou.xfcsh.service.ProductService;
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
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

}
