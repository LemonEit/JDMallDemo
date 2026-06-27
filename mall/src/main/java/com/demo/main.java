package com.demo;

import com.demo.controller.CartController;
import com.demo.controller.ProductController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

/**
 * 京东商城主程序
 * 提供商品管理和购物车功能的控制台交互界面
 */
public class main {
    static ProductController productController;
    static CartController cartController;
    static Scanner scr = new Scanner(System.in);

    static {
        // 初始化Spring容器
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        productController = context.getBean(ProductController.class);
        cartController = context.getBean(CartController.class);
    }

    /**
     * 程序入口，显示主菜单并处理用户选择
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {


        while (true) {
            shouMenu();
            int choice = scr.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.println("请输入商品名称：");
                    String name = scr.next();
                    System.out.println("请输入商品价格：");
                    double price = scr.nextDouble();
                    System.out.println("请输入商品颜色：");
                    String color = scr.next();
                    System.out.println("请输入商品尺码：");
                    String size = scr.next();
                    System.out.println("请输入商品库存：");
                    int stock = scr.nextInt();
                    productController.addProduct(name, price, color, size, stock);
                }
                case 2 -> productController.showAllProducts();
                case 3 -> {
                    System.out.println("请输入商品编号：");
                    int id = scr.nextInt();
                    productController.findProductById(id);
                }
                case 4 -> {
                    System.out.println("请输入商品编号：");
                    int productId = scr.nextInt();
                    System.out.println("请输入商品数量：");
                    int quantity = scr.nextInt();
                    cartController.addToCart(productId, quantity);
                }
                case 5 -> cartController.showCarts();
                case 6 -> System.exit(0);
            }
        }


    }

    /**
     * 显示主菜单
     */
    static void shouMenu() {
        System.out.println("*****欢迎进入京东商城*****");
        System.out.println("\t1.添加商品");
        System.out.println("\t2.查看所有商品");
        System.out.println("\t3.查找指定编号商品");
        System.out.println("\t4.添加商品到购物车");
        System.out.println("\t5.查看购物车");
        System.out.println("\t6.退出");

        System.out.println("***************************");
        System.out.print("请选择菜单：");


    }
}