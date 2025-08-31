package com.tibafit.dao.Impl;

import java.util.ArrayList;
import java.util.List;


import com.tibafit.dao.BaseDao;
import com.tibafit.dao.ForumTypeDao;
import com.tibafit.fourm.model.ForumTypeVO;

public class ForumTypeDaoImpl extends BaseDao implements ForumTypeDao{

	@Override
	public List<ForumTypeVO> findAll() {
		String sql = "select * from forum_type";
		return baseQuery(ForumTypeVO.class,sql);
	}

}
