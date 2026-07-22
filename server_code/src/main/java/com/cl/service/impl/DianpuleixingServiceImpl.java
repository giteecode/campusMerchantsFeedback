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


import com.cl.dao.DianpuleixingDao;
import com.cl.entity.DianpuleixingEntity;
import com.cl.service.DianpuleixingService;
import com.cl.entity.view.DianpuleixingView;

@Service("dianpuleixingService")
public class DianpuleixingServiceImpl extends ServiceImpl<DianpuleixingDao, DianpuleixingEntity> implements DianpuleixingService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DianpuleixingEntity> page = this.selectPage(
                new Query<DianpuleixingEntity>(params).getPage(),
                new EntityWrapper<DianpuleixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DianpuleixingEntity> wrapper) {
		  Page<DianpuleixingView> page =new Query<DianpuleixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DianpuleixingView> selectListView(Wrapper<DianpuleixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DianpuleixingView selectView(Wrapper<DianpuleixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
