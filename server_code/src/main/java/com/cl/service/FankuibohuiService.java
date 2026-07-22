package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.FankuibohuiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FankuibohuiView;


/**
 * 反馈驳回
 *
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface FankuibohuiService extends IService<FankuibohuiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FankuibohuiView> selectListView(Wrapper<FankuibohuiEntity> wrapper);
   	
   	FankuibohuiView selectView(@Param("ew") Wrapper<FankuibohuiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<FankuibohuiEntity> wrapper);
   	
   
}

