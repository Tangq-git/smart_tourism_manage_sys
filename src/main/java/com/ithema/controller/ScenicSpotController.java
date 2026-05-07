package com.ithema.controller;

import com.ithema.common.Result;
import com.ithema.dto.ScenicSpotQueryDTO;
import com.ithema.entity.ScenicSpot;
import com.ithema.service.ScenicSpotService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/spot")
@RequiredArgsConstructor
@CrossOrigin
public class ScenicSpotController {

    private final ScenicSpotService scenicSpotService;

    @GetMapping("/list")
    public Result list(ScenicSpotQueryDTO dto) {
        return Result.success(scenicSpotService.list(dto));
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        return Result.success(scenicSpotService.getById(id));
    }

    @PostMapping("/save")
    public Result save(@RequestBody ScenicSpot scenicSpot) {
        scenicSpotService.save(scenicSpot);
        return Result.success(null);
    }

    @PutMapping("/update")
    public Result update(@RequestBody ScenicSpot scenicSpot) {
        scenicSpotService.update(scenicSpot);
        return Result.success(null);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        scenicSpotService.delete(id);
        return Result.success(null);
    }
}