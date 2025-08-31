package com.tibafit.dao;

import java.util.List;

import com.tibafit.fourm.model.ForumTypeVO;

public interface ForumTypeDao {
	List<ForumTypeVO> findAll();
}
