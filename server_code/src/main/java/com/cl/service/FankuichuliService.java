package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.FankuichuliEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FankuichuliView;


/**
 * 反馈处理
 *
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface FankuichuliService extends IService<FankuichuliEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FankuichuliView> selectListView(Wrapper<FankuichuliEntity> wrapper);
   	
   	FankuichuliView selectView(@Param("ew") Wrapper<FankuichuliEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<FankuichuliEntity> wrapper);
   	
   
}

