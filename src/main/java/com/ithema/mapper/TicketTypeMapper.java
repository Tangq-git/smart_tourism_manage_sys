package com.ithema.mapper;

import com.ithema.entity.TicketType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TicketTypeMapper {

    List<TicketType> selectList(
            @Param("name") String name,
            @Param("spotId") Long spotId
    );

    TicketType selectById(Long id);

    int insert(TicketType ticketType);

    int update(TicketType ticketType);

    int deleteById(Long id);
}