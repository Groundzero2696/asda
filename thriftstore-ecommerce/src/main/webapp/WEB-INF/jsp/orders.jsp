<%@ include file="/WEB-INF/jsp/partials/header.jsp" %>
<%
  request.setAttribute("pageTitle", "My Orders • ThriftStore");
%>

<div class="hero">
  <h1 class="h1">My Orders</h1>
  <p class="p">Track your purchases.</p>
</div>

<div class="card">
  <div class="pad">
    <c:choose>
      <c:when test="${empty orders}">
        <p class="p">No orders yet.</p>
        <a class="btn primary" href="${ctx}/products">Shop now</a>
      </c:when>
      <c:otherwise>
        <table class="table">
          <tr>
            <th>Order #</th>
            <th>Date</th>
            <th>Status</th>
            <th>Total</th>
            <th>Shipping</th>
          </tr>
          <c:forEach var="o" items="${orders}">
            <tr>
              <td><c:out value="${o.id}"/></td>
              <td><c:out value="${o.createdAt}"/></td>
              <td>
                <c:choose>
                  <c:when test="${o.status == 'PAID' || o.status == 'COMPLETED'}"><span class="pill ok"><c:out value="${o.status}"/></span></c:when>
                  <c:when test="${o.status == 'PENDING'}"><span class="pill warn"><c:out value="${o.status}"/></span></c:when>
                  <c:otherwise><span class="pill"><c:out value="${o.status}"/></span></c:otherwise>
                </c:choose>
              </td>
              <td>RM <c:out value="${o.total}"/></td>
              <td><c:out value="${o.shipToName}"/> • <c:out value="${o.phone}"/></td>
            </tr>
          </c:forEach>
        </table>
      </c:otherwise>
    </c:choose>
  </div>
</div>

<%@ include file="/WEB-INF/jsp/partials/footer.jsp" %>
