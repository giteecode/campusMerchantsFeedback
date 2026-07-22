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


import com.cl.dao.XinxitongzhiDao;
import com.cl.entity.XinxitongzhiEntity;
import com.cl.service.XinxitongzhiService;
import com.cl.entity.view.XinxitongzhiView;

@Service("xinxitongzhiService")
public class XinxitongzhiServiceImpl extends ServiceImpl<XinxitongzhiDao, XinxitongzhiEntity> implements XinxitongzhiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XinxitongzhiEntity> page = this.selectPage(
                new Query<XinxitongzhiEntity>(params).getPage(),
                new EntityWrapper<XinxitongzhiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XinxitongzhiEntity> wrapper) {
		  Page<XinxitongzhiView> page =new Query<XinxitongzhiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<XinxitongzhiView> selectListView(Wrapper<XinxitongzhiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XinxitongzhiView selectView(Wrapper<XinxitongzhiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
