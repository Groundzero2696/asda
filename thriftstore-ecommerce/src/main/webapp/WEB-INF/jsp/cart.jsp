<%@ include file="/WEB-INF/jsp/partials/header.jsp" %>
<%
  request.setAttribute("pageTitle", "Cart • ThriftStore");
%>

<div class="hero">
  <h1 class="h1">Your Cart</h1>
  <p class="p">Update quantities to recalculate totals.</p>
</div>

<div class="card">
  <div class="pad">
    <c:choose>
      <c:when test="${empty cartItems}">
        <p class="p">Your cart is empty.</p>
        <a class="btn primary" href="${ctx}/products">Browse products</a>
      </c:when>
      <c:otherwise>
        <table class="table">
          <tr>
            <th>Item</th>
            <th>Price</th>
            <th style="width:140px">Qty</th>
            <th>Subtotal</th>
            <th></th>
          </tr>
          <c:forEach var="it" items="${cartItems}">
            <tr>
              <td>
                <a href="${ctx}/product?id=${it.product.id}"><c:out value="${it.product.name}"/></a>
                <div class="badge"><c:out value="${it.product.category}"/></div>
              </td>
              <td>RM <c:out value="${it.product.price}"/></td>
              <td>
                <input class="input" type="number" min="1" max="99" value="${it.qty}" data-cart-qty="${it.product.id}"/>
              </td>
              <td>RM <c:out value="${it.subtotal}"/></td>
              <td><a class="btn small danger" href="#" data-cart-remove="${it.product.id}">Remove</a></td>
            </tr>
          </c:forEach>
        </table>

        <div style="display:flex; justify-content:space-between; align-items:center; margin-top:14px; flex-wrap:wrap; gap:10px">
          <div class="pill ok"><strong>Total:</strong>&nbsp;RM <c:out value="${cartTotal}"/></div>
          <div style="display:flex; gap:10px">
            <a class="btn" href="${ctx}/products">Continue shopping</a>
            <a class="btn primary" href="${ctx}/checkout">Checkout</a>
          </div>
        </div>

      </c:otherwise>
    </c:choose>
  </div>
</div>

<%@ include file="/WEB-INF/jsp/partials/footer.jsp" %>
