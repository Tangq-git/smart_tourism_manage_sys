package com.ithema.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.ithema.common.PageResult;
import com.ithema.dto.ScenicSpotQueryDTO;
import com.ithema.entity.ScenicSpot;
import com.ithema.mapper.ScenicSpotMapper;
import com.ithema.service.ScenicSpotService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScenicSpotServiceImpl implements ScenicSpotService {

    private final ScenicSpotMapper scenicSpotMapper;

    @Override
    public PageResult<ScenicSpot> list(ScenicSpotQueryDTO dto) {

        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());

        List<ScenicSpot> list = scenicSpotMapper.selectList(dto.getSpotName());

        Page<ScenicSpot> page = (Page<ScenicSpot>) list;

        return new PageResult<>(page.getTotal(), page.getResult());
    }

    @Override
    public ScenicSpot getById(Long id) {
        return scenicSpotMapper.selectById(id);
    }

    @Override
    public void save(ScenicSpot scenicSpot) {
        scenicSpotMapper.insert(scenicSpot);
    }

    @Override
    public void update(ScenicSpot scenicSpot) {
        scenicSpotMapper.update(scenicSpot);
    }

    @Override
    public void delete(Long id) {
        scenicSpotMapper.deleteById(id);
    }
}