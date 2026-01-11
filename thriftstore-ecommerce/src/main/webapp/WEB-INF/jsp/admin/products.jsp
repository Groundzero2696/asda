<%@ include file="/WEB-INF/jsp/admin/partials/admin_header.jsp" %>
<%
  request.setAttribute("pageTitle", "Products");
%>

<div class="hero">
  <h1 class="h1">Products</h1>
  <p class="p">Create, edit, and delete thrift items.</p>
  <a class="btn primary" href="${ctx}/admin/product-edit">+ New Product</a>
</div>

<div class="card">
  <div class="pad">
    <table class="table">
      <tr><th>ID</th><th>Name</th><th>Category</th><th>Price</th><th>Stock</th><th></th></tr>
      <c:forEach var="p" items="${products}">
        <tr>
          <td><c:out value="${p.id}"/></td>
          <td><c:out value="${p.name}"/></td>
          <td><c:out value="${p.category}"/></td>
          <td>RM <c:out value="${p.price}"/></td>
          <td><c:out value="${p.stock}"/></td>
          <td style="display:flex; gap:8px; flex-wrap:wrap">
            <a class="btn small" href="${ctx}/admin/product-edit?id=${p.id}">Edit</a>
            <form method="post" action="${ctx}/admin/product-delete" onsubmit="return confirm('Delete product?')">
              <input type="hidden" name="id" value="${p.id}"/>
              <button class="btn small danger" type="submit">Delete</button>
            </form>
          </td>
        </tr>
      </c:forEach>
    </table>
  </div>
</div>

<%@ include file="/WEB-INF/jsp/admin/partials/admin_footer.jsp" %>
