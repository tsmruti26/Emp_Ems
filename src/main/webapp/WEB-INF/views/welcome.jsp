<%@ page import="java.util.List,com.ems.User,org.springframework.web.util.HtmlUtils" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html><html lang="en"><head><title>Employees | EMS</title><%@ include file="style.jspf" %></head><body>
<header><strong>Hello, <%= HtmlUtils.htmlEscape((String) session.getAttribute("userName")) %></strong>
<a href="${pageContext.request.contextPath}/logout">Log out</a></header>
<main><h1>Registered users</h1><div class="scroll"><table>
<tr><th>ID</th><th>Name</th><th>DOB</th><th>Gender</th><th>Address</th><th>City</th><th>State</th><th>Login ID</th></tr>
<% for (User u : (List<User>) request.getAttribute("users")) { %>
<tr>
<td><%= u.getId() %></td>
<td><%= HtmlUtils.htmlEscape(String.valueOf(u.getName())) %></td>
<td><%= u.getDob() %></td>
<td><%= HtmlUtils.htmlEscape(String.valueOf(u.getGender())) %></td>
<td><%= HtmlUtils.htmlEscape(String.valueOf(u.getAddress())) %></td>
<td><%= HtmlUtils.htmlEscape(String.valueOf(u.getCity())) %></td>
<td><%= HtmlUtils.htmlEscape(String.valueOf(u.getState())) %></td>
<td><%= HtmlUtils.htmlEscape(String.valueOf(u.getLoginId())) %></td>
</tr>
<% } %>
</table></div></main></body></html>