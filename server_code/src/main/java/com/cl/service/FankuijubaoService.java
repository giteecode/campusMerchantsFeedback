package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.FankuijubaoEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FankuijubaoView;


/**
 * 反馈举报
 *
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface FankuijubaoService extends IService<FankuijubaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FankuijubaoView> selectListView(Wrapper<FankuijubaoEntity> wrapper);
   	
   	FankuijubaoView selectView(@Param("ew") Wrapper<FankuijubaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<FankuijubaoEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<FankuijubaoEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<FankuijubaoEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<FankuijubaoEntity> wrapper);



}

