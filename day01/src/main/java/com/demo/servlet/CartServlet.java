package com.demo.servlet;

import com.demo.domain.Cart_item;
import com.demo.service.CartService;
import com.demo.service.impl.CartServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 购物车Servlet控制器
 * 处理购物车相关的HTTP请求，返回JSON数据
 */
@WebServlet("/api/cart/*")
public class CartServlet extends HttpServlet {

    private CartService cartService = new CartServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String pathInfo = req.getPathInfo();

        if (pathInfo == null || "/list".equals(pathInfo)) {
            listCartItems(req, resp);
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
            addToCart(req, resp);
        } else {
            sendError(resp, "未知的请求路径");
        }
    }

    /**
     * 获取购物车列表
     */
    private void listCartItems(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        List<Cart_item> cartItems = cartService.getCartItems();
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", cartItems);
        resp.getWriter().write(objectMapper.writeValueAsString(result));
    }

    /**
     * 添加商品到购物车
     */
    private void addToCart(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            int productId = Integer.parseInt(req.getParameter("productId"));
            int quantity = Integer.parseInt(req.getParameter("quantity"));

            boolean success = cartService.addToCart(productId, quantity);

            if (success) {
                Map<String, Object> result = new HashMap<>();
                result.put("code", 200);
                result.put("message", "添加成功");
                resp.getWriter().write(objectMapper.writeValueAsString(result));
            } else {
                sendError(resp, "添加失败，商品不存在");
            }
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
