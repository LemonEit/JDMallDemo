package com.demo.dao.impl;

import com.demo.dao.CartItemDao;
import com.demo.domain.Cart_item;
import com.demo.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * 购物车商品数据访问对象实现类
 * 实现购物车商品的数据库操作方法
 */
public class CartItemDaoImpl implements CartItemDao {
    
    @Override
    public void addCart_item(Cart_item cart_item) {
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        try {
            sqlSession.insert("com.demo.mapper.Cart_itemMapper.addCart_item", cart_item);
            sqlSession.commit();
        } catch (Exception e) {
            sqlSession.rollback();
            throw e;
        } finally {
            sqlSession.close();
        }
    }
    
    @Override
    public Cart_item selectByProductId(int product_id) {
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        try {
            return sqlSession.selectOne("com.demo.mapper.Cart_itemMapper.selectByProductId", product_id);
        } finally {
            sqlSession.close();
        }
    }
    
    @Override
    public void updateCart_item(Cart_item cart_item) {
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        try {
            sqlSession.update("com.demo.mapper.Cart_itemMapper.updateCart_item", cart_item);
            sqlSession.commit();
        } catch (Exception e) {
            sqlSession.rollback();
            throw e;
        } finally {
            sqlSession.close();
        }
    }
    
    @Override
    public List<Cart_item> selectAll() {
        SqlSession sqlSession = SqlSessionUtil.getSqlSession();
        try {
            return sqlSession.selectList("com.demo.mapper.Cart_itemMapper.selectAll");
        } finally {
            sqlSession.close();
        }
    }
}
