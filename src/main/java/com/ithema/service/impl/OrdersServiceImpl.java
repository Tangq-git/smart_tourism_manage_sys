package com.ithema.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.ithema.common.PageResult;
import com.ithema.dto.OrdersQueryDTO;
import com.ithema.entity.Orders;
import com.ithema.mapper.OrdersMapper;
import com.ithema.service.OrdersService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrdersServiceImpl implements OrdersService {

    private final OrdersMapper ordersMapper;

    @Override
    public PageResult<Orders> list(OrdersQueryDTO dto) {

        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());

        List<Orders> list = ordersMapper.selectList(
                dto.getOrderNo(),
                dto.getVisitorName(),
                dto.getStatus()
        );

        Page<Orders> page = (Page<Orders>) list;

        return new PageResult<>(
                page.getTotal(),
                page.getResult()
        );
    }

    @Override
    public Orders getById(Long id) {
        return ordersMapper.selectById(id);
    }

    @Override
    public void save(Orders orders) {
        ordersMapper.insert(orders);
    }

    @Override
    public void update(Orders orders) {
        ordersMapper.update(orders);
    }

    @Override
    public void delete(Long id) {
        ordersMapper.deleteById(id);
    }
}