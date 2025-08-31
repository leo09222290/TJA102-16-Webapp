package com.tibafit.dao;

import java.util.List;

import com.tibafit.fourm.model.ArticleQueryVO;
import com.tibafit.fourm.model.ArticleVO;

public interface ArticleDao {

	int addArticle(ArticleVO article);

	Integer removeArticleById(int article_id);

	List<ArticleVO> findAll();

	ArticleVO findByArticleId(Integer article_id);
	
	int update(ArticleVO articleVO);
	
	int findPageCount(ArticleQueryVO articleQueryVO);
	
	List<ArticleVO> findPageList(ArticleQueryVO articleQueryVO);
	
	
}
