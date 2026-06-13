package com.demo.controller;

import com.demo.domain.Product;
import com.demo.service.ProductService;
import com.demo.service.impl.ProductServiceImpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

/**
 * 商品控制器
 * 处理商品相关的用户交互
 */
public class ProductController {
    
    private ProductService productService;
    
    public ProductController() {
        this.productService = new ProductServiceImpl();
    }
    
    /**
     * 添加商品
     */
    public void addProduct(String name, double price, String color, String size, int stock) {


        Product product = new Product();
        product.setName(name);
        product.setPrice(new BigDecimal(price));
        product.setColor(color);
        product.setSize(size);
        product.setStock(stock);

        try {
            int result = productService.addProduct(product);
            System.out.println("添加成功，商品信息为：");
            showTitle();
            showProduct(product);
        } catch (IllegalArgumentException e) {
            System.out.println("添加失败：" + e.getMessage());
        }
    }
    
    /**
     * 显示所有商品
     */
    public void showAllProducts() {
        List<Product> products = productService.getAllProducts();
        
        if (products.isEmpty()) {
            System.out.println("暂无商品");
        } else {
            showTitle();
            for (Product product : products) {
                showProduct(product);
            }
        }
    }

    /**
     * 根据编号查找商品
     */
    public void findProductById(int id) {
        Product product = productService.getProductById(id);
        if (product != null) {
            System.out.println("商品信息：");
            showTitle();
            showProduct(product);
        } else {
            System.out.println("未找到编号为 " + id + " 的商品");
        }
    }

    public void showTitle() {
        System.out.println("编号\t名称\t价格\t颜色\t尺码\t库存");
    }

    public void showProduct(Product product) {
        System.out.println(product.getId() + "\t" + product.getName() + "\t" + product.getPrice() + "\t" + product.getColor() + "\t" + product.getSize() + "\t" + product.getStock());
    }


}
