<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List, domain.DiscountStatus"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Статусы скидок"/>
</jsp:include>

<%
List<DiscountStatus> list = (List<DiscountStatus>) request.getAttribute("statuses");
%>

<h3>Статусы скидок</h3>

<table class="table table-bordered">
<tr>
    <th>ID</th>
    <th>Название</th>
    <th>Действия</th>
</tr>

<%
for (DiscountStatus s : list) {
%>
<tr>
    <td><%= s.getDiscountStatusId() %></td>
    <td><%= s.getDiscountStatusName() %></td>
    <td>
        <a class="btn btn-warning btn-sm" href="editdiscountstatus?id=<%= s.getDiscountStatusId() %>">Edit</a>
        <a class="btn btn-danger btn-sm" href="deletediscountstatus?id=<%= s.getDiscountStatusId() %>">Delete</a>
    </td>
</tr>
<%
}
%>
</table>

<h4>Добавить статус</h4>

<form method="POST" action="discountstatus">
    <input class="form-control mb-2" name="name" placeholder="Название">
    <button class="btn btn-success">Добавить</button>
</form>

<jsp:include page="footer.jsp"/>