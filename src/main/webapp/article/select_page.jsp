<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<html>
<head>
<title>Home</title>
<style>
body {
	font-family: "Microsoft JhengHei", sans-serif;
	background-color: #f8f9fa;
	margin: 0;
	padding: 0;
}

.container {
	max-width: 700px;
	margin: 40px auto;
	padding: 20px;
	background: #ffffff;
	border-radius: 12px;
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
}

h2 {
	text-align: center;
	color: #333;
	margin-bottom: 10px;
}

.subtitle {
	text-align: center;
	color: #6c757d;
	margin-bottom: 20px;
}

/* 新增 wrapper，偏移 25% */
.content-wrapper {
	margin-left: 25%;
}

.error-box {
	background-color: #ffe6e6;
	border: 1px solid #ff4d4d;
	color: #d60000;
	padding: 10px;
	margin-bottom: 20px;
	border-radius: 8px;
}

ul {
	list-style-type: none;
	padding: 0;
}

li {
	margin: 12px 0;
}

a {
	color: #007bff;
	text-decoration: none;
}

a:hover {
	text-decoration: underline;
}

form {
	display: flex;
	align-items: center;
	gap: 10px;
	margin-top: 8px;
}

input[type="text"], select {
	padding: 6px;
	border: 1px solid #ccc;
	border-radius: 6px;
}

input[type="submit"] {
	background-color: #007bff;
	color: white;
	border: none;
	padding: 6px 12px;
	border-radius: 6px;
	cursor: pointer;
}

input[type="submit"]:hover {
	background-color: #0056b3;
}
</style>
</head>
<body>

	<div class="container">
		<h2>Home</h2>
		<p class="subtitle">(MVC homework)</p>

		<div class="content-wrapper">
			<c:if test="${not empty errorMsgs}">
				<div class="error-box">
					<strong>請修正以下錯誤：</strong>
					<ul>
						<c:forEach var="message" items="${errorMsgs}">
							<li>${message}</li>
						</c:forEach>
					</ul>
				</div>
			</c:if>

			<h3>文章查詢</h3>
			<ul>

				<li>
					<a href="${pageContext.request.contextPath}/article/article.do?action=listAll">點我看全部 我要shampoo</a>


				</li>
				<li>
					<form method="post" action="article.do">
						<label>輸入文章編號:</label> <input type="text" name="article_id"
							placeholder="如9"> <input type="hidden" name="action"
							value="getOne_For_Display"> <input type="submit"
							value="送出">
					</form>
				</li>

				<jsp:useBean id="articleSvc" scope="page"
					class="com.tibafit.Service.Impl.ArticleServiceImpl" />
				<li>
					<form method="post" action="article.do">
						<label>選擇文章編號:</label> <select name="article_id">
							<c:forEach var="articleId" items="${articleSvc.findAll}">
								<option value="${articleId.article_id}">${articleId.article_id}</option>
							</c:forEach>
						</select> <input type="hidden" name="action" value="getOne_For_Display">
						<input type="submit" value="送出">
					</form>
				</li>
			</ul>

			<h3>文章管理</h3>
			<ul>
				<a href="${pageContext.request.contextPath}/article/article.do?action=getAddPage">新增文章</a>
			</ul>
		</div>
	</div>

</body>
</html>
