<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
    <title>新增文章</title>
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
            margin-bottom: 20px;
        }

        form {
            width: 100%;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        td {
            padding: 10px;
            vertical-align: top;
        }

        input[type="text"], textarea, select {
            width: 100%;
            padding: 6px;
            border: 1px solid #ccc;
            border-radius: 6px;
            box-sizing: border-box;
        }

        input[type="submit"] {
            background-color: #007bff;
            color: white;
            border: none;
            padding: 8px 16px;
            border-radius: 6px;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background-color: #0056b3;
        }

        .center-submit {
            text-align: center;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>新增文章</h2>
    <h3><a href="select_page.jsp">回首頁</a></h3>

    <c:if test="${not empty errorMsgs}">
        <font style="color: red">請修正以下錯誤:</font>
        <ul>
            <c:forEach var="message" items="${errorMsgs}">
                <li style="color: red">${message}</li>
            </c:forEach>
        </ul>
    </c:if>

    <form action="article.do" method="post">
        <table>
            <tr>
                <td>使用者 ID:<font color="red"><b>*</b></font></td>
                <td><input type="text" name="user_id" value="${articleVO.user_id}"></td>
            </tr>

            <tr>
                <td>文章分類:<font color="red"><b>*</b></font></td>
                <td>
                    <select name="forum_type_id">
                        <option value="" <c:if test="${empty articleVO.forum_type_id}">selected</c:if>>請選擇文章總類</option>
                        <c:forEach var="forumTypeVO" items="${forumTypes}">
                            <option value="${forumTypeVO.forum_type_id}"
                                <c:if test="${articleVO.forum_type_id == forumTypeVO.forum_type_id}">selected</c:if>>
                                ${forumTypeVO.forum_type_name}
                            </option>
                        </c:forEach>
                    </select>
                </td>
            </tr>

            <tr>
                <td>標題:<font color="red"><b>*</b></font></td>
                <td><input type="text" name="title" value="${articleVO.title}"></td>
            </tr>

            <tr>
                <td>內容:<font color="red"><b>*</b></font></td>
                <td><textarea name="content" rows="5">${articleVO.content}</textarea></td>
            </tr>

            <tr>
                <td>封面圖片 URL:</td>
                <td><input type="text" name="cover_image_url" value="${articleVO.cover_image_url}"></td>
            </tr>

            <tr>
                <td>文章屬性:</td>
                <td>
                    <select name="article_attribute">
                        <option value="一般文章" <c:if test="${articleVO.article_attribute == '一般文章'}">selected</c:if>>一般文章</option>
                        <option value="公告" <c:if test="${articleVO.article_attribute == '公告'}">selected</c:if>>公告</option>
                    </select>
                </td>
            </tr>

            <tr>
                <td>是否置頂:</td>
                <td>
                    <input type="checkbox" name="is_pinned" value="1" <c:if test="${articleVO.is_pinned == 1}">checked</c:if>> 是
                </td>
            </tr>

            <tr>
                <td colspan="2" class="center-submit">
                    <input type="hidden" name="action" value="add">
                    <input type="submit" value="提交">
                </td>
            </tr>
        </table>
    </form>
</div>
</body>
</html>
