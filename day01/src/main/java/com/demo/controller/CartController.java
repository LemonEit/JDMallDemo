package com.demo.controller;

import com.demo.domain.Cart_item;
import com.demo.service.CartService;
import com.demo.service.impl.CartServiceImpl;

import java.util.List;
import java.util.Scanner;

/**
 * 购物车控制器
 * 处理购物车相关的用户交互
 */
public class CartController {
    
    private CartService cartService;

    
    public CartController() {
        this.cartService = new CartServiceImpl();

    }

    /**
     * 添加商品到购物车
     */
    public void addToCart(int productId, int quantity) {
        boolean flag = cartService.addToCart(productId, quantity);
        if (flag) {
            System.out.println("添加成功！");
        } else {
            System.out.println("添加失败，商品不存在");
        }
    }

    /**
     * 显示购物车内容
     */
    public void showCarts() {
        List<Cart_item> cartItems = cartService.getCartItems();

        if (cartItems.isEmpty()) {
            System.out.println("购物车为空");
        } else {
            System.out.println("购物车商品列表：");
            System.out.println("编号\t名称\t价格\t数量\t小计");
            for (Cart_item item : cartItems) {
                showCart(item);
            }
        }
    }

    public void showTitle() {
        System.out.println("编号\t名称\t价格\t数量\t小计");
    }

    public void showCart(Cart_item item) {
        System.out.println(item.getId() + "\t" + item.getName() + "\t" + item.getPrice() + "\t" + item.getAmount() + "\t" + item.getSubtotal());
    }

}
