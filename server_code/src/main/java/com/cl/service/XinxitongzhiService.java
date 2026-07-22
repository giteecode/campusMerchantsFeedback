package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.XinxitongzhiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.XinxitongzhiView;


/**
 * 信息通知
 *
 * @author 
 * @email 
 * @date 2026-05-08 11:49:33
 */
public interface XinxitongzhiService extends IService<XinxitongzhiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XinxitongzhiView> selectListView(Wrapper<XinxitongzhiEntity> wrapper);
   	
   	XinxitongzhiView selectView(@Param("ew") Wrapper<XinxitongzhiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XinxitongzhiEntity> wrapper);
   	
   
}

