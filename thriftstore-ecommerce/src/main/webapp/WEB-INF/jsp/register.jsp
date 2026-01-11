<%@ include file="/WEB-INF/jsp/partials/header.jsp" %>
<%
  request.setAttribute("pageTitle", "Register • ThriftStore");
%>

<div class="hero">
  <h1 class="h1">Register</h1>
  <p class="p">Create a customer account.</p>
</div>

<div class="card">
  <div class="pad">
    <c:if test="${not empty error}">
      <div class="pill bad"><c:out value="${error}"/></div>
      <div style="height:12px"></div>
    </c:if>

    <form method="post" action="${ctx}/register" class="formRow" id="regForm">
      <div class="span6">
        <label>Name</label>
        <input class="input" name="name" required/>
      </div>
      <div class="span6">
        <label>Email</label>
        <input class="input" name="email" type="email" required/>
      </div>
      <div class="span6">
        <label>Password</label>
        <input class="input" name="password" type="password" required minlength="6"/>
      </div>
      <div class="span6">
        <label>Confirm Password</label>
        <input class="input" name="confirm" type="password" required minlength="6"/>
      </div>
      <div class="span12">
        <button class="btn primary" type="submit">Create Account</button>
        <a class="btn" href="${ctx}/login">Back to login</a>
      </div>
    </form>
  </div>
</div>

<script>
document.addEventListener("DOMContentLoaded", ()=>{
  const f = document.getElementById("regForm");
  f.addEventListener("submit", (e)=>{
    if(f.password.value !== f.confirm.value){
      e.preventDefault();
      ThriftUI.toast("Passwords do not match", false);
    }
  });
});
</script>

<%@ include file="/WEB-INF/jsp/partials/footer.jsp" %>
