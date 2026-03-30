<%@ page contentType="text/html; charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title><%= request.getParameter("title") != null ? request.getParameter("title") : "Shop" %></title>

<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="<%= request.getContextPath() %>/">Главная</a>

        <div>
            <a class="btn btn-outline-light me-2" href="<%= request.getContextPath() %>/product">Товары</a>
            <a class="btn btn-outline-light me-2" href="<%= request.getContextPath() %>/discounttype">Типы скидок</a>
            <a class="btn btn-outline-light me-2" href="<%= request.getContextPath() %>/discountstatus">Статусы</a>
            <a class="btn btn-outline-light me-2" href="<%= request.getContextPath() %>/discountproduct">Скидки</a>

            <a class="btn btn-danger" href="<%= request.getContextPath() %>/logout">Выход</a>
        </div>
    </div>
</nav>

<div class="container mt-4">