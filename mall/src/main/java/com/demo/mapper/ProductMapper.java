package com.demo.mapper;

import com.demo.domain.Product;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 商品Mapper接口
 * 定义商品的数据库操作方法
 */
public interface ProductMapper {
    /**
     * 查询所有商品
     *
     * @return 商品列表
     */
    @Select("select * from product")
    List<Product> selectAll();

    /**
     * 根据id查询商品
     *
     * @param id 商品编号
     * @return 商品对象
     */
    @Select("select * from product where id = #{id}")
    Product selectById(int id);

    /**
     * 添加商品
     *
     * @param product 商品对象
     * @return 影响行数
     */
    @Insert("insert into product(name,price,color,size,stock) values(#{name},#{price},#{color},#{size},#{stock})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int addProduct(Product product);
}
