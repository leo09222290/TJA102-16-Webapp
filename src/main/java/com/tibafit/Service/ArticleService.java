package com.tibafit.Service;

import java.util.List;
import java.util.Map;

import com.tibafit.fourm.model.ArticleQueryVO;
import com.tibafit.fourm.model.ArticleVO;

public interface ArticleService {
	int addArticle(ArticleVO article);

	List<ArticleVO> findAll();

	ArticleVO findByArticleId(Integer article_id);
	
	int update(ArticleVO article);

	Integer removeArticleById(Integer article_id);
	
	Map findPage(ArticleQueryVO articleQueryVO);
	

}
