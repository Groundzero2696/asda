<%@ include file="/WEB-INF/jsp/admin/partials/admin_header.jsp" %>
<%
  request.setAttribute("pageTitle", "Dashboard");
%>

<div class="hero">
  <h1 class="h1">Dashboard</h1>
  <p class="p">Quick overview for administrators.</p>
</div>

<div class="grid">
  <div class="card col-4"><div class="pad kpi">
    <div class="big"><c:out value="${stats.productCount}"/></div>
    <div class="small">Products</div>
  </div></div>

  <div class="card col-4"><div class="pad kpi">
    <div class="big"><c:out value="${stats.userCount}"/></div>
    <div class="small">Users</div>
  </div></div>

  <div class="card col-4"><div class="pad kpi">
    <div class="big"><c:out value="${stats.orderCount}"/></div>
    <div class="small">Orders</div>
  </div></div>
</div>

<div style="height:14px"></div>

<div class="card">
  <div class="pad">
    <h3>Recent orders</h3>
    <table class="table">
      <tr><th>#</th><th>Date</th><th>User</th><th>Status</th><th>Total</th></tr>
      <c:forEach var="o" items="${recentOrders}">
        <tr>
          <td><c:out value="${o.id}"/></td>
          <td><c:out value="${o.createdAt}"/></td>
          <td><c:out value="${o.userEmail}"/></td>
          <td><c:out value="${o.status}"/></td>
          <td>RM <c:out value="${o.total}"/></td>
        </tr>
      </c:forEach>
    </table>
  </div>
</div>

<%@ include file="/WEB-INF/jsp/admin/partials/admin_footer.jsp" %>
