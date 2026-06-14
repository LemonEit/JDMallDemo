package com.demo.dao.impl;

import com.demo.dao.ProductDao;
import com.demo.domain.Product;
import com.demo.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * 商品数据访问对象实现类
 * 实现商品的数据库操作方法
 */
public class ProductDaoImpl implements ProductDao {
    
    @Override
    public List<Product> selectAll() {
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        try {
            return sqlSession.selectList("com.demo.mapper.ProductMapper.selectAll");
        } finally {
            sqlSession.close();
        }
    }
    
    @Override
    public Product selectById(int id) {
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        try {
            return sqlSession.selectOne("com.demo.mapper.ProductMapper.selectById", id);
        } finally {
            sqlSession.close();
        }
    }
    
    @Override
    public int addProduct(Product product) {
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        try {
            int result = sqlSession.insert("com.demo.mapper.ProductMapper.addProduct", product);
            sqlSession.commit();
            return result;
        } catch (Exception e) {
            sqlSession.rollback();
            throw e;
        } finally {
            sqlSession.close();
        }
    }
}
