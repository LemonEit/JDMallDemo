package com.demo.dao.impl;

import com.demo.dao.ProductDao;
import com.demo.domain.Product;
import com.demo.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 商品数据访问对象实现类
 * 实现商品的数据库操作方法
 */
@Repository
public class ProductDaoImpl implements ProductDao {

    @Autowired
    private ProductMapper productMapper;

    @Override
    public List<Product> selectAll() {
        return productMapper.selectAll();
    }

    @Override
    public Product selectById(int id) {
        return productMapper.selectById(id);
    }
    
    @Override
    public int addProduct(Product product) {
        return productMapper.addProduct(product);
    }
}
