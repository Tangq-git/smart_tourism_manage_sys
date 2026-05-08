package com.ithema.service;

import com.ithema.common.PageResult;
import com.ithema.dto.TicketTypeQueryDTO;
import com.ithema.entity.TicketType;

public interface TicketTypeService {

    PageResult<TicketType> list(TicketTypeQueryDTO dto);

    TicketType getById(Long id);

    void save(TicketType ticketType);

    void update(TicketType ticketType);

    void delete(Long id);
}