package com.dao;

import com.entity.CainixihuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.CainixihuanVO;
import com.entity.view.CainixihuanView;


/**
 * 猜你喜欢
 * 
 * @author 
 * @email 
 * @date 2025-04-08 16:49:05
 */
public interface CainixihuanDao extends BaseMapper<CainixihuanEntity> {
	
	List<CainixihuanVO> selectListVO(@Param("ew") Wrapper<CainixihuanEntity> wrapper);
	
	CainixihuanVO selectVO(@Param("ew") Wrapper<CainixihuanEntity> wrapper);
	
	List<CainixihuanView> selectListView(@Param("ew") Wrapper<CainixihuanEntity> wrapper);

	List<CainixihuanView> selectListView(Pagination page,@Param("ew") Wrapper<CainixihuanEntity> wrapper);

	
	CainixihuanView selectView(@Param("ew") Wrapper<CainixihuanEntity> wrapper);
	

}
