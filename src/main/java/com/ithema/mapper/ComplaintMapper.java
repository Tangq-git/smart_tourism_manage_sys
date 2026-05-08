package com.ithema.mapper;

import com.ithema.entity.Complaint;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ComplaintMapper {

    List<Complaint> selectList(
            @Param("visitorName") String visitorName,
            @Param("status") Integer status
    );

    Complaint selectById(Long id);

    int insert(Complaint complaint);

    int update(Complaint complaint);

    int deleteById(Long id);
}