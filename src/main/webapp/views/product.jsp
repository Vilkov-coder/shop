<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List, domain.Product"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Товары"/>
</jsp:include>

<%
List<Product> products = (List<Product>) request.getAttribute("products");
%>

<h3>Товары</h3>

<table class="table table-bordered">
<tr>
    <th>ID</th>
    <th>Название</th>
    <th>Бренд</th>
    <th>Количество</th>
    <th>Цена</th>
    <th>Действия</th>
</tr>

<%
for (Product p : products) {
%>
<tr>
    <td><%= p.getProductId() %></td>
    <td><%= p.getNameProduct() %></td>
    <td><%= p.getTrademark() %></td>
    <td><%= p.getCount() %></td>
    <td><%= p.getCost() %></td>
    <td>
        <a class="btn btn-warning btn-sm" href="editproduct?id=<%= p.getProductId() %>">Edit</a>
        <a class="btn btn-danger btn-sm" href="deleteproduct?id=<%= p.getProductId() %>">Delete</a>
    </td>
</tr>
<%
}
%>
</table>

<h4>Добавить товар</h4>

<form method="POST" action="product">
    <input class="form-control mb-2" name="name" placeholder="Название">
    <input class="form-control mb-2" name="trademark" placeholder="Бренд">
    <input class="form-control mb-2" name="count" type="number" placeholder="Количество">
    <input class="form-control mb-2" name="cost" type="number" placeholder="Цена">

    <button class="btn btn-success">Добавить</button>
</form>

<jsp:include page="footer.jsp"/>