package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.CainixihuanDao;
import com.entity.CainixihuanEntity;
import com.service.CainixihuanService;
import com.entity.vo.CainixihuanVO;
import com.entity.view.CainixihuanView;

@Service("cainixihuanService")
public class CainixihuanServiceImpl extends ServiceImpl<CainixihuanDao, CainixihuanEntity> implements CainixihuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CainixihuanEntity> page = this.selectPage(
                new Query<CainixihuanEntity>(params).getPage(),
                new EntityWrapper<CainixihuanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CainixihuanEntity> wrapper) {
		  Page<CainixihuanView> page =new Query<CainixihuanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<CainixihuanVO> selectListVO(Wrapper<CainixihuanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CainixihuanVO selectVO(Wrapper<CainixihuanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CainixihuanView> selectListView(Wrapper<CainixihuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CainixihuanView selectView(Wrapper<CainixihuanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
