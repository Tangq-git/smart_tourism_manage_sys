package com.ithema.service;

import com.ithema.common.PageResult;
import com.ithema.dto.ComplaintQueryDTO;
import com.ithema.entity.Complaint;

public interface ComplaintService {

    PageResult<Complaint> list(ComplaintQueryDTO dto);

    Complaint getById(Long id);

    void save(Complaint complaint);

    void update(Complaint complaint);

    void delete(Long id);
}