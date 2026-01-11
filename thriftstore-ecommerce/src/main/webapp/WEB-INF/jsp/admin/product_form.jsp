<%@ include file="/WEB-INF/jsp/admin/partials/admin_header.jsp" %>
<%
  request.setAttribute("pageTitle", "Product Form");
%>

<div class="hero">
  <h1 class="h1"><c:out value="${formTitle}"/></h1>
  <p class="p">Fields are validated server-side; basic JS hints are included.</p>
</div>

<div class="card">
  <div class="pad">
    <c:if test="${not empty error}">
      <div class="pill bad"><c:out value="${error}"/></div>
      <div style="height:12px"></div>
    </c:if>

    <form method="post" action="${ctx}/admin/product-edit" class="formRow" id="productForm">
      <input type="hidden" name="id" value="<c:out value='${product.id}'/>"/>
      <div class="span6">
        <label>Name</label>
        <input class="input" name="name" required value="<c:out value='${product.name}'/>"/>
      </div>
      <div class="span6">
        <label>Category</label>
        <input class="input" name="category" required value="<c:out value='${product.category}'/>"/>
      </div>
      <div class="span6">
        <label>Price (RM)</label>
        <input class="input" name="price" type="number" step="0.01" min="0.01" required value="<c:out value='${product.price}'/>"/>
      </div>
      <div class="span6">
        <label>Stock</label>
        <input class="input" name="stock" type="number" min="0" required value="<c:out value='${product.stock}'/>"/>
      </div>
      <div class="span6">
        <label>Condition</label>
        <select name="condition">
          <c:forEach var="c" items="${conditions}">
            <option value="${c}" <c:if test="${product.condition == c}">selected</c:if>><c:out value="${c}"/></option>
          </c:forEach>
        </select>
      </div>
      <div class="span6">
        <label>Size</label>
        <input class="input" name="size" value="<c:out value='${product.size}'/>" placeholder="e.g. S / M / L / One size"/>
      </div>

      <div class="span12">
        <label>Short Description</label>
        <input class="input" name="shortDesc" maxlength="120" required value="<c:out value='${product.shortDesc}'/>"/>
      </div>
      <div class="span12">
        <label>Long Description</label>
        <textarea class="input" name="longDesc" rows="4" required><c:out value="${product.longDesc}"/></textarea>
      </div>

      <div class="span12" style="display:flex; gap:10px; flex-wrap:wrap">
        <button class="btn primary" type="submit">Save</button>
        <a class="btn" href="${ctx}/admin/products">Cancel</a>
      </div>
    </form>
  </div>
</div>

<script>
document.addEventListener("DOMContentLoaded", ()=>{
  const f = document.getElementById("productForm");
  f.addEventListener("submit", (e)=>{
    const price = parseFloat(f.price.value || "0");
    if(isNaN(price) || price <= 0){
      e.preventDefault();
      ThriftUI.toast("Price must be > 0", false);
    }
  });
});
</script>

<%@ include file="/WEB-INF/jsp/admin/partials/admin_footer.jsp" %>
