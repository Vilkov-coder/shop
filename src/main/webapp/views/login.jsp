<%@ page contentType="text/html; charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Вход</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body {
        background: #f5f5f5;
    }
    .login-box {
        max-width: 400px;
        margin: 100px auto;
        padding: 30px;
        background: white;
        border-radius: 10px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }
</style>

</head>
<body>

<div class="login-box">

    <h3 class="text-center mb-4">Вход в систему</h3>

    <form method="POST" action="login">

        <div class="mb-3">
            <label class="form-label">Логин</label>
            <input type="text" name="login" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Пароль</label>
            <input type="password" name="password" class="form-control" required>
        </div>

        <button class="btn btn-primary w-100">Войти</button>
    </form>

    <%
    String error = (String) request.getAttribute("error");
    if (error != null) {
    %>
        <div class="alert alert-danger mt-3">
            <%= error %>
        </div>
    <%
    }
    %>

</div>

</body>
</html>