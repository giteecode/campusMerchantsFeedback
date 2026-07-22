package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.DiscusswanchengchuliDao;
import com.cl.entity.DiscusswanchengchuliEntity;
import com.cl.service.DiscusswanchengchuliService;
import com.cl.entity.view.DiscusswanchengchuliView;

@Service("discusswanchengchuliService")
public class DiscusswanchengchuliServiceImpl extends ServiceImpl<DiscusswanchengchuliDao, DiscusswanchengchuliEntity> implements DiscusswanchengchuliService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusswanchengchuliEntity> page = this.selectPage(
                new Query<DiscusswanchengchuliEntity>(params).getPage(),
                new EntityWrapper<DiscusswanchengchuliEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusswanchengchuliEntity> wrapper) {
		  Page<DiscusswanchengchuliView> page =new Query<DiscusswanchengchuliView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DiscusswanchengchuliView> selectListView(Wrapper<DiscusswanchengchuliEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusswanchengchuliView selectView(Wrapper<DiscusswanchengchuliEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
