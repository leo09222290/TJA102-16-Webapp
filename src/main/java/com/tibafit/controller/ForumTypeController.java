//package com.tibafit.controller;
//
//import java.io.IOException;
//import java.util.List;
//
//import com.tibafit.Service.ForumTypeService;
//import com.tibafit.Service.Impl.ForumTypeServiceImpl;
//import com.tibafit.fourm.model.ForumTypeVO;
//
//import jakarta.servlet.RequestDispatcher;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@WebServlet("/forumtype/forumtype.do")
//public class ForumTypeController extends BaseController {
//	private ForumTypeService forumTypeService = new ForumTypeServiceImpl();
//
//	public void findAll(HttpServletRequest req, HttpServletResponse resp, List<String> errorMsgs)
//			throws ServletException, IOException {
//		// 取得分類資料
//		List<ForumTypeVO> forumTypes = forumTypeService.findAll();
//
//		// 存到 request
//		req.setAttribute("forumTypes", forumTypes);
//
//		// 轉發到 JSP
//		RequestDispatcher dispatcher = req.getRequestDispatcher("/add.article.jsp");
//		dispatcher.forward(req, resp);
//	}
//}
