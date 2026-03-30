<%@ page contentType="text/html; charset=UTF-8"%>

<jsp:include page="views/header.jsp">
    <jsp:param name="title" value="Главная"/>
</jsp:include>

<div class="d-flex flex-column justify-content-center align-items-center" style="height:70vh;">

    <h1 class="mb-4">Система магазина</h1>

    <div class="d-grid gap-3" style="width:300px;">

        <a href="<%= request.getContextPath() %>/product" class="btn btn-dark btn-lg">
            Товары
        </a>

        <a href="<%= request.getContextPath() %>/discounttype" class="btn btn-primary btn-lg">
            Типы скидок
        </a>

        <a href="<%= request.getContextPath() %>/discountstatus" class="btn btn-secondary btn-lg">
            Статусы
        </a>

        <a href="<%= request.getContextPath() %>/discountproduct" class="btn btn-success btn-lg">
            Скидки
        </a>

    </div>

</div>

<jsp:include page="views/footer.jsp"/>