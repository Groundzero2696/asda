<%@ include file="/WEB-INF/jsp/partials/header.jsp" %>
<%
  request.setAttribute("pageTitle", "Shop • ThriftStore");
%>

<div class="hero">
  <h1 class="h1">Shop</h1>
  <p class="p">Filter by category or search by name. Add items with one click.</p>
</div>

<div class="card">
  <div class="pad">
    <form method="get" action="${ctx}/products" class="formRow">
      <div class="span6">
        <input class="input" name="q" placeholder="Search..." value="<c:out value='${param.q}'/>"/>
      </div>
      <div class="span4">
        <select name="cat">
          <option value="">All categories</option>
          <c:forEach var="c" items="${categories}">
            <option value="${c}" <c:if test="${param.cat == c}">selected</c:if>><c:out value="${c}"/></option>
          </c:forEach>
        </select>
      </div>
      <div class="span2">
        <button class="btn primary" type="submit" style="width:100%">Search</button>
      </div>
    </form>
  </div>
</div>

<div style="height:14px"></div>

<div class="grid">
  <c:forEach var="p" items="${products}">
    <div class="card col-3">
      <div class="pad">
        <div class="pill"><span class="badge">RM <c:out value="${p.price}"/></span> <c:out value="${p.category}"/></div>
        <h3 style="margin-top:10px"><c:out value="${p.name}"/></h3>
        <p class="p"><c:out value="${p.shortDesc}"/></p>
        <div style="display:flex; gap:8px; flex-wrap:wrap">
          <a class="btn small" href="${ctx}/product?id=${p.id}">View</a>
          <a class="btn small primary" href="#" data-add-to-cart="${p.id}">Add</a>
        </div>
      </div>
    </div>
  </c:forEach>
</div>

<%@ include file="/WEB-INF/jsp/partials/footer.jsp" %>
