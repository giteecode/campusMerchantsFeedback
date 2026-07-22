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


import com.cl.dao.FankuijubaoDao;
import com.cl.entity.FankuijubaoEntity;
import com.cl.service.FankuijubaoService;
import com.cl.entity.view.FankuijubaoView;

@Service("fankuijubaoService")
public class FankuijubaoServiceImpl extends ServiceImpl<FankuijubaoDao, FankuijubaoEntity> implements FankuijubaoService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FankuijubaoEntity> page = this.selectPage(
                new Query<FankuijubaoEntity>(params).getPage(),
                new EntityWrapper<FankuijubaoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<FankuijubaoEntity> wrapper) {
		  Page<FankuijubaoView> page =new Query<FankuijubaoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<FankuijubaoView> selectListView(Wrapper<FankuijubaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FankuijubaoView selectView(Wrapper<FankuijubaoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<FankuijubaoEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<FankuijubaoEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<FankuijubaoEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
