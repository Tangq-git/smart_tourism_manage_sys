package com.ithema.controller;

import com.ithema.common.Result;
import com.ithema.dto.TicketTypeQueryDTO;
import com.ithema.entity.TicketType;
import com.ithema.service.TicketTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ticket")
@RequiredArgsConstructor
@CrossOrigin
public class TicketTypeController {

    private final TicketTypeService ticketTypeService;

    @GetMapping("/list")
    public Result list(TicketTypeQueryDTO dto) {

        return Result.success(
                ticketTypeService.list(dto)
        );
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {

        return Result.success(
                ticketTypeService.getById(id)
        );
    }

    @PostMapping("/save")
    public Result save(@RequestBody TicketType ticketType) {

        ticketTypeService.save(ticketType);

        return Result.success(null);
    }

    @PutMapping("/update")
    public Result update(@RequestBody TicketType ticketType) {

        ticketTypeService.update(ticketType);

        return Result.success(null);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {

        ticketTypeService.delete(id);

        return Result.success(null);
    }
}