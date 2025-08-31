<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<html>
<head>
    <title>文章修改</title>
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

        input[type="text"], select {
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

        .error-box {
            background-color: #ffe6e6;
            border: 1px solid #ff4d4d;
            color: #d60000;
            padding: 10px;
            margin-bottom: 20px;
            border-radius: 8px;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>文章修改</h2>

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

    <form method="post" action="article.do">
        <table>
            <tr>
                <td>文章編號:</td>
                <td>${articleVO.article_id}</td>
            </tr>

            <tr>
                <td>文章總類:</td>
                <td>
                    <select size="1" name="forum_type_id">
                        <c:forEach var="forumTypeVO" items="${forumTypes}">
                            <option value="${forumTypeVO.forum_type_id}" 
                                <c:if test="${forumTypeVO.forum_type_id == articleVO.forum_type_id}">selected</c:if>>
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
                <td><input type="text" name="content" value="${articleVO.content}"></td>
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
                    <input type="checkbox" name="is_pinned" value="1"
                        <c:if test="${articleVO.is_pinned == 1}">checked</c:if>> 是
                </td>
            </tr>

            <tr>
                <td colspan="2" class="center-submit">
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="article_id" value="${articleVO.article_id}">
                    <input type="submit" value="送出修改">
                </td>
            </tr>
        </table>
    </form>
</div>

</body>
</html>
