<%@ include file="/WEB-INF/jsp/partials/header.jsp" %>
<%
  request.setAttribute("pageTitle", "Checkout • ThriftStore");
%>

<div class="hero">
  <h1 class="h1">Checkout</h1>
  <p class="p">Provide shipping details. Order will be created in the database.</p>
</div>

<div class="grid">
  <div class="card col-8">
    <div class="pad">
      <form method="post" action="${ctx}/checkout" class="formRow">
        <div class="span12">
          <label>Full Name</label>
          <input class="input" name="fullName" required/>
        </div>
        <div class="span12">
          <label>Address</label>
          <textarea class="input" name="address" rows="3" required></textarea>
        </div>
        <div class="span6">
          <label>Phone</label>
          <input class="input" name="phone" required/>
        </div>
        <div class="span6">
          <label>Payment Method</label>
          <select name="payment" required>
            <option value="COD">Cash on Delivery</option>
            <option value="CARD">Card (demo)</option>
            <option value="FPX">FPX (demo)</option>
          </select>
        </div>

        <div class="span12">
          <button class="btn primary" type="submit" style="width:100%">Place Order</button>
        </div>
      </form>
    </div>
  </div>

  <div class="card col-4">
    <div class="pad">
      <h3>Summary</h3>
      <c:if test="${empty cartItems}">
        <p class="p">Your cart is empty.</p>
        <a class="btn" href="${ctx}/products" style="width:100%">Browse</a>
      </c:if>

      <c:if test="${not empty cartItems}">
        <table class="table">
          <c:forEach var="it" items="${cartItems}">
            <tr>
              <td><c:out value="${it.product.name}"/></td>
              <td>x<c:out value="${it.qty}"/></td>
              <td>RM <c:out value="${it.subtotal}"/></td>
            </tr>
          </c:forEach>
        </table>
        <div style="margin-top:14px" class="pill ok"><strong>Total:</strong>&nbsp;RM <c:out value="${cartTotal}"/></div>
      </c:if>
    </div>
  </div>
</div>

<%@ include file="/WEB-INF/jsp/partials/footer.jsp" %>
