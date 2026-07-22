package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.WanchengchuliEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.WanchengchuliView;


/**
 * 完成处理
 *
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface WanchengchuliService extends IService<WanchengchuliEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<WanchengchuliView> selectListView(Wrapper<WanchengchuliEntity> wrapper);
   	
   	WanchengchuliView selectView(@Param("ew") Wrapper<WanchengchuliEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<WanchengchuliEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<WanchengchuliEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<WanchengchuliEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<WanchengchuliEntity> wrapper);



}

