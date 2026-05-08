package com.ithema.controller;

import com.ithema.common.Result;
import com.ithema.dto.ComplaintQueryDTO;
import com.ithema.entity.Complaint;
import com.ithema.service.ComplaintService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/complaint")
@RequiredArgsConstructor
@CrossOrigin
public class ComplaintController {

    private final ComplaintService complaintService;

    @GetMapping("/list")
    public Result list(ComplaintQueryDTO dto) {

        return Result.success(
                complaintService.list(dto)
        );
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {

        return Result.success(
                complaintService.getById(id)
        );
    }

    @PostMapping("/save")
    public Result save(@RequestBody Complaint complaint) {

        complaintService.save(complaint);

        return Result.success(null);
    }

    @PutMapping("/update")
    public Result update(@RequestBody Complaint complaint) {

        complaintService.update(complaint);

        return Result.success(null);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {

        complaintService.delete(id);

        return Result.success(null);
    }
}