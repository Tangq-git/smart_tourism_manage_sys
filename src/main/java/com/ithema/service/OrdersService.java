package com.ithema.service;

import com.ithema.common.PageResult;
import com.ithema.dto.OrdersQueryDTO;
import com.ithema.entity.Orders;

public interface OrdersService {

    PageResult<Orders> list(OrdersQueryDTO dto);

    Orders getById(Long id);

    void save(Orders orders);

    void update(Orders orders);

    void delete(Long id);
}