<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html><html lang="en"><head><title>Log in | EMS</title><%@ include file="style.jspf" %></head><body>
<header><strong>Employee Management System</strong></header>
<main><div class="card"><h1>Log in</h1>
<p class="err">${error}</p>
<form method="post" action="${pageContext.request.contextPath}/login">
<input type="hidden" name="csrf" value="${sessionScope.csrf}">
<label>Login ID <input name="loginId" maxlength="50" required></label>
<label>Password <input type="password" name="password" maxlength="128" required></label>
<button>Log in</button></form>
<a href="${pageContext.request.contextPath}/register">New user? Register</a>
</div></main></body></html>