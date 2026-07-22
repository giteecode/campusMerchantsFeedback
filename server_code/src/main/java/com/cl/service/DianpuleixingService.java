package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DianpuleixingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DianpuleixingView;


/**
 * 店铺类型
 *
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface DianpuleixingService extends IService<DianpuleixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DianpuleixingView> selectListView(Wrapper<DianpuleixingEntity> wrapper);
   	
   	DianpuleixingView selectView(@Param("ew") Wrapper<DianpuleixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DianpuleixingEntity> wrapper);
   	
   
}

