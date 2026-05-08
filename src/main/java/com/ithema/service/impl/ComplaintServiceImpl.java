package com.ithema.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.ithema.common.PageResult;
import com.ithema.dto.ComplaintQueryDTO;
import com.ithema.entity.Complaint;
import com.ithema.mapper.ComplaintMapper;
import com.ithema.service.ComplaintService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComplaintServiceImpl implements ComplaintService {

    private final ComplaintMapper complaintMapper;

    @Override
    public PageResult<Complaint> list(ComplaintQueryDTO dto) {

        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());

        List<Complaint> list = complaintMapper.selectList(
                dto.getVisitorName(),
                dto.getStatus()
        );

        Page<Complaint> page = (Page<Complaint>) list;

        return new PageResult<>(
                page.getTotal(),
                page.getResult()
        );
    }

    @Override
    public Complaint getById(Long id) {
        return complaintMapper.selectById(id);
    }

    @Override
    public void save(Complaint complaint) {
        complaintMapper.insert(complaint);
    }

    @Override
    public void update(Complaint complaint) {
        complaintMapper.update(complaint);
    }

    @Override
    public void delete(Long id) {
        complaintMapper.deleteById(id);
    }
}