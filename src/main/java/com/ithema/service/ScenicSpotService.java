package com.ithema.service;

import com.ithema.common.PageResult;
import com.ithema.dto.ScenicSpotQueryDTO;
import com.ithema.entity.ScenicSpot;

public interface ScenicSpotService {

    PageResult<ScenicSpot> list(ScenicSpotQueryDTO dto);

    ScenicSpot getById(Long id);

    void save(ScenicSpot scenicSpot);

    void update(ScenicSpot scenicSpot);

    void delete(Long id);
}