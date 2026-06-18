package com.demo.dao.impl;

import com.demo.dao.CartItemDao;
import com.demo.domain.Cart_item;
import com.demo.mapper.Cart_itemMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 购物车商品数据访问对象实现类
 * 实现购物车商品的数据库操作方法
 */
@Repository
public class CartItemDaoImpl implements CartItemDao {

    @Autowired
    private Cart_itemMapper cart_itemMapper;

    @Override
    public void addCart_item(Cart_item cart_item) {
        cart_itemMapper.addCart_item(cart_item);
    }

    @Override
    public Cart_item selectByProductId(int product_id) {
        return cart_itemMapper.selectByProductId(product_id);
    }
    
    @Override
    public void updateCart_item(Cart_item cart_item) {
        cart_itemMapper.updateCart_item(cart_item);
    }
    
    @Override
    public List<Cart_item> selectAll() {
        return cart_itemMapper.selectAll();
    }
}
