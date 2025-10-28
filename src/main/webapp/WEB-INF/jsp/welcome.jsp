<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>Welcome</title>
    <style>
        body{font-family:Arial;background:#eef2f3}
        .box{width:520px;margin:120px auto;padding:30px;background:#fff;border-radius:8px;box-shadow:0 6px 18px rgba(0,0,0,0.08);text-align:center}
        .btn{display:inline-block;margin-top:14px;padding:10px 16px;background:#dc3545;color:#fff;border-radius:6px;text-decoration:none}
        .msg{color:#2ecc71}
    </style>
</head>
<body>
<div class="box">
    <h1>Welcome, ${name} 🎉</h1>
    <p class="msg">${success}</p>
    <p><a class="btn" href="/logout">Logout</a></p>
</div>
</body>
</html>
