<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="domain.DiscountType"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Редактировать тип скидки"/>
</jsp:include>

<%
DiscountType d = (DiscountType) request.getAttribute("discountType");
%>

<h3>Редактировать тип скидки</h3>

<form method="POST" action="editdiscounttype">

    <input type="hidden" name="id" value="<%= d.getDiscountTypeId() %>">

    <input class="form-control mb-2" name="name" value="<%= d.getDiscountTypeName() %>" placeholder="Название">

    <input class="form-control mb-2" name="percent" type="number"
           value="<%= d.getDiscountPercent() %>" placeholder="Процент">

    <input class="form-control mb-2" name="description"
           value="<%= d.getDescription() %>" placeholder="Описание">

    <button class="btn btn-primary">Сохранить</button>
</form>

<jsp:include page="footer.jsp"/>