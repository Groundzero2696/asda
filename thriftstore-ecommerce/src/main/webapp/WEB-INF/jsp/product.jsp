<%@ include file="/WEB-INF/jsp/partials/header.jsp" %>
<%
  request.setAttribute("pageTitle", "Product • ThriftStore");
%>

<div class="hero">
  <h1 class="h1"><c:out value="${product.name}"/></h1>
  <p class="p"><c:out value="${product.shortDesc}"/></p>
  <div class="pill"><span class="badge">RM <c:out value="${product.price}"/></span> <c:out value="${product.category}"/></div>
</div>

<div class="grid">
  <div class="card col-8">
    <div class="pad">
      <h3>Description</h3>
      <p class="p"><c:out value="${product.longDesc}"/></p>
      <h3>Details</h3>
      <table class="table">
        <tr><th>Condition</th><td><c:out value="${product.condition}"/></td></tr>
        <tr><th>Size</th><td><c:out value="${product.size}"/></td></tr>
        <tr><th>Stock</th><td><c:out value="${product.stock}"/></td></tr>
      </table>
    </div>
  </div>

  <div class="card col-4">
    <div class="pad">
      <h3>Buy</h3>
      <p class="p">Click to add instantly (AJAX).</p>
      <a class="btn primary" href="#" data-add-to-cart="${product.id}" style="width:100%">Add to Cart</a>
      <div style="height:10px"></div>
      <a class="btn" href="${ctx}/cart" style="width:100%">Go to Cart</a>
    </div>
  </div>
</div>

<%@ include file="/WEB-INF/jsp/partials/footer.jsp" %>
