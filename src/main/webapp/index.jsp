<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
    <link rel="stylesheet" type="text/css" href="style/style.css">
</head>
<body class="container">
<h2>calculer votre imc</h2>
<form action="hello.do" method="get">
    <div class="container">
    <label for="poid">saisir votre poid </label>
    <input type="text" name="poid" id="poid">
    <label for="taille">saisir votre taille </label>
    <input type="text" name="taille" id="taille">
    <label for="email">saisir votre email </label>
    <input type="text" name="email" id="email">
    </div>
    <button>submit</button>



</form>

</body>
</html>