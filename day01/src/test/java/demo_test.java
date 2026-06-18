import com.demo.dao.CartItemDao;
import com.demo.dao.ProductDao;
import com.demo.domain.Cart_item;
import com.demo.domain.Product;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.math.BigDecimal;
import java.util.List;

/**
 * MyBatis测试类
 * 用于测试商品和购物车的CRUD操作
 */
public class demo_test {
    ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
    ProductDao productDao = context.getBean(ProductDao.class);
    CartItemDao cartItemDao = context.getBean(CartItemDao.class);

    /**
     * 测试查询所有商品
     */
    @Test
    public void test1() {
        /*测试查询所有商品*/
        List<Product> products = productDao.selectAll();

        for (Product product : products) {
            System.out.println(product);
        }

    }

    /**
     * 测试根据ID查询商品
     */
    @Test
    public void test2() {
        /*测试查询Id为1的商品*/
        Product product = productDao.selectById(1);
        System.out.println(product);
    }

    /**
     * 测试添加商品
     */
    @Test
    public void test3() {
        Product product = new Product();
        product.setName("测试商品");
        product.setPrice(new BigDecimal("100.0"));
        product.setColor("红色");
        product.setSize("M");
        product.setStock(10);
        int result = productDao.addProduct(product);
        System.out.println("添加成功，商品信息为：" + product);
    }

    /**
     * 测试购物车添加商品
     */
    @Test
    public void test4() {
        /**测试购物车添加商品*/
        int productId = 1, quantity = 2;

        // 验证商品是否存在
        Product product = productDao.selectById(productId);
        if (product == null) {
            System.out.println("商品不存在，无法添加到购物车");
            return;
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

        System.out.println("添加成功！");
    }

    /**
     * 测试展示购物车
     */
    @Test
    public void test5() {
        /**测试展示购物车*/
        List<Cart_item> cart_items = cartItemDao.selectAll();
        for (Cart_item cart_item : cart_items) {
            System.out.println(cart_item);
        }
    }

}
