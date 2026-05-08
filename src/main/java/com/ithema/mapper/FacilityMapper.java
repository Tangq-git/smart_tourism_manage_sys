package com.ithema.mapper;

import com.ithema.entity.Facility;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FacilityMapper {

    List<Facility> selectList(
            @Param("name") String name,
            @Param("categoryId") Long categoryId,
            @Param("status") Integer status,
            @Param("spotId") Long spotId
    );

    Facility selectById(Long id);

    int insert(Facility facility);

    int update(Facility facility);

    int deleteById(Long id);
}