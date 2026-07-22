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


import com.cl.dao.FankuichuliDao;
import com.cl.entity.FankuichuliEntity;
import com.cl.service.FankuichuliService;
import com.cl.entity.view.FankuichuliView;

@Service("fankuichuliService")
public class FankuichuliServiceImpl extends ServiceImpl<FankuichuliDao, FankuichuliEntity> implements FankuichuliService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FankuichuliEntity> page = this.selectPage(
                new Query<FankuichuliEntity>(params).getPage(),
                new EntityWrapper<FankuichuliEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<FankuichuliEntity> wrapper) {
		  Page<FankuichuliView> page =new Query<FankuichuliView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<FankuichuliView> selectListView(Wrapper<FankuichuliEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FankuichuliView selectView(Wrapper<FankuichuliEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
