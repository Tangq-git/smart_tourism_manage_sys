package com.ithema.controller;

import com.ithema.common.Result;
import com.ithema.dto.FacilityCategoryQueryDTO;
import com.ithema.entity.FacilityCategory;
import com.ithema.service.FacilityCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/facilityCategory")
@RequiredArgsConstructor
@CrossOrigin
public class FacilityCategoryController {

    private final FacilityCategoryService facilityCategoryService;

    @GetMapping("/list")
    public Result list(FacilityCategoryQueryDTO dto) {

        return Result.success(
                facilityCategoryService.list(dto)
        );
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {

        return Result.success(
                facilityCategoryService.getById(id)
        );
    }

    @PostMapping("/save")
    public Result save(@RequestBody FacilityCategory category) {

        facilityCategoryService.save(category);

        return Result.success(null);
    }

    @PutMapping("/update")
    public Result update(@RequestBody FacilityCategory category) {

        facilityCategoryService.update(category);

        return Result.success(null);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {

        facilityCategoryService.delete(id);

        return Result.success(null);
    }
}