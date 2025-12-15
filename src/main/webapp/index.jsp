<%@ page
    language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    isELIgnored="false"
%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang Chủ - LAB 5</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f7f6;
            color: #333;
            padding: 40px;
            display: flex;
            justify-content: center;
            align-items: flex-start;
            min-height: 100vh;
        }
        .container {
            background-color: #ffffff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 8px 25px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 600px;
        }
        h1 {
            color: #007bff;
            border-bottom: 3px solid #007bff;
            padding-bottom: 10px;
            margin-bottom: 30px;
            text-align: center;
        }
        .section {
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 8px;
            border: 1px solid #e0e0e0;
        }
        .session-info {
            background-color: #e6f7ff; /* Light blue */
            border-left: 5px solid #007bff;
        }
        .visitor-info {
            background-color: #e8fce8; /* Light green */
            border-left: 5px solid #28a745;
        }
        .filter-info {
            background-color: #fce4ff; /* Light purple */
            border-left: 5px solid #6f42c1;
        }
        strong {
            font-weight: 600;
        }
        a {
            color: #dc3545;
            text-decoration: none;
            font-weight: 500;
        }
        a:hover {
            text-decoration: underline;
        }
        code {
            background-color: #f0f0f0;
            padding: 2px 4px;
            border-radius: 3px;
            font-family: monospace;
            color: #555;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>LAB 5: Web Listener & Filter</h1>

        <%-- BÀI 1: Session Information --%>
        <div class="section session-info">
            <h2>Thông tin Phiên làm việc </h2>
            <c:choose>
                <c:when test="${not empty sessionScope.user}">
                    <p style="color: #0056b3;">
                        Xin chào, <strong>${sessionScope.user.fullname}</strong>!
                        (Vai trò: ${sessionScope.user.admin ? 'ADMIN' : 'USER'})
                    </p>
                    <p><a href="${pageContext.request.contextPath}/logout">Đăng xuất</a></p>
                </c:when>
                <c:otherwise>
                    <p>Bạn chưa đăng nhập.</p>
                    <p><a href="${pageContext.request.contextPath}/login" style="color: #007bff;">Đăng nhập ngay</a></p>
                </c:otherwise>
            </c:choose>
        </div>

        <%-- BÀI 2: Application Scope Information --%>
        <div class="section visitor-info">
            <h2>Bộ đếm Khách viếng thăm </h2>
            <p><strong>Tổng số khách viếng thăm:</strong> <span style="color: #28a745; font-weight: bold; font-size: 1.5em;">${applicationScope.visitors}</span></p>
        </div>

        <%-- BÀI 4: Filter Information --%>
        <div class="section filter-info">
            <h2>Kiểm tra Filter </h2>
            <p style="color: #6f42c1;">Thông điệp từ Filter 1: <strong>${requestScope.hello}</strong></p>
            <p>URI hiện tại: <code><%= request.getRequestURI() %></code></p>
        </div>

    </div>
</body>
</html>