package com.cl.dao;

import com.cl.entity.XinxitongzhiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.XinxitongzhiView;


/**
 * 信息通知
 * 
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface XinxitongzhiDao extends BaseMapper<XinxitongzhiEntity> {
	
	List<XinxitongzhiView> selectListView(@Param("ew") Wrapper<XinxitongzhiEntity> wrapper);

	List<XinxitongzhiView> selectListView(Pagination page,@Param("ew") Wrapper<XinxitongzhiEntity> wrapper);
	
	XinxitongzhiView selectView(@Param("ew") Wrapper<XinxitongzhiEntity> wrapper);


}
