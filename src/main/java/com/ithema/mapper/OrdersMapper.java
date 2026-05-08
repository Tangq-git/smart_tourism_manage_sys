package com.ithema.mapper;

import com.ithema.entity.Orders;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OrdersMapper {

    List<Orders> selectList(
            @Param("orderNo") String orderNo,
            @Param("visitorName") String visitorName,
            @Param("status") Integer status
    );

    Orders selectById(Long id);

    int insert(Orders orders);

    int update(Orders orders);

    int deleteById(Long id);
}