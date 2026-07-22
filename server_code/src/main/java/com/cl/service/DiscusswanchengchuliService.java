package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscusswanchengchuliEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscusswanchengchuliView;


/**
 * 完成处理评论表
 *
 * @author 
 * @email 
 * @date 2026-05-08 11:49:34
 */
public interface DiscusswanchengchuliService extends IService<DiscusswanchengchuliEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusswanchengchuliView> selectListView(Wrapper<DiscusswanchengchuliEntity> wrapper);
   	
   	DiscusswanchengchuliView selectView(@Param("ew") Wrapper<DiscusswanchengchuliEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusswanchengchuliEntity> wrapper);
   	
   
}

