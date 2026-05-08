package com.ithema.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.ithema.common.PageResult;
import com.ithema.dto.FacilityQueryDTO;
import com.ithema.entity.Facility;
import com.ithema.mapper.FacilityMapper;
import com.ithema.service.FacilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FacilityServiceImpl implements FacilityService {

    private final FacilityMapper facilityMapper;

    @Override
    public PageResult<Facility> list(FacilityQueryDTO dto) {

        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());

        List<Facility> list = facilityMapper.selectList(
                dto.getName(),
                dto.getCategoryId(),
                dto.getStatus(),
                dto.getSpotId()
        );

        Page<Facility> page = (Page<Facility>) list;

        return new PageResult<>(
                page.getTotal(),
                page.getResult()
        );
    }

    @Override
    public Facility getById(Long id) {

        return facilityMapper.selectById(id);
    }

    @Override
    public void save(Facility facility) {

        facilityMapper.insert(facility);
    }

    @Override
    public void update(Facility facility) {

        facilityMapper.update(facility);
    }

    @Override
    public void delete(Long id) {

        facilityMapper.deleteById(id);
    }
}