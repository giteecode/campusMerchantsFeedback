package com.cl.dao;

import com.cl.entity.FankuijubaoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FankuijubaoView;


/**
 * 反馈举报
 * 
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface FankuijubaoDao extends BaseMapper<FankuijubaoEntity> {
	
	List<FankuijubaoView> selectListView(@Param("ew") Wrapper<FankuijubaoEntity> wrapper);

	List<FankuijubaoView> selectListView(Pagination page,@Param("ew") Wrapper<FankuijubaoEntity> wrapper);
	
	FankuijubaoView selectView(@Param("ew") Wrapper<FankuijubaoEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<FankuijubaoEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<FankuijubaoEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<FankuijubaoEntity> wrapper);



}
