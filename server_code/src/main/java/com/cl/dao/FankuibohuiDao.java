package com.cl.dao;

import com.cl.entity.FankuibohuiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FankuibohuiView;


/**
 * 反馈驳回
 * 
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface FankuibohuiDao extends BaseMapper<FankuibohuiEntity> {
	
	List<FankuibohuiView> selectListView(@Param("ew") Wrapper<FankuibohuiEntity> wrapper);

	List<FankuibohuiView> selectListView(Pagination page,@Param("ew") Wrapper<FankuibohuiEntity> wrapper);
	
	FankuibohuiView selectView(@Param("ew") Wrapper<FankuibohuiEntity> wrapper);


}
