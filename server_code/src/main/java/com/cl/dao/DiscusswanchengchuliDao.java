package com.cl.dao;

import com.cl.entity.DiscusswanchengchuliEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscusswanchengchuliView;


/**
 * 完成处理评论表
 * 
 * @author 
 * @email 
 * @date 2026-05-08 11:49:34
 */
public interface DiscusswanchengchuliDao extends BaseMapper<DiscusswanchengchuliEntity> {
	
	List<DiscusswanchengchuliView> selectListView(@Param("ew") Wrapper<DiscusswanchengchuliEntity> wrapper);

	List<DiscusswanchengchuliView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusswanchengchuliEntity> wrapper);
	
	DiscusswanchengchuliView selectView(@Param("ew") Wrapper<DiscusswanchengchuliEntity> wrapper);


}
