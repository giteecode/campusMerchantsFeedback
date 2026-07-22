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


import com.cl.dao.WanchengchuliDao;
import com.cl.entity.WanchengchuliEntity;
import com.cl.service.WanchengchuliService;
import com.cl.entity.view.WanchengchuliView;

@Service("wanchengchuliService")
public class WanchengchuliServiceImpl extends ServiceImpl<WanchengchuliDao, WanchengchuliEntity> implements WanchengchuliService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<WanchengchuliEntity> page = this.selectPage(
                new Query<WanchengchuliEntity>(params).getPage(),
                new EntityWrapper<WanchengchuliEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<WanchengchuliEntity> wrapper) {
		  Page<WanchengchuliView> page =new Query<WanchengchuliView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<WanchengchuliView> selectListView(Wrapper<WanchengchuliEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public WanchengchuliView selectView(Wrapper<WanchengchuliEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<WanchengchuliEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<WanchengchuliEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<WanchengchuliEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
