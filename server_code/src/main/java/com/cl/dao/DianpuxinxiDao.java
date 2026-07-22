package com.cl.dao;

import com.cl.entity.DianpuxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DianpuxinxiView;


/**
 * 店铺信息
 * 
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface DianpuxinxiDao extends BaseMapper<DianpuxinxiEntity> {
	
	List<DianpuxinxiView> selectListView(@Param("ew") Wrapper<DianpuxinxiEntity> wrapper);

	List<DianpuxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DianpuxinxiEntity> wrapper);
	
	DianpuxinxiView selectView(@Param("ew") Wrapper<DianpuxinxiEntity> wrapper);


}
