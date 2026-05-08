package com.ithema.controller;

import com.ithema.common.Result;
import com.ithema.dto.OrdersQueryDTO;
import com.ithema.entity.Orders;
import com.ithema.service.OrdersService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@CrossOrigin
public class OrdersController {

    private final OrdersService ordersService;

    @GetMapping("/list")
    public Result list(OrdersQueryDTO dto) {

        return Result.success(
                ordersService.list(dto)
        );
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {

        return Result.success(
                ordersService.getById(id)
        );
    }

    @PostMapping("/save")
    public Result save(@RequestBody Orders orders) {

        ordersService.save(orders);

        return Result.success(null);
    }

    @PutMapping("/update")
    public Result update(@RequestBody Orders orders) {

        ordersService.update(orders);

        return Result.success(null);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {

        ordersService.delete(id);

        return Result.success(null);
    }
}