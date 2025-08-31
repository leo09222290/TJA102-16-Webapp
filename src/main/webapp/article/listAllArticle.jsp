<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="java.util.*"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<html>
<head>
<title>所有文章</title>
<style>
body {
	font-family: "Microsoft JhengHei", sans-serif;
	background-color: #f8f9fa;
	margin: 0;
	padding: 0;
}

.container {
	max-width: 1200px;
	margin: 40px auto;
	padding: 20px;
	background: #ffffff;
	border-radius: 12px;
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
}

h2 {
	text-align: center;
	color: #333;
	margin-bottom: 20px;
}

table {
	width: 100%;
	border-collapse: collapse;
	background: #fff;
	border: 1px solid #ddd;
	border-radius: 8px;
	overflow: hidden;
}

th, td {
	padding: 10px;
	border-bottom: 1px solid #ddd;
	text-align: center;
}

th {
	background-color: #0066cc; /* 標題行顏色 */
	color: white;
}

tr:nth-child(even) {
	background-color: #f2f2f2;
}

input[type="submit"] {
	background: #4CAF50;
	color: white;
	border: none;
	padding: 6px 12px;
	border-radius: 5px;
	cursor: pointer;
}

input[type="submit"]:hover {
	background: #45a049;
}

form {
	display: inline;
	margin: 0;
}
.pagination-container {
    display: flex;
    justify-content: center;
    align-items: center;
    gap: 16px; /* 分頁和下拉選單之間的距離 */
    margin-top: 16px;
}

.pagination .page-btn,
.pagination .current {
    padding: 6px 12px;
    margin: 0 3px;
    border: 1px solid #ddd;
    border-radius: 5px;
    text-decoration: none;
    color: #333;
    background-color: #f8f9fa;
}

.pagination .page-btn:hover {
    background-color: #e9ecef;
}

.pagination .current {
    background-color: #0066cc;
    color: white;
    font-weight: bold;
}

.page-size-form .page-select {
    padding: 5px;
    border-radius: 5px;
    border: 1px solid #ccc;
}

</style>
</head>
<body>
	<div class="container">
		<h2>所有文章</h2>
		<h3>
			<a href="select_page.jsp">回首頁</a>
		</h3>
		<!--搜尋欄 -->
		<form method="get"
			action="${pageContext.request.contextPath}/article/article.do"
			style="margin-bottom: 15px; text-align: center;">
			<input type="hidden" name="action" value="listAll"> <input
				type="hidden" name="page" value="1"> <input type="text"
				name="titleKeyword" placeholder="輸入標題關鍵字"
				value="${ArticleQueryVO.keyWords != null ? ArticleQueryVO.keyWords : ''}"
				style="padding: 6px; width: 250px; border-radius: 5px; border: 1px solid #ccc;">
			<input type="submit" value="搜尋"
				style="padding: 6px 12px; border-radius: 5px; border: none; background: #0066cc; color: white; cursor: pointer;">
		</form>
		<table>
			<tr>
				<th>編號</th>
				<th>使用者ID</th>
				<th>討論區分類</th>
				<th>標題</th>
				<th>內容</th>
				<th>圖片</th>
				<th>類型</th>
				<th>是否置頂</th>
				<th>是否刪除</th>
				<th>創作時間</th>
				<th>更新時間</th>
				<th>修改</th>
				<th>刪除</th>
			</tr>
			<c:forEach var="articleVO" items="${list}">
				<tr>
					<td>${articleVO.article_id}</td>
					<td>${articleVO.user_id}</td>
					<td>${articleVO.forum_type_id}</td>
					<td>${articleVO.title}</td>
					<td>${articleVO.content}</td>
					<td>${articleVO.cover_image_url}</td>
					<td>${articleVO.article_attribute}</td>
					<td>${articleVO.is_pinned}</td>
					<td>${articleVO.is_deleted}</td>
					<td>${articleVO.create_time}</td>
					<td>${articleVO.update_time}</td>
					<td>
						<form method="post"
							action="<%=request.getContextPath()%>/article/article.do">
							<input type="submit" value="修改"> <input type="hidden"
								name="article_id" value="${articleVO.article_id}"> <input
								type="hidden" name="action" value="getOne_For_Update">
						</form>
					</td>
					<td>
						<form method="post"
							action="<%=request.getContextPath()%>/article/article.do">
							<input type="hidden" name="article_id"
								value="${articleVO.article_id}"> <input type="hidden"
								name="action" value="delete"> <input type="submit"
								value="刪除">
						</form>
					</td>
				</tr>
			</c:forEach>
		</table>

		<div class="pagination-container">
    <!-- 分頁按鈕區域 -->
    <div class="pagination">
        <!-- 上一頁 -->
        <c:if test="${currentPage > 1}">
            <c:url var="prevUrl" value="/article/article.do">
                <c:param name="action" value="listAll" />
                <c:param name="page" value="${currentPage - 1}" />
                <c:param name="pageSize" value="${pageSize}" />
                <c:if test="${not empty ArticleQueryVO.keyWords}">
                    <c:param name="titleKeyword" value="${ArticleQueryVO.keyWords}" />
                </c:if>
            </c:url>
            <a href="${prevUrl}" class="page-btn">上一頁</a>
        </c:if>

        <!-- 頁碼 -->
        <c:forEach var="i" begin="1" end="${totalPages}">
            <c:choose>
                <c:when test="${i == currentPage}">
                    <span class="page-btn current">${i}</span>
                </c:when>
                <c:otherwise>
                    <c:url var="pageUrl" value="/article/article.do">
                        <c:param name="action" value="listAll" />
                        <c:param name="page" value="${i}" />
                        <c:param name="pageSize" value="${pageSize}" />
                        <c:if test="${not empty ArticleQueryVO.keyWords}">
                            <c:param name="titleKeyword" value="${ArticleQueryVO.keyWords}" />
                        </c:if>
                    </c:url>
                    <a href="${pageUrl}" class="page-btn">${i}</a>
                </c:otherwise>
            </c:choose>
        </c:forEach>

        <!-- 下一頁 -->
        <c:if test="${currentPage < totalPages}">
            <c:url var="nextUrl" value="/article/article.do">
                <c:param name="action" value="listAll" />
                <c:param name="page" value="${currentPage + 1}" />
                <c:param name="pageSize" value="${pageSize}" />
                <c:if test="${not empty ArticleQueryVO.keyWords}">
                    <c:param name="titleKeyword" value="${ArticleQueryVO.keyWords}" />
                </c:if>
            </c:url>
            <a href="${nextUrl}" class="page-btn">下一頁</a>
        </c:if>
    </div>

    <!-- 每頁筆數下拉 -->
    <form method="get" action="${pageContext.request.contextPath}/article/article.do" class="page-size-form">
        <input type="hidden" name="action" value="listAll">
        <input type="hidden" name="page" value="1">
        <c:if test="${not empty ArticleQueryVO.keyWords}">
            <input type="hidden" name="titleKeyword" value="${ArticleQueryVO.keyWords}">
        </c:if>
        <select name="pageSize" onchange="this.form.submit()" class="page-select">
            <option value="3" ${pageSize==3  ? 'selected' : ''}>3 筆/頁</option>
            <option value="7" ${pageSize==7  ? 'selected' : ''}>7 筆/頁</option>
            <option value="10" ${pageSize==10 ? 'selected' : ''}>10 筆/頁</option>
        </select>
    </form>
</div>



</body>
</html>