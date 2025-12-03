<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registration Successful</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f7f8;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .modal {
            background-color: #fff;
            border-radius: 10px;
            padding: 40px 50px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.3);
            text-align: center;
            max-width: 400px;
        }

        .tick {
            font-size: 60px;
            color: green;
        }

        h1 {
            color: #333;
            margin: 20px 0 10px 0;
        }

        p {
            color: #555;
            margin-bottom: 30px;
        }

        a {
            display: inline-block;
            padding: 10px 25px;
            background-color: #4CAF50;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            font-weight: bold;
        }

        a:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>

    <div class="modal">
        <div class="tick">&#10004;</div> <!-- Tick mark -->
        <h1>Registration Successful!</h1>
        <p>Thank you for registering your details.</p>
        <a href="Register.html">Register Another Student</a>
    </div>

</body>
</html>
