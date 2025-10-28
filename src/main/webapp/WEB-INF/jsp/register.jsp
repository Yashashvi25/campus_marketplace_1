<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>Register</title>
    <style>
        body{font-family:Arial;background:#eef2f3}
        .card{width:420px;margin:60px auto;padding:28px;background:#fff;border-radius:8px;box-shadow:0 6px 18px rgba(0,0,0,0.08)}
        input{width:100%;padding:10px;margin:8px 0;border:1px solid #ddd;border-radius:6px}
        .btn{width:100%;padding:10px;background:#28a745;color:#fff;border:none;border-radius:6px;cursor:pointer}
        .toggle{cursor:pointer;color:#007bff;font-size:13px}
        .error{color:#c0392b;text-align:center;margin-top:8px}
        .success{color:#2ecc71;text-align:center;margin-top:8px}
        .strength{font-size:13px;color:#333}
    </style>
    <script>
        function togglePassword(){
            var p=document.getElementById('password');
            var t=document.getElementById('toggleText');
            if(p.type==='password'){ p.type='text'; t.innerText='Hide'; } else { p.type='password'; t.innerText='Show'; }
        }
        function checkStrength(){
            var p=document.getElementById('password').value;
            var msg=document.getElementById('strength');
            if(p.length<8) msg.innerText='Weak (min 8 chars)';
            else if(/[A-Z]/.test(p) && /[a-z]/.test(p) && /\d/.test(p) && /[@$!%*?&#]/.test(p)) msg.innerText='Strong';
            else msg.innerText='Moderate (add uppercase, digit, special char)';
        }
    </script>
</head>
<body>
<div class="card">
    <h2 style="text-align:center;margin-top:0">Register</h2>

    <form action="/register" method="post">
        <input type="text" name="firstname" placeholder="First name" required/>
        <input type="text" name="lastname" placeholder="Last name" required/>
        <input type="text" name="username" placeholder="Username" required/>
        <div style="display:flex;align-items:center;gap:8px">
            <input id="password" type="password" name="password" placeholder="Password" onkeyup="checkStrength()" required style="flex:1"/>
            <span class="toggle" id="toggleText" onclick="togglePassword()">Show</span>
        </div>
        <div id="strength" class="strength"></div>
        <input type="password" name="confirmPassword" placeholder="Confirm password" required/>
        <button class="btn" type="submit">Register</button>
    </form>

    <p style="text-align:center;margin:12px 0">Already have an account? <a href="/login">Login</a></p>

    <c:if test="${not empty error}"><div class="error">${error}</div></c:if>
    <c:if test="${not empty success}"><div class="success">${success}</div></c:if>
</div>
</body>
</html>
