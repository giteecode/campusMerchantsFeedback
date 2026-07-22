package com.cl.dao;

import com.cl.entity.FankuichuliEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FankuichuliView;


/**
 * 反馈处理
 * 
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface FankuichuliDao extends BaseMapper<FankuichuliEntity> {
	
	List<FankuichuliView> selectListView(@Param("ew") Wrapper<FankuichuliEntity> wrapper);

	List<FankuichuliView> selectListView(Pagination page,@Param("ew") Wrapper<FankuichuliEntity> wrapper);
	
	FankuichuliView selectView(@Param("ew") Wrapper<FankuichuliEntity> wrapper);


}
