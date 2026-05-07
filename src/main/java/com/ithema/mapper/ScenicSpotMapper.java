package com.ithema.mapper;

import com.ithema.entity.ScenicSpot;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ScenicSpotMapper {

    List<ScenicSpot> selectList(@Param("spotName") String spotName);

    ScenicSpot selectById(Long id);

    int insert(ScenicSpot scenicSpot);

    int update(ScenicSpot scenicSpot);

    int deleteById(Long id);
}