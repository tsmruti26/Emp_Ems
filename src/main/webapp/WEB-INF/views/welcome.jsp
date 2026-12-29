<%@ page import="java.util.List,com.ems.User,org.springframework.web.util.HtmlUtils" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html><html><head><style>body{font-family:Arial;background:#f3f5f8;margin:30px}.box{background:#fff;padding:24px;max-width:420px;margin:auto;border-radius:8px}input,select,textarea{width:100%;padding:8px;margin:6px 0;box-sizing:border-box}button{padding:10px 20px}table{border-collapse:collapse;width:100%}td,th{border:1px solid #ccc;padding:8px}.err{color:#b00}</style></head><body>
<h2>Hello, <%= HtmlUtils.htmlEscape((String) session.getAttribute("userName")) %>!</h2>
<a href="${pageContext.request.contextPath}/logout">Logout</a>
<h3>Registered Users</h3>
<table>
<tr><th>ID</th><th>Name</th><th>DOB</th><th>Gender</th><th>Address</th><th>City</th><th>State</th><th>Login ID</th></tr>
<% for (User u : (List<User>) request.getAttribute("users")) { %>
<tr>
  <td><%= u.getId() %></td>
  <td><%= HtmlUtils.htmlEscape(u.getName()) %></td>
  <td><%= u.getDob() %></td>
  <td><%= HtmlUtils.htmlEscape(u.getGender()) %></td>
  <td><%= HtmlUtils.htmlEscape(u.getAddress()) %></td>
  <td><%= HtmlUtils.htmlEscape(u.getCity()) %></td>
  <td><%= HtmlUtils.htmlEscape(u.getState()) %></td>
  <td><%= HtmlUtils.htmlEscape(u.getLoginId()) %></td>
</tr>
<% } %>
</table></body></html>
