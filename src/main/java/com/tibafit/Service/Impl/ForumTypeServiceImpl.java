package com.tibafit.Service.Impl;

import java.util.List;

import com.tibafit.Service.ForumTypeService;
import com.tibafit.dao.*;
import com.tibafit.dao.Impl.*;
import com.tibafit.fourm.model.ForumTypeVO;

public class ForumTypeServiceImpl implements ForumTypeService {
	private ForumTypeDao forumTypeDao = new ForumTypeDaoImpl();

	@Override
	public List<ForumTypeVO> findAll() {
		return forumTypeDao.findAll();
	}
	 // EL 可以直接用 ${forumTypeSvc.findAll} 取得資料
    public List<ForumTypeVO> getFindAll() {
        return findAll();
    }
}
