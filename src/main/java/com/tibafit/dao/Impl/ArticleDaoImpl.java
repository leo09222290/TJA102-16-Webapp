package com.tibafit.dao.Impl;

import java.util.ArrayList;
import java.util.List;

import com.tibafit.dao.ArticleDao;
import com.tibafit.dao.BaseDao;
import com.tibafit.fourm.model.ArticleQueryVO;
import com.tibafit.fourm.model.ArticleVO;

public class ArticleDaoImpl extends BaseDao implements ArticleDao {

	// 新增
	@Override
	public int addArticle(ArticleVO article) {
		String sql = "INSERT INTO article(user_id, forum_type_id, title, content, cover_image_url, article_attribute, is_pinned, is_deleted) VALUES(?, ?, ?, ?, ?, ?, ?, ?)";

		return baseUpdate(sql, article.getUser_id(), article.getForum_type_id(), article.getTitle(),
				article.getContent(), article.getCover_image_url(), article.getArticle_attribute(), 0, 0);

	}

	// 查詢全部
	@Override
	public List<ArticleVO> findAll() {
		String sql = "SELECT * FROM article";
		return baseQuery(ArticleVO.class, sql);

	}

	// 用article_id找文章
	@Override
	public ArticleVO findByArticleId(Integer article_id) {
		String sql = "select article_id, user_id, forum_type_id , title, content, cover_image_url , article_attribute ,is_pinned,is_deleted,create_time,update_time from article where article_id = ?";
		List<ArticleVO> list = baseQuery(ArticleVO.class, sql, article_id);
		return null != list && list.size() > 0 ? list.get(0) : null;
	}

	// 更新文章
	@Override
	public int update(ArticleVO articleVO) {
		String sql = "update article set forum_type_id = ?, title = ?, content = ?, cover_image_url = ?,article_attribute = ?,is_pinned = ? , update_time = now() where article_id = ?";
		return baseUpdate(sql, articleVO.getForum_type_id(), articleVO.getTitle(), articleVO.getContent(),
				articleVO.getCover_image_url(), articleVO.getArticle_attribute(), articleVO.getIs_pinned(),
				articleVO.getArticle_id());
	}

	// 刪除文章
	@Override
	public Integer removeArticleById(int article_id) {
		String sql = "delete from article where article_id = ?";
		return baseUpdate(sql, article_id);
	}

	// 找文章總數
	@Override
	public int findPageCount(ArticleQueryVO articleQueryVO) {
		List params = new ArrayList();
		String sql = """
				select
				 	count(1)
				from
					article
				where
					is_deleted = 0
				""";
//		if (articleQueryVO.getType() != 0) {
//			sql = sql.concat(" and type = ? ");
//			params.add(articleQueryVO.getType());
//		}
		if (articleQueryVO.getKeyWords() != null && !articleQueryVO.getKeyWords().equals("")) {
			sql = sql.concat(" and title like ? ");
			params.add("%" + articleQueryVO.getKeyWords() + "%");
		}

		Long count = baseQueryObject(Long.class, sql, params.toArray());
		return count.intValue();
	}
	
	//模糊查詢文章標題 返回List的
	@Override
	public List<ArticleVO> findPageList(ArticleQueryVO articleQueryVO) {
		List params = new ArrayList();
		String sql = "SELECT * FROM article where is_deleted = 0";
//		if (articleQueryVO.getType() != 0) {
//			sql = sql.concat(" and type = ? ");
//			params.add(articleQueryVO.getType());
//		}
		if (articleQueryVO.getKeyWords() != null && !articleQueryVO.getKeyWords().equals("")) {
			sql = sql.concat(" and title like ? ");
			params.add("%" + articleQueryVO.getKeyWords() + "%");
		}

		sql = sql.concat(" limit ? , ? ");

		params.add((articleQueryVO.getPageNum() - 1) * articleQueryVO.getPageSize());
		params.add(articleQueryVO.getPageSize());
		return baseQuery(ArticleVO.class, sql, params.toArray());
	}
}
