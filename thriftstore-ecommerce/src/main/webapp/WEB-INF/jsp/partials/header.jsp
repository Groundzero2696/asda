<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
  String ctx = request.getContextPath();
  request.setAttribute("ctx", ctx);
%>
<!doctype html>
<html>
<head>
  <meta charset="utf-8"/>
  <meta name="viewport" content="width=device-width,initial-scale=1"/>
  <title><c:out value="${pageTitle}" default="ThriftStore"/></title>
  <link rel="stylesheet" href="${ctx}/assets/css/styles.css"/>
  <script>window.__CTX = "<c:out value='${ctx}'/>";</script>
</head>
<body>
  <div class="nav">
    <div class="container">
      <div class="row">
        <a class="brand" href="${ctx}/">
          <span>ThriftStore</span>
          <span class="badge">CAT201</span>
        </a>
        <div class="navlinks">
          <a class="btn small" href="${ctx}/products">Shop</a>
          <a class="btn small" href="${ctx}/cart">Cart <span class="badge" id="cartCount">0</span></a>

          <c:choose>
            <c:when test="${not empty sessionScope.authUser}">
              <a class="btn small" href="${ctx}/orders">My Orders</a>
              <c:if test="${sessionScope.authUser.role == 'ADMIN'}">
                <a class="btn small primary" href="${ctx}/admin">Admin</a>
              </c:if>
              <a class="btn small danger" href="${ctx}/logout">Logout</a>
            </c:when>
            <c:otherwise>
              <a class="btn small" href="${ctx}/login">Login</a>
              <a class="btn small primary" href="${ctx}/register">Register</a>
            </c:otherwise>
          </c:choose>
        </div>
      </div>
    </div>
  </div>

  <div id="toast" class="toast"></div>
  <script src="${ctx}/assets/js/app.js" defer></script>

  <div class="container">
