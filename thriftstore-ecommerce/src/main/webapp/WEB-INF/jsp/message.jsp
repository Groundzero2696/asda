<%@ include file="/WEB-INF/jsp/partials/header.jsp" %>
<%
  request.setAttribute("pageTitle", "Message • ThriftStore");
%>

<div class="hero">
  <h1 class="h1"><c:out value="${title}"/></h1>
  <p class="p"><c:out value="${message}"/></p>
  <div style="display:flex; gap:10px; flex-wrap:wrap">
    <a class="btn primary" href="${ctx}/products">Shop</a>
    <a class="btn" href="${ctx}/">Home</a>
  </div>
</div>

<%@ include file="/WEB-INF/jsp/partials/footer.jsp" %>
