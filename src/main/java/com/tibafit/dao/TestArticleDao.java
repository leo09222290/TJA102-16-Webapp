package com.tibafit.dao;

import java.util.List;

import com.tibafit.fourm.model.ArticleVO;
import com.tibafit.fourm.model.ForumTypeVO;

public class TestArticleDao {
	public static void main(String[] args) {
		BaseDao dao = new BaseDao();

//		// 1. 插入文章
//		String insertSql = "INSERT INTO article(user_id, forum_type_id, title, content, cover_image_url, article_attribute, is_pinned, is_deleted) VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
//		int insertRows = dao.baseUpdate(insertSql, 1, 1, "測試文章", "這是一篇測試內容", null, "一般文章", 0, 0);
//		System.out.println("插入筆數: " + insertRows);
//
//		// 2. 更新文章
//		String updateSql = "UPDATE article SET title=? WHERE article_id=?";
//		int updateRows = dao.baseUpdate(updateSql, "更新後文章標題", 1);
//		System.out.println("更新筆數: " + updateRows);
//
//		// 3. 查詢單筆文章標題
//		String singleSql = "SELECT title FROM article as articleId WHERE article_id  = ?";
//		String title = dao.baseQueryObject(String.class, singleSql, 1);
//		System.out.println("文章標題: " + title);

		// 4. 查詢文章列表
		String listSql = "SELECT * FROM forum_type";
		List<ForumTypeVO> forumTypes = dao.baseQuery(ForumTypeVO.class, listSql);
		System.out.println("文章列表:");
		for (ForumTypeVO a : forumTypes) {
			System.out.println(a);
		}
		
//	     // 1. 刪除單筆文章（依 article_id）
//        String deleteSql = "DELETE FROM article WHERE article_id = ?";
//        int rowsDeleted = dao.baseUpdate(deleteSql, 13); // 將 article_id = 1 的文章刪除
//        System.out.println("刪除筆數: " + rowsDeleted);
		
		
	}
}