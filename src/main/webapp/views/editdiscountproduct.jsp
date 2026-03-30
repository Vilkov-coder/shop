<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*, domain.*"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Редактировать скидку"/>
</jsp:include>

<%
DiscountProduct d = (DiscountProduct) request.getAttribute("discountProduct");
List<Product> products = (List<Product>) request.getAttribute("products");
List<DiscountType> types = (List<DiscountType>) request.getAttribute("types");
List<DiscountStatus> statuses = (List<DiscountStatus>) request.getAttribute("statuses");
%>

<h3>Редактировать скидку</h3>

<form method="POST" action="editdiscountproduct">

<input type="hidden" name="id" value="<%= d.getDiscountProductId() %>">

<p>Товар:</p>
<select class="form-select mb-2" name="productId">
<%
for (Product p : products) {
%>
<option value="<%= p.getProductId() %>"
    <%= p.getProductId()==d.getProductId()?"selected":"" %>>
    <%= p.getNameProduct() %>
</option>
<%
}
%>
</select>

<p>Тип скидки:</p>
<select class="form-select mb-2" name="typeId">
<%
for (DiscountType t : types) {
%>
<option value="<%= t.getDiscountTypeId() %>"
    <%= t.getDiscountTypeId()==d.getDiscountTypeId()?"selected":"" %>>
    <%= t.getDiscountTypeName() %>
</option>
<%
}
%>
</select>

<p>Статус:</p>
<select class="form-select mb-2" name="statusId">
<%
for (DiscountStatus s : statuses) {
%>
<option value="<%= s.getDiscountStatusId() %>"
    <%= s.getDiscountStatusId()==d.getDiscountStatusId()?"selected":"" %>>
    <%= s.getDiscountStatusName() %>
</option>
<%
}
%>
</select>

<input class="form-control mb-2" type="date" name="startDate"
       value="<%= d.getStartDate() %>">

<input class="form-control mb-2" type="date" name="finishDate"
       value="<%= d.getFinishDate() %>">

<button class="btn btn-primary">Сохранить</button>
</form>

<jsp:include page="footer.jsp"/>