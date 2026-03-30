<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="domain.DiscountStatus"%>

<jsp:include page="header.jsp">
    <jsp:param name="title" value="Редактировать статус"/>
</jsp:include>

<%
DiscountStatus d = (DiscountStatus) request.getAttribute("discountStatus");
%>

<h3>Редактировать статус</h3>

<form method="POST" action="editdiscountstatus">

    <input type="hidden" name="id" value="<%= d.getDiscountStatusId() %>">

    <div class="mb-3">
        <label class="form-label">Название статуса</label>
        <input class="form-control" name="name"
               value="<%= d.getDiscountStatusName() %>" required>
    </div>

    <button class="btn btn-primary">Сохранить</button>
    <a href="discountstatus" class="btn btn-secondary">Назад</a>

</form>

<jsp:include page="footer.jsp"/>