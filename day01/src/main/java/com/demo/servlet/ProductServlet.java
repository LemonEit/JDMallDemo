package com.demo.servlet;

import com.demo.domain.Product;
import com.demo.service.ProductService;
import com.demo.service.impl.ProductServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 商品Servlet控制器
 * 处理商品相关的HTTP请求，返回JSON数据
 */
@WebServlet("/api/product/*")
public class ProductServlet extends HttpServlet {

    private ProductService productService = new ProductServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String pathInfo = req.getPathInfo();

        if (pathInfo == null || "/list".equals(pathInfo)) {
            listProducts(req, resp);
        } else if ("/detail".equals(pathInfo)) {
            showProductDetail(req, resp);
        } else {
            sendError(resp, "未知的请求路径");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");
        req.setCharacterEncoding("UTF-8");

        String pathInfo = req.getPathInfo();

        if ("/add".equals(pathInfo)) {
            addProduct(req, resp);
        } else {
            sendError(resp, "未知的请求路径");
        }
    }

    /**
     * 获取商品列表
     */
    private void listProducts(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        List<Product> products = productService.getAllProducts();
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", products);
        resp.getWriter().write(objectMapper.writeValueAsString(result));
    }

    /**
     * 获取商品详情
     */
    private void showProductDetail(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idStr = req.getParameter("id");
        if (idStr == null) {
            sendError(resp, "缺少商品ID参数");
            return;
        }

        int id = Integer.parseInt(idStr);
        Product product = productService.getProductById(id);

        if (product != null) {
            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("data", product);
            resp.getWriter().write(objectMapper.writeValueAsString(result));
        } else {
            sendError(resp, "商品不存在");
        }
    }

    /**
     * 添加商品
     */
    private void addProduct(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            String name = req.getParameter("name");
            double price = Double.parseDouble(req.getParameter("price"));
            String color = req.getParameter("color");
            String size = req.getParameter("size");
            int stock = Integer.parseInt(req.getParameter("stock"));

            Product product = new Product();
            product.setName(name);
            product.setPrice(new BigDecimal(price));
            product.setColor(color);
            product.setSize(size);
            product.setStock(stock);

            productService.addProduct(product);

            Map<String, Object> result = new HashMap<>();
            result.put("code", 200);
            result.put("message", "添加成功");
            resp.getWriter().write(objectMapper.writeValueAsString(result));
        } catch (Exception e) {
            sendError(resp, "添加失败: " + e.getMessage());
        }
    }

    /**
     * 发送错误响应
     */
    private void sendError(HttpServletResponse resp, String message) throws IOException {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 500);
        result.put("message", message);
        resp.getWriter().write(objectMapper.writeValueAsString(result));
    }
}
