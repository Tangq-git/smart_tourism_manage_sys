package com.ithema.service;

import com.ithema.common.PageResult;
import com.ithema.dto.FacilityCategoryQueryDTO;
import com.ithema.entity.FacilityCategory;

public interface FacilityCategoryService {

    PageResult<FacilityCategory> list(FacilityCategoryQueryDTO dto);

    FacilityCategory getById(Long id);

    void save(FacilityCategory category);

    void update(FacilityCategory category);

    void delete(Long id);
}