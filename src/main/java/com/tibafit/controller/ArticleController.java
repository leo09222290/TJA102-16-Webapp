//package com.tibafit.controller;
//
//import jakarta.servlet.RequestDispatcher;
//import com.tibafit.util.GetIntParameter;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import com.tibafit.Service.Impl.*;
//import com.tibafit.fourm.model.ArticleVO;
//import java.io.IOException;
//import java.util.LinkedList;
//import java.util.List;
//import com.tibafit.Service.*;
//
//
//
//@WebServlet("/article/article.do")
//public class ArticleController extends BaseController {
//    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
//        doPost(req, res);
//    }
//
//    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
//        ArticleVO articleVO = new ArticleVO();
//        ArticleService articleService = new ArticleServiceImpl();
//        List<String> errorMsgs = new LinkedList<String>();
//        req.setCharacterEncoding("UTF-8");
//        String action = req.getParameter("action");
//
//        // 1. 顯示全部文章
//        if (action == null || action.isEmpty() || "listAll".equals(action)) {
//            List<ArticleVO> list = articleService.findAll();
//            req.setAttribute("list", list); // 放入 request
//            RequestDispatcher successView = req.getRequestDispatcher("/article/listAllArticle.jsp");
//            successView.forward(req, res);
//            return;
//        }
//
//
//        // 查單篇文章
//        if ("getOne_For_Display".equals(action)) {
//            req.setAttribute("errorMsgs", errorMsgs);
//
//            String articleIdStr = req.getParameter("article_id");
//            if (articleIdStr == null || articleIdStr.trim().isEmpty()) {
//                errorMsgs.add("請輸入文章編號");
//            } else {
//                try {
//                    Integer article_id = Integer.valueOf(articleIdStr.trim());
//                    if (article_id == 0) errorMsgs.add("文章編號不能為 0");
//                } catch (NumberFormatException e) {
//                    errorMsgs.add("文章編號必須是數字");
//                }
//            }
//
//            if (!errorMsgs.isEmpty()) {
//                RequestDispatcher failureView = req.getRequestDispatcher("/article/select_page.jsp");
//                failureView.forward(req, res);
//                return;
//            }
//
//            Integer article_id = Integer.valueOf(articleIdStr.trim());
//            articleVO = articleService.findByArticleId(article_id);
//            req.setAttribute("articleVO", articleVO);
//
//            RequestDispatcher successView = req.getRequestDispatcher("/article/listOneArticle.jsp");
//            successView.forward(req, res);
//        }
//
//        // 新增文章
//        if ("add".equals(action)) {
//            req.setAttribute("errorMsgs", errorMsgs);
//
//            String userIdStr = req.getParameter("user_id");
//            Integer user_id = null;
//            if (userIdStr == null || userIdStr.trim().isEmpty()) {
//                errorMsgs.add("使用者ID不可為空或0");
//            } else {
//                try {
//                    user_id = Integer.valueOf(userIdStr.trim());
//                    if (user_id == 0) errorMsgs.add("使用者ID不可為空或0");
//                } catch (NumberFormatException e) {
//                    errorMsgs.add("使用者ID必須是數字");
//                }
//            }
//            articleVO.setUser_id(user_id);
//
//            Integer forum_type_id = GetIntParameter.getIntParameter(req, "forum_type_id");
//            if (forum_type_id == null || forum_type_id == 0) errorMsgs.add("文章類型呢?");
//            articleVO.setForum_type_id(forum_type_id);
//
//            String title = req.getParameter("title");
//            if (title == null || title.length() == 0) errorMsgs.add("阿沒標題喔!");
//            articleVO.setTitle(title);
//
//            String content = req.getParameter("content");
//            if (content == null || content.length() == 0) errorMsgs.add("寫點東西吧!");
//            articleVO.setContent(content);
//
//            String cover_image_url = req.getParameter("cover_image_url");
//            if (cover_image_url == null || cover_image_url.trim().isEmpty()) {
//                cover_image_url = null;
//            } else if (!cover_image_url.matches("^(https?://.*\\.(?:png|jpg|jpeg|gif|webp))$")) {
//                errorMsgs.add("封面圖片 URL 格式不正確，必須是有效的圖片 URL");
//            }
//            articleVO.setCover_image_url(cover_image_url);
//
//            String articleAttribute = req.getParameter("article_attribute");
//            articleVO.setArticle_attribute(articleAttribute);
//
//            Integer is_pinned = GetIntParameter.getIntParameter(req, "is_pinned");
//            articleVO.setIs_pinned(is_pinned);
//
//            if (!errorMsgs.isEmpty()) {
//                req.setAttribute("articleVO", articleVO);
//                RequestDispatcher failureView = req.getRequestDispatcher("/article/add.article.jsp");
//                failureView.forward(req, res);
//                return;
//            }
//
//            articleService.addArticle(articleVO);
//
//            RequestDispatcher successView = req.getRequestDispatcher("/article/listAllArticle.jsp");
//            successView.forward(req, res);
//        }
//
//        // 修改前查詢
//        if ("getOne_For_Update".equals(action)) {
//            req.setAttribute("errorMsgs", errorMsgs);
//
//            Integer article_id = Integer.valueOf(req.getParameter("article_id"));
//            articleVO = articleService.findByArticleId(article_id);
//            req.setAttribute("articleVO", articleVO);
//
//            RequestDispatcher successView = req.getRequestDispatcher("/article/update_article.jsp");
//            successView.forward(req, res);
//        }
//
//        // 更新文章
//        if ("update".equals(action)) {
//            req.setAttribute("errorMsgs", errorMsgs);
//
//            Integer article_id = null;
//            String articleIdStr = req.getParameter("article_id");
//            if (articleIdStr == null || articleIdStr.trim().isEmpty()) {
//                errorMsgs.add("文章ID不可為空");
//            } else {
//                try {
//                    article_id = Integer.valueOf(articleIdStr.trim());
//                    if (article_id == 0) errorMsgs.add("文章ID不可為0");
//                } catch (NumberFormatException e) {
//                    errorMsgs.add("文章ID必須是數字");
//                }
//            }
//
//            Integer forum_type_id = GetIntParameter.getIntParameter(req, "forum_type_id");
//            if (forum_type_id == null || forum_type_id == 0) errorMsgs.add("文章類型呢?");
//
//            String title = req.getParameter("title");
//            if (title == null || title.length() == 0) errorMsgs.add("阿沒標題喔!");
//
//            String content = req.getParameter("content");
//            if (content == null || content.length() == 0) errorMsgs.add("寫點東西吧!");
//
//            String cover_image_url = req.getParameter("cover_image_url");
//            if (cover_image_url == null || cover_image_url.trim().isEmpty()) {
//                cover_image_url = null;
//            } else if (!cover_image_url.matches("^(https?://.*\\.(?:png|jpg|jpeg|gif|webp))$")) {
//                errorMsgs.add("封面圖片 URL 格式不正確，必須是有效的圖片 URL");
//            }
//
//            String article_attribute = req.getParameter("article_attribute");
//            Integer is_pinned = GetIntParameter.getIntParameter(req, "is_pinned");
//
//            articleVO.setArticle_id(article_id);
//            articleVO.setForum_type_id(forum_type_id);
//            articleVO.setTitle(title);
//            articleVO.setContent(content);
//            articleVO.setCover_image_url(cover_image_url);
//            articleVO.setArticle_attribute(article_attribute);
//            articleVO.setIs_pinned(is_pinned);
//
//            if (!errorMsgs.isEmpty()) {
//                req.setAttribute("articleVO", articleVO);
//                RequestDispatcher failureView = req.getRequestDispatcher("/article/update_article.jsp");
//                failureView.forward(req, res);
//                return;
//            }
//
//            articleService.update(articleVO);
//
//            req.setAttribute("articleVO", articleVO);
//            RequestDispatcher successView = req.getRequestDispatcher("/article/listOneArticle.jsp");
//            successView.forward(req, res);
//        }
//
//        // 刪除文章
//        if ("delete".equals(action)) {
//            req.setAttribute("errorMsgs", errorMsgs);
//
//            Integer article_id = Integer.valueOf(req.getParameter("article_id"));
//            articleService.removeArticleById(article_id);
//
//            RequestDispatcher successView = req.getRequestDispatcher("/article/listAllArticle.jsp");
//            successView.forward(req, res);
//        }
//    }
//}

package com.tibafit.controller;

import jakarta.servlet.RequestDispatcher;

import com.tibafit.Service.Impl.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.tibafit.Service.ArticleService;
import com.tibafit.Service.Impl.ArticleServiceImpl;
import com.tibafit.fourm.model.ArticleQueryVO;
import com.tibafit.fourm.model.ArticleVO;
import com.tibafit.Service.ForumTypeService;
import com.tibafit.Service.Impl.*;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@WebServlet("/article/article.do")
public class ArticleController extends BaseController {

	private final ArticleService articleService = new ArticleServiceImpl();

	// 顯示全部文章
	public void listAll(HttpServletRequest req, HttpServletResponse res, List<String> errorMsgs)
			throws ServletException, IOException {
		// 1. 取得分頁參數
		int pageNum=1; // 預設第1頁
		int pageSize=3; // 預設每頁3筆
		ArticleQueryVO articleQueryVO = new ArticleQueryVO();

		String pageStr = req.getParameter("page");
		String pageSizeStr = req.getParameter("pageSize");
		String keyWords = req.getParameter("titleKeyword");

		if (pageStr != null)
			pageNum = Integer.parseInt(pageStr);
		if (pageSizeStr != null)
			pageSize = Integer.parseInt(pageSizeStr);

		// 2. 封裝 VO
		articleQueryVO.setPageNum(pageNum);
		articleQueryVO.setPageSize(pageSize);
		articleQueryVO.setKeyWords(keyWords);

		// 3. 調用 Service 查詢分頁結果
		Map<String, Object> pageResult = articleService.findPage(articleQueryVO);

		// 4. 放回 JSP
		req.setAttribute("currentPage", ((Integer)pageResult.get("pageNum")).intValue());
		req.setAttribute("pageSize", ((Integer)pageResult.get("pageSize")).intValue());
		req.setAttribute("totalPages", ((Integer)pageResult.get("totalPage")).intValue());
		req.setAttribute("list", pageResult.get("pageData"));
		req.setAttribute("ArticleQueryVO", articleQueryVO);


		req.getRequestDispatcher("/article/listAllArticle.jsp").forward(req, res);
	}
//		List<ArticleVO> list = articleService.findAll();
//		req.setAttribute("list", list); // 放入 request
//		RequestDispatcher successView = req.getRequestDispatcher("/article/listAllArticle.jsp");
//		successView.forward(req, res);
//		return;
//}


	// 查單篇文章
	public void getOne_For_Display(HttpServletRequest req, HttpServletResponse res, List<String> errorMsgs)
			throws ServletException, IOException {
		ArticleVO articleVO = new ArticleVO();
		String articleIdStr = req.getParameter("article_id");
		if (articleIdStr == null || articleIdStr.trim().isEmpty()) {
			errorMsgs.add("請輸入文章編號");
		} else {
			try {
				Integer article_id = Integer.valueOf(articleIdStr.trim());
				if (article_id == 0)
					errorMsgs.add("文章編號不能為 0");
			} catch (NumberFormatException e) {
				errorMsgs.add("文章編號必須是數字");
			}
		}
		if (!errorMsgs.isEmpty()) {
			RequestDispatcher failureView = req.getRequestDispatcher("/article/select_page.jsp");
			failureView.forward(req, res);
			return;
		}
		Integer article_id = Integer.valueOf(articleIdStr.trim());
		articleVO = articleService.findByArticleId(article_id);
		req.setAttribute("articleVO", articleVO);
		RequestDispatcher successView = req.getRequestDispatcher("/article/listOneArticle.jsp");
		successView.forward(req, res);
	}

	// 顯示新增文章頁面
	public void getAddPage(HttpServletRequest req, HttpServletResponse res, List<String> errorMsgs)
			throws ServletException, IOException {
		ForumTypeService forumTypeService = new ForumTypeServiceImpl();
		req.setAttribute("forumTypes", forumTypeService.findAll());
		RequestDispatcher successView = req.getRequestDispatcher("/article/add.article.jsp");
		successView.forward(req, res);
		System.out.println(forumTypeService.findAll());

	}

	// 新增文章
	public void add(HttpServletRequest req, HttpServletResponse res, List<String> errorMsgs)
			throws ServletException, IOException {
		ArticleVO articleVO = new ArticleVO();
		String userIdStr = req.getParameter("user_id");
		Integer user_id = null;
		if (userIdStr == null || userIdStr.trim().isEmpty()) {
			errorMsgs.add("使用者ID不可為空或0");
		} else {
			try {
				user_id = Integer.valueOf(userIdStr.trim());
				if (user_id == 0)
					errorMsgs.add("使用者ID不可為空或0");
			} catch (NumberFormatException e) {
				errorMsgs.add("使用者ID必須是數字");
			}
		}
		articleVO.setUser_id(user_id);
		String forumTypeStr = req.getParameter("forum_type_id");
		Integer forum_type_id = (forumTypeStr != null && !forumTypeStr.trim().isEmpty()) ? Integer.valueOf(forumTypeStr)
				: null;
		if (forum_type_id == null || forum_type_id == 0)
			errorMsgs.add("文章類型呢?");
		articleVO.setForum_type_id(forum_type_id);
		String title = req.getParameter("title");
		if (title == null || title.length() == 0)
			errorMsgs.add("阿沒標題喔!");
		articleVO.setTitle(title);
		String content = req.getParameter("content");
		if (content == null || content.length() == 0)
			errorMsgs.add("寫點東西吧!");
		articleVO.setContent(content);
		String cover_image_url = req.getParameter("cover_image_url");
		if (cover_image_url == null || cover_image_url.trim().isEmpty()) {
			cover_image_url = null;
		} else if (!cover_image_url.matches("^(https?://.*\\.(?:png|jpg|jpeg|gif|webp))$")) {
			errorMsgs.add("封面圖片 URL 格式不正確，必須是有效的圖片 URL");
		}
		articleVO.setCover_image_url(cover_image_url);
		String articleAttribute = req.getParameter("article_attribute");
		articleVO.setArticle_attribute(articleAttribute);
		String isPinnedStr = req.getParameter("is_pinned");
		Integer is_pinned = (isPinnedStr != null && !isPinnedStr.trim().isEmpty()) ? Integer.valueOf(isPinnedStr) : 0;
		articleVO.setIs_pinned(is_pinned);
		if (!errorMsgs.isEmpty()) {
			req.setAttribute("articleVO", articleVO);
			RequestDispatcher failureView = req.getRequestDispatcher("/article/add.article.jsp");
			// 必須加這行，否則下拉選單 forumTypes 會是空
			ForumTypeService forumTypeService = new ForumTypeServiceImpl();
			req.setAttribute("forumTypes", forumTypeService.findAll());
			failureView.forward(req, res);
			return;
		}
		articleService.addArticle(articleVO);

		res.sendRedirect(req.getContextPath() + "/article/article.do?action=listAll");
	}

//	// 修改前查詢
	public void getOne_For_Update(HttpServletRequest req, HttpServletResponse res, List<String> errorMsgs)
			throws ServletException, IOException {
		ArticleVO articleVO = new ArticleVO();
		Integer article_id = Integer.valueOf(req.getParameter("article_id"));
		articleVO = articleService.findByArticleId(article_id);
		req.setAttribute("articleVO", articleVO);
		// 必須加這行，否則下拉選單 forumTypes 會是空
		ForumTypeService forumTypeService = new ForumTypeServiceImpl();
		req.setAttribute("forumTypes", forumTypeService.findAll());

		RequestDispatcher successView = req.getRequestDispatcher("/article/update_article.jsp");
		successView.forward(req, res);
	}

	// 更新文章
	public void update(HttpServletRequest req, HttpServletResponse res, List<String> errorMsgs)
			throws ServletException, IOException {
		ArticleVO articleVO = new ArticleVO();

		Integer article_id = null;
		String articleIdStr = req.getParameter("article_id");
		if (articleIdStr == null || articleIdStr.trim().isEmpty()) {
			errorMsgs.add("文章ID不可為空");
		} else {
			try {
				article_id = Integer.valueOf(articleIdStr.trim());
				if (article_id == 0)
					errorMsgs.add("文章ID不可為0");
			} catch (NumberFormatException e) {
				errorMsgs.add("文章ID必須是數字");
			}
		}

		String forumTypeStr = req.getParameter("forum_type_id");
		Integer forum_type_id = (forumTypeStr != null && !forumTypeStr.trim().isEmpty()) ? Integer.valueOf(forumTypeStr)
				: 0;
		if (forum_type_id == null || forum_type_id == 0)
			errorMsgs.add("文章類型呢?");

		String title = req.getParameter("title");
		if (title == null || title.length() == 0)
			errorMsgs.add("阿沒標題喔!");

		String content = req.getParameter("content");
		if (content == null || content.length() == 0)
			errorMsgs.add("寫點東西吧!");

		String cover_image_url = req.getParameter("cover_image_url");
		if (cover_image_url == null || cover_image_url.trim().isEmpty()) {
			cover_image_url = null;
		} else if (!cover_image_url.matches("^(https?://.*\\.(?:png|jpg|jpeg|gif|webp))$")) {
			errorMsgs.add("封面圖片 URL 格式不正確，必須是有效的圖片 URL");
		}

		String article_attribute = req.getParameter("article_attribute");
		String isPinnedStr = req.getParameter("is_pinned");
		Integer is_pinned = (isPinnedStr != null && !isPinnedStr.trim().isEmpty()) ? Integer.valueOf(isPinnedStr) : 0;
		articleVO.setIs_pinned(is_pinned);

		articleVO.setArticle_id(article_id);
		articleVO.setForum_type_id(forum_type_id);
		articleVO.setTitle(title);
		articleVO.setContent(content);
		articleVO.setCover_image_url(cover_image_url);
		articleVO.setArticle_attribute(article_attribute);
		articleVO.setIs_pinned(is_pinned);

		if (!errorMsgs.isEmpty()) {
			req.setAttribute("articleVO", articleVO);
			// 必須加這行，否則下拉選單 forumTypes 會是空
			ForumTypeService forumTypeService = new ForumTypeServiceImpl();
			req.setAttribute("forumTypes", forumTypeService.findAll());
			RequestDispatcher failureView = req.getRequestDispatcher("/article/update_article.jsp");
			failureView.forward(req, res);
			return;
		}

		articleService.update(articleVO);
		ArticleVO byArticleId = articleService.findByArticleId(article_id);
		req.setAttribute("articleVO", byArticleId);
		RequestDispatcher successView = req.getRequestDispatcher("/article/listOneArticle.jsp");
		successView.forward(req, res);
	}

	// 刪除文章
	public void delete(HttpServletRequest req, HttpServletResponse res, List<String> errorMsgs)
			throws ServletException, IOException {
		req.setAttribute("errorMsgs", errorMsgs);

		Integer article_id = Integer.valueOf(req.getParameter("article_id"));
		articleService.removeArticleById(article_id);

		listAll(req, res, errorMsgs);
	}
}
