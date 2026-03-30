<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="domain.Product"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Редактировать товар"/>
</jsp:include>

<%
Product p = (Product) request.getAttribute("product");
%>

<h3>Редактировать товар</h3>

<form method="POST" action="editproduct">

    <input type="hidden" name="id" value="<%= p.getProductId() %>">

    <input class="form-control mb-2" name="name" value="<%= p.getNameProduct() %>">
    <input class="form-control mb-2" name="trademark" value="<%= p.getTrademark() %>">
    <input class="form-control mb-2" name="count" type="number" value="<%= p.getCount() %>">
    <input class="form-control mb-2" name="cost" type="number" value="<%= p.getCost() %>">

    <button class="btn btn-primary">Сохранить</button>
</form>

<jsp:include page="footer.jsp"/>