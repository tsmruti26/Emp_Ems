<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html><html lang="en"><head><title>Register | EMS</title><%@ include file="style.jspf" %></head><body>
<header><strong>Employee Management System</strong></header>
<main><div class="card"><h1>Employee registration</h1>
<p class="err">${error}</p>
<form method="post" action="${pageContext.request.contextPath}/register">
<input type="hidden" name="csrf" value="${sessionScope.csrf}">
<label>Name <input name="name" maxlength="100" required></label>
<label>Date of birth <input type="date" name="dob" required></label>
<label>Gender <select name="gender" required><option value="">Select</option><option>Female</option><option>Male</option><option>Other</option></select></label>
<label>Address <textarea name="address" maxlength="255" required></textarea></label>
<label>City <input name="city" maxlength="100" required></label>
<label>State <input name="state" maxlength="100" required></label>
<label>Login ID <input name="loginId" maxlength="50" required></label>
<label>Password (at least 8 characters) <input type="password" name="password" minlength="8" maxlength="128" required></label>
<button>Register</button></form>
<a href="${pageContext.request.contextPath}/login">Already registered? Log in</a>
</div></main></body></html>