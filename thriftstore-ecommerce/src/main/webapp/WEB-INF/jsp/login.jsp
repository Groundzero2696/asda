<%@ include file="/WEB-INF/jsp/partials/header.jsp" %>
<%
  request.setAttribute("pageTitle", "Login • ThriftStore");
%>

<div class="hero">
  <h1 class="h1">Login</h1>
  <p class="p">Use the seeded accounts from README, or register a new account.</p>
</div>

<div class="card">
  <div class="pad">
    <c:if test="${not empty error}">
      <div class="pill bad"><c:out value="${error}"/></div>
      <div style="height:12px"></div>
    </c:if>

    <form method="post" action="${ctx}/login" class="formRow" id="loginForm">
      <div class="span6">
        <label>Email</label>
        <input class="input" name="email" type="email" required/>
      </div>
      <div class="span6">
        <label>Password</label>
        <input class="input" name="password" type="password" required minlength="6"/>
      </div>
      <div class="span12">
        <button class="btn primary" type="submit">Sign in</button>
        <a class="btn" href="${ctx}/register">Register</a>
      </div>
    </form>
  </div>
</div>

<script>
document.addEventListener("DOMContentLoaded", ()=>{
  const f = document.getElementById("loginForm");
  f.addEventListener("submit", (e)=>{
    const email = f.email.value.trim();
    if(!email.includes("@")){
      e.preventDefault();
      ThriftUI.toast("Please enter a valid email", false);
    }
  });
});
</script>

<%@ include file="/WEB-INF/jsp/partials/footer.jsp" %>
