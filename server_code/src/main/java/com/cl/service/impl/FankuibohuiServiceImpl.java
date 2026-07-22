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


import com.cl.dao.FankuibohuiDao;
import com.cl.entity.FankuibohuiEntity;
import com.cl.service.FankuibohuiService;
import com.cl.entity.view.FankuibohuiView;

@Service("fankuibohuiService")
public class FankuibohuiServiceImpl extends ServiceImpl<FankuibohuiDao, FankuibohuiEntity> implements FankuibohuiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FankuibohuiEntity> page = this.selectPage(
                new Query<FankuibohuiEntity>(params).getPage(),
                new EntityWrapper<FankuibohuiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<FankuibohuiEntity> wrapper) {
		  Page<FankuibohuiView> page =new Query<FankuibohuiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<FankuibohuiView> selectListView(Wrapper<FankuibohuiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FankuibohuiView selectView(Wrapper<FankuibohuiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
