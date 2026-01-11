<%@ include file="/WEB-INF/jsp/admin/partials/admin_header.jsp" %>
<%
  request.setAttribute("pageTitle", "Orders");
%>

<div class="hero">
  <h1 class="h1">Orders</h1>
  <p class="p">Update order statuses to demonstrate backend processing.</p>
</div>

<div class="card">
  <div class="pad">
    <table class="table">
      <tr><th>#</th><th>Date</th><th>User</th><th>Status</th><th>Total</th><th>Actions</th></tr>
      <c:forEach var="o" items="${orders}">
        <tr>
          <td><c:out value="${o.id}"/></td>
          <td><c:out value="${o.createdAt}"/></td>
          <td><c:out value="${o.userEmail}"/></td>
          <td><c:out value="${o.status}"/></td>
          <td>RM <c:out value="${o.total}"/></td>
          <td>
            <form method="post" action="${ctx}/admin/order-update" style="display:flex; gap:8px; flex-wrap:wrap">
              <input type="hidden" name="id" value="${o.id}"/>
              <select name="status">
                <c:forEach var="s" items="${statuses}">
                  <option value="${s}" <c:if test="${o.status == s}">selected</c:if>><c:out value="${s}"/></option>
                </c:forEach>
              </select>
              <button class="btn small primary" type="submit">Update</button>
            </form>
          </td>
        </tr>
      </c:forEach>
    </table>
  </div>
</div>

<%@ include file="/WEB-INF/jsp/admin/partials/admin_footer.jsp" %>
