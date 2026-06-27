package com.demo.controller;

import com.demo.dao.ProductDao;
import com.demo.domain.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 商品控制器
 * 处理商品相关的HTTP请求，返回JSON数据
 */
@Controller
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductDao productDao;

    /**
     * 获取商品列表
     */
    @GetMapping("/list")
    @ResponseBody
    public Map<String, Object> listProducts() {
        List<Product> products = productDao.selectAll();
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", products);
        return result;
    }

    /**
     * 获取商品详情
     */
    @GetMapping("/detail")
    @ResponseBody
    public Map<String, Object> showProductDetail(@RequestParam("id") int id) {
        Product product = productDao.selectById(id);
        Map<String, Object> result = new HashMap<>();

        if (product != null) {
            result.put("code", 200);
            result.put("data", product);
        } else {
            result.put("code", 500);
            result.put("message", "商品不存在");
        }
        return result;
    }

    /**
     * 添加商品
     */
    @PostMapping("/add")
    @ResponseBody
    public Map<String, Object> addProduct(
            @RequestParam("name") String name,
            @RequestParam("price") double price,
            @RequestParam("color") String color,
            @RequestParam("size") String size,
            @RequestParam("stock") int stock) {

        Map<String, Object> result = new HashMap<>();

        try {
            Product product = new Product();
            product.setName(name);
            product.setPrice(new BigDecimal(price));
            product.setColor(color);
            product.setSize(size);
            product.setStock(stock);

            // 业务验证
            if (product.getPrice() == null || product.getPrice().doubleValue() <= 0) {
                throw new IllegalArgumentException("商品价格必须大于0");
            }
            if (product.getStock() == null || product.getStock() < 0) {
                throw new IllegalArgumentException("商品库存不能为负数");
            }

            productDao.addProduct(product);
            result.put("code", 200);
            result.put("message", "添加成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "添加失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 显示所有商品（控制台）
     */
    public void showAllProducts() {
        List<Product> products = productDao.selectAll();
        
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
     * 根据编号查找商品（控制台）
     */
    public void findProductById(int id) {
        Product product = productDao.selectById(id);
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
