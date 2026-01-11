<%@ include file="/WEB-INF/jsp/partials/header.jsp" %>
<%
  request.setAttribute("pageTitle", "Home • ThriftStore");
%>
<div class="hero">
  <h1 class="h1">Quality thrift finds, delivered.</h1>
  <p class="p">Browse curated second-hand items. Add to cart instantly with JavaScript-powered actions.</p>
  <div style="display:flex; gap:10px; flex-wrap:wrap">
    <a class="btn primary" href="${ctx}/products">Start Shopping</a>
    <a class="btn" href="${ctx}/login">Sign in</a>
  </div>
</div>

<div class="grid">
  <div class="card col-8">
    <div class="pad">
      <h3>Featured items</h3>
      <div class="grid">
        <c:forEach var="p" items="${featured}">
          <div class="card col-4">
            <div class="pad">
              <div class="pill"><span class="badge">RM <c:out value="${p.price}"/></span> <c:out value="${p.category}"/></div>
              <h3 style="margin-top:10px"><c:out value="${p.name}"/></h3>
              <p class="p"><c:out value="${p.shortDesc}"/></p>
              <div style="display:flex; gap:8px; flex-wrap:wrap">
                <a class="btn small" href="${ctx}/product?id=${p.id}">View</a>
                <a class="btn small primary" href="#" data-add-to-cart="${p.id}">Add to Cart</a>
              </div>
            </div>
          </div>
        </c:forEach>
      </div>
    </div>
  </div>

  <div class="card col-4">
    <div class="pad">
      <h3>Quick search</h3>
      <p class="p">Type to see suggestions (AJAX).</p>
      <input class="input" placeholder="e.g. jacket, shoes..." data-live-search />
      <div id="searchResults" style="display:flex; flex-wrap:wrap; gap:8px; margin-top:12px"></div>
      <div style="margin-top:14px">
        <a class="btn" href="${ctx}/products">All products</a>
      </div>
    </div>
  </div>
</div>
<%@ include file="/WEB-INF/jsp/partials/footer.jsp" %>
