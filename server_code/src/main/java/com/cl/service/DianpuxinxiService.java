package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DianpuxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DianpuxinxiView;


/**
 * 店铺信息
 *
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface DianpuxinxiService extends IService<DianpuxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DianpuxinxiView> selectListView(Wrapper<DianpuxinxiEntity> wrapper);
   	
   	DianpuxinxiView selectView(@Param("ew") Wrapper<DianpuxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DianpuxinxiEntity> wrapper);
   	
   
}

