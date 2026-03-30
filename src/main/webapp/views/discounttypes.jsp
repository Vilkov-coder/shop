<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List, domain.DiscountType"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Типы скидок"/>
</jsp:include>

<%
List<DiscountType> list = (List<DiscountType>) request.getAttribute("types");
%>

<h3>Типы скидок</h3>

<table class="table table-bordered">
<tr>
    <th>ID</th>
    <th>Название</th>
    <th>%</th>
    <th>Описание</th>
    <th>Действия</th>
</tr>

<%
for (DiscountType d : list) {
%>
<tr>
    <td><%= d.getDiscountTypeId() %></td>
    <td><%= d.getDiscountTypeName() %></td>
    <td><%= d.getDiscountPercent() %></td>
    <td><%= d.getDescription() %></td>
    <td>
        <a class="btn btn-warning btn-sm" href="editdiscounttype?id=<%= d.getDiscountTypeId() %>">Edit</a>
        <a class="btn btn-danger btn-sm" href="deletediscounttype?id=<%= d.getDiscountTypeId() %>">Delete</a>
    </td>
</tr>
<%
}
%>
</table>

<h4>Добавить тип скидки</h4>

<form method="POST" action="discounttype">
    <input class="form-control mb-2" name="name" placeholder="Название">
    <input class="form-control mb-2" name="percent" type="number" placeholder="Процент">
    <input class="form-control mb-2" name="description" placeholder="Описание">

    <button class="btn btn-success">Добавить</button>
</form>

<jsp:include page="footer.jsp"/>