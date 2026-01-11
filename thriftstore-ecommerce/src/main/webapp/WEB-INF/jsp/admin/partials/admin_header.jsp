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
  <title>Admin • <c:out value="${pageTitle}" default="ThriftStore"/></title>
  <link rel="stylesheet" href="${ctx}/assets/css/styles.css"/>
  <script>window.__CTX = "<c:out value='${ctx}'/>";</script>
</head>
<body>
  <div class="nav">
    <div class="container">
      <div class="row">
        <a class="brand" href="${ctx}/admin">
          <span>Admin</span>
          <span class="badge">ThriftStore</span>
        </a>
        <div class="navlinks">
          <a class="btn small" href="${ctx}/admin/products">Products</a>
          <a class="btn small" href="${ctx}/admin/orders">Orders</a>
          <a class="btn small" href="${ctx}/admin/users">Users</a>
          <a class="btn small" href="${ctx}/">Storefront</a>
          <a class="btn small danger" href="${ctx}/logout">Logout</a>
        </div>
      </div>
    </div>
  </div>

  <div id="toast" class="toast"></div>
  <script src="${ctx}/assets/js/app.js" defer></script>

  <div class="container">
