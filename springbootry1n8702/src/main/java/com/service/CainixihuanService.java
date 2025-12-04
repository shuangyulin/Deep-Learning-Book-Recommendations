package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.CainixihuanEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.CainixihuanVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.CainixihuanView;


/**
 * 猜你喜欢
 *
 * @author 
 * @email 
 * @date 2025-04-08 16:49:05
 */
public interface CainixihuanService extends IService<CainixihuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CainixihuanVO> selectListVO(Wrapper<CainixihuanEntity> wrapper);
   	
   	CainixihuanVO selectVO(@Param("ew") Wrapper<CainixihuanEntity> wrapper);
   	
   	List<CainixihuanView> selectListView(Wrapper<CainixihuanEntity> wrapper);
   	
   	CainixihuanView selectView(@Param("ew") Wrapper<CainixihuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CainixihuanEntity> wrapper);

   	

}

