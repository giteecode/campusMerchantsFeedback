package com.cl.dao;

import com.cl.entity.DianpuleixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DianpuleixingView;


/**
 * 店铺类型
 * 
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface DianpuleixingDao extends BaseMapper<DianpuleixingEntity> {
	
	List<DianpuleixingView> selectListView(@Param("ew") Wrapper<DianpuleixingEntity> wrapper);

	List<DianpuleixingView> selectListView(Pagination page,@Param("ew") Wrapper<DianpuleixingEntity> wrapper);
	
	DianpuleixingView selectView(@Param("ew") Wrapper<DianpuleixingEntity> wrapper);


}
