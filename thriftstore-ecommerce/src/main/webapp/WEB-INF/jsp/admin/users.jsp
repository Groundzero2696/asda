<%@ include file="/WEB-INF/jsp/admin/partials/admin_header.jsp" %>
<%
  request.setAttribute("pageTitle", "Users");
%>

<div class="hero">
  <h1 class="h1">Users</h1>
  <p class="p">Change roles and activate/deactivate accounts.</p>
</div>

<div class="card">
  <div class="pad">
    <table class="table">
      <tr><th>ID</th><th>Name</th><th>Email</th><th>Role</th><th>Active</th><th>Actions</th></tr>
      <c:forEach var="u" items="${users}">
        <tr>
          <td><c:out value="${u.id}"/></td>
          <td><c:out value="${u.name}"/></td>
          <td><c:out value="${u.email}"/></td>
          <td><c:out value="${u.role}"/></td>
          <td>
            <c:choose>
              <c:when test="${u.active}"><span class="pill ok">Yes</span></c:when>
              <c:otherwise><span class="pill bad">No</span></c:otherwise>
            </c:choose>
          </td>
          <td>
            <form method="post" action="${ctx}/admin/user-update" style="display:flex; gap:8px; flex-wrap:wrap">
              <input type="hidden" name="id" value="${u.id}"/>
              <select name="role">
                <option value="USER" <c:if test="${u.role == 'USER'}">selected</c:if>>USER</option>
                <option value="ADMIN" <c:if test="${u.role == 'ADMIN'}">selected</c:if>>ADMIN</option>
              </select>
              <select name="active">
                <option value="true" <c:if test="${u.active}">selected</c:if>>Active</option>
                <option value="false" <c:if test="${not u.active}">selected</c:if>>Inactive</option>
              </select>
              <button class="btn small primary" type="submit">Save</button>
            </form>
          </td>
        </tr>
      </c:forEach>
    </table>
  </div>
</div>

<%@ include file="/WEB-INF/jsp/admin/partials/admin_footer.jsp" %>
