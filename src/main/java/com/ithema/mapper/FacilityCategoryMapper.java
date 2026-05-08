package com.ithema.mapper;

import com.ithema.entity.FacilityCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FacilityCategoryMapper {

    List<FacilityCategory> selectList(
            @Param("name") String name
    );

    FacilityCategory selectById(Long id);

    int insert(FacilityCategory category);

    int update(FacilityCategory category);

    int deleteById(Long id);
}