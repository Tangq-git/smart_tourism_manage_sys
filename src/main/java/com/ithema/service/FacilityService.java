package com.ithema.service;

import com.ithema.common.PageResult;
import com.ithema.dto.FacilityQueryDTO;
import com.ithema.entity.Facility;

public interface FacilityService {

    PageResult<Facility> list(FacilityQueryDTO dto);

    Facility getById(Long id);

    void save(Facility facility);

    void update(Facility facility);

    void delete(Long id);
}