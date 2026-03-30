<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*, domain.*"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Скидки"/>
</jsp:include>

<%
List<DiscountProduct> list = (List<DiscountProduct>) request.getAttribute("discounts");
List<Product> products = (List<Product>) request.getAttribute("products");
List<DiscountType> types = (List<DiscountType>) request.getAttribute("types");
List<DiscountStatus> statuses = (List<DiscountStatus>) request.getAttribute("statuses");
%>

<h3>Скидки</h3>

<table class="table table-bordered">
<tr>
    <th>ID</th>
    <th>Товар</th>
    <th>Тип скидки</th>
    <th>Статус</th>
    <th>Даты</th>
    <th>Действия</th>
</tr>

<%
for (DiscountProduct d : list) {
%>
<tr>
    <td><%= d.getDiscountProductId() %></td>
    <td><%= d.getProductName() %></td>
    <td><%= d.getDiscountTypeName() %></td>
    <td><%= d.getDiscountStatusName() %></td>
    <td><%= d.getStartDate() %> - <%= d.getFinishDate() %></td>
    <td>
        <a class="btn btn-warning btn-sm" href="editdiscountproduct?id=<%= d.getDiscountProductId() %>">Edit</a>
        <a class="btn btn-danger btn-sm" href="deletediscountproduct?id=<%= d.getDiscountProductId() %>">Delete</a>
    </td>
</tr>
<%
}
%>
</table>

<h4>Добавить скидку</h4>

<form method="POST" action="discountproduct">

<select class="form-select mb-2" name="productId">
<%
for (Product p : products) {
%>
<option value="<%= p.getProductId() %>">
    <%= p.getNameProduct() %>
</option>
<%
}
%>
</select>

<select class="form-select mb-2" name="typeId">
<%
for (DiscountType t : types) {
%>
<option value="<%= t.getDiscountTypeId() %>">
    <%= t.getDiscountTypeName() %>
</option>
<%
}
%>
</select>

<select class="form-select mb-2" name="statusId">
<%
for (DiscountStatus s : statuses) {
%>
<option value="<%= s.getDiscountStatusId() %>">
    <%= s.getDiscountStatusName() %>
</option>
<%
}
%>
</select>

<input class="form-control mb-2" type="date" name="startDate">
<input class="form-control mb-2" type="date" name="finishDate">

<button class="btn btn-success">Добавить</button>
</form>

<jsp:include page="footer.jsp"/>