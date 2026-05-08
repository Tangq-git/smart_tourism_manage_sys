package com.ithema.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.ithema.common.PageResult;
import com.ithema.dto.FacilityCategoryQueryDTO;
import com.ithema.entity.FacilityCategory;
import com.ithema.mapper.FacilityCategoryMapper;
import com.ithema.service.FacilityCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FacilityCategoryServiceImpl
        implements FacilityCategoryService {

    private final FacilityCategoryMapper facilityCategoryMapper;

    @Override
    public PageResult<FacilityCategory> list(FacilityCategoryQueryDTO dto) {

        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());

        List<FacilityCategory> list =
                facilityCategoryMapper.selectList(dto.getName());

        Page<FacilityCategory> page =
                (Page<FacilityCategory>) list;

        return new PageResult<>(
                page.getTotal(),
                page.getResult()
        );
    }

    @Override
    public FacilityCategory getById(Long id) {

        return facilityCategoryMapper.selectById(id);
    }

    @Override
    public void save(FacilityCategory category) {

        facilityCategoryMapper.insert(category);
    }

    @Override
    public void update(FacilityCategory category) {

        facilityCategoryMapper.update(category);
    }

    @Override
    public void delete(Long id) {

        facilityCategoryMapper.deleteById(id);
    }
}