<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>
    <h2>Login</h2>

    <c:if test="${not empty error}">
        <div style="color:red">${error}</div>
    </c:if>

    <form action="/dologin" method="post">
        <label for="username">Username:</label>
        <input type="text" id="username" name="username"/>

        <label for="password">Password:</label>
        <input type="password" id="password" name="password"/><br/>

        <button type="submit">Login</button>
    </form>
</body>
</html>