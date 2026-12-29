<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html><html><head><style>body{font-family:Arial;background:#f3f5f8;margin:30px}.box{background:#fff;padding:24px;max-width:420px;margin:auto;border-radius:8px}input,select,textarea{width:100%;padding:8px;margin:6px 0;box-sizing:border-box}button{padding:10px 20px}table{border-collapse:collapse;width:100%}td,th{border:1px solid #ccc;padding:8px}.err{color:#b00}</style></head><body>
<div class="box">
<h2>Login</h2>
<p class="err">${error}</p>
<form method="post" action="${pageContext.request.contextPath}/login">
  <input name="loginId" placeholder="Login ID" required>
  <input type="password" name="password" placeholder="Password" required>
  <button>Login</button>
</form>
<a href="${pageContext.request.contextPath}/register">New user? Register</a>
</div></body></html>
