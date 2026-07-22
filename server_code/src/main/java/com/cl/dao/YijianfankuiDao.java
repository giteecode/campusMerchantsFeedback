package com.cl.dao;

import com.cl.entity.YijianfankuiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YijianfankuiView;


/**
 * 意见反馈
 * 
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface YijianfankuiDao extends BaseMapper<YijianfankuiEntity> {
	
	List<YijianfankuiView> selectListView(@Param("ew") Wrapper<YijianfankuiEntity> wrapper);

	List<YijianfankuiView> selectListView(Pagination page,@Param("ew") Wrapper<YijianfankuiEntity> wrapper);
	
	YijianfankuiView selectView(@Param("ew") Wrapper<YijianfankuiEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YijianfankuiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YijianfankuiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YijianfankuiEntity> wrapper);



}
