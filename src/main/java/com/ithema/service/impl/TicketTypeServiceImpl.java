package com.ithema.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.ithema.common.PageResult;
import com.ithema.dto.TicketTypeQueryDTO;
import com.ithema.entity.TicketType;
import com.ithema.mapper.TicketTypeMapper;
import com.ithema.service.TicketTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketTypeServiceImpl implements TicketTypeService {

    private final TicketTypeMapper ticketTypeMapper;

    @Override
    public PageResult<TicketType> list(TicketTypeQueryDTO dto) {

        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());

        List<TicketType> list = ticketTypeMapper.selectList(
                dto.getName(),
                dto.getSpotId()
        );

        Page<TicketType> page = (Page<TicketType>) list;

        return new PageResult<>(
                page.getTotal(),
                page.getResult()
        );
    }

    @Override
    public TicketType getById(Long id) {
        return ticketTypeMapper.selectById(id);
    }

    @Override
    public void save(TicketType ticketType) {
        ticketTypeMapper.insert(ticketType);
    }

    @Override
    public void update(TicketType ticketType) {
        ticketTypeMapper.update(ticketType);
    }

    @Override
    public void delete(Long id) {
        ticketTypeMapper.deleteById(id);
    }
}