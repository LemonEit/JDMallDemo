package com.demo.controller;

import com.demo.dao.CartItemDao;
import com.demo.dao.ProductDao;
import com.demo.domain.Cart_item;
import com.demo.domain.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 购物车控制器
 * 处理购物车相关的HTTP请求，返回JSON数据
 */
@Controller
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartItemDao cartItemDao;

    @Autowired
    private ProductDao productDao;

    /**
     * 获取购物车列表
     */
    @GetMapping("/list")
    @ResponseBody
    public Map<String, Object> listCartItems() {
        List<Cart_item> cartItems = cartItemDao.selectAll();
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", cartItems);
        return result;
    }

    /**
     * 添加商品到购物车
     */
    @PostMapping("/add")
    @ResponseBody
    public Map<String, Object> addToCart(
            @RequestParam("productId") int productId,
            @RequestParam("quantity") int quantity) {

        Map<String, Object> result = new HashMap<>();

        try {
            // 验证商品是否存在
            Product product = productDao.selectById(productId);
            if (product == null) {
                result.put("code", 500);
                result.put("message", "添加失败，商品不存在");
                return result;
            }

            // 检查购物车中是否已存在该商品
            Cart_item existingItem = cartItemDao.selectByProductId(productId);

            if (existingItem == null) {
                // 购物车中不存在该商品，创建新的购物车商品
                Cart_item newItem = new Cart_item();
                newItem.setId(product.getId());
                newItem.setName(product.getName());
                newItem.setPrice(product.getPrice());
                newItem.setAmount(quantity);
                newItem.setSubtotal(product.getPrice().multiply(new BigDecimal(quantity)));

                cartItemDao.addCart_item(newItem);
            } else {
                // 购物车中已存在该商品，更新数量和小计
                existingItem.setAmount(existingItem.getAmount() + quantity);
                existingItem.setSubtotal(existingItem.getPrice().multiply(new BigDecimal(existingItem.getAmount())));

                cartItemDao.updateCart_item(existingItem);
            }

            result.put("code", 200);
            result.put("message", "添加成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "添加失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 显示购物车内容（控制台）
     */
    public void showCarts() {
        List<Cart_item> cartItems = cartItemDao.selectAll();

        if (cartItems.isEmpty()) {
            System.out.println("购物车为空");
        } else {
            System.out.println("购物车商品列表：");
            showTitle();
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
