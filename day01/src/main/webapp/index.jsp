<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>MyBatis Demo</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 800px;
            margin: 50px auto;
            padding: 20px;
        }

        h1 {
            color: #333;
        }

        .info {
            background-color: #f5f5f5;
            padding: 15px;
            border-radius: 5px;
            margin-top: 20px;
        }
    </style>
</head>
<body>
<h1>MyBatis Demo 项目</h1>
<div class="info">
    <p><strong>项目状态：</strong>运行中</p>
    <p><strong>当前时间：</strong><%= new java.util.Date() %>
    </p>
    <p><strong>服务器端口：</strong>8080</p>
</div>
<p>这是您的第一个 JSP 页面，说明 Web 项目配置成功！</p>
</body>
</html>
