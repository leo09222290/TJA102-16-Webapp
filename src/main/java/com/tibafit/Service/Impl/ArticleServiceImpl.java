package com.tibafit.Service.Impl;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.tibafit.Service.ArticleService;

import com.tibafit.fourm.model.ArticleQueryVO;
import com.tibafit.fourm.model.ArticleVO;
import com.tibafit.fourm.model.ForumTypeVO;
import com.tibafit.dao.Impl.*;
import com.tibafit.dao.*;

public class ArticleServiceImpl implements ArticleService {
	private ArticleDao articleDao = new ArticleDaoImpl();

	@Override
	public int addArticle(ArticleVO article) {
		return articleDao.addArticle(article);
	}

	@Override
	public List<ArticleVO> findAll() {
		return articleDao.findAll();
	}

	@Override
	public ArticleVO findByArticleId(Integer article_id) {
		return articleDao.findByArticleId(article_id);
	}

	//更新資料
	@Override
	public int update(ArticleVO article) {
		return articleDao.update(article);
	}
	
	//刪除文章by文章編號
	@Override
	public Integer removeArticleById(Integer article_id) {
		return articleDao.removeArticleById(article_id);
	}

	// EL 可以直接用 ${articleSvc.findAll} 取得資料
	public List<ArticleVO> getFindAll() {
		return findAll();
	}

	//分頁以及模糊查詢的實現
	@Override
	public Map findPage(ArticleQueryVO articleQueryVO) {
		int pageNum = articleQueryVO.getPageNum();
		int pageSize = articleQueryVO.getPageSize();

		List<ArticleVO> pageData = articleDao.findPageList(articleQueryVO);

		int totalSize = articleDao.findPageCount(articleQueryVO);

		int totalPage = totalSize % pageSize == 0 ? totalSize / pageSize : totalSize / pageSize + 1;
		
		Map pageInfo = new HashMap();
		pageInfo.put("pageNum", pageNum);
		pageInfo.put("pageSize", pageSize);
		pageInfo.put("totalSize", totalSize);
		pageInfo.put("totalPage", totalPage);
		pageInfo.put("pageData", pageData);

		return pageInfo;
	}

	
}

