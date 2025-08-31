<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>文章詳細</title>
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
    background-color: #0066cc;
    color: white;
}

tr:nth-child(even) {
    background-color: #f2f2f2;
}

a.button {
    display: inline-block;
    background: #4CAF50;
    color: white;
    padding: 6px 12px;
    margin: 5px;
    border-radius: 5px;
    text-decoration: none;
}

a.button:hover {
    background: #45a049;
}
</style>
</head>
<body>
<div class="container">
    <h2>文章詳細</h2>
    <h3>
        <a class="button" href="${pageContext.request.contextPath}/article/article.do?action=listAll">回文章列表</a>
    </h3>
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
        </tr>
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
        </tr>
    </table>
    
</div>
</body>
</html>
