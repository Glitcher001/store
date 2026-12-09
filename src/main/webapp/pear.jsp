<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Gruszki</title>
</head>
<body>

<h1>Oto dział z gruszkami:</h1>

<form action="${pageContext.request.contextPath}/add-to-basket" method="post">
    <input type="hidden" name="item" value="gruszka">
    <label for="quantity">Ilość</label>
    <input type="number" id="quantity" name="quantity" value="1" min="1" required>
    <input type="submit" value="Kup gruszkę">
</form>

<form action="${pageContext.request.contextPath}/sell-from-basket" method="post">
    <input type="hidden" name="item" value="gruszka">
    <label for="sell-quantity">Ilość</label>
    <input type="number" id="sell-quantity" name="quantity" value="1" min="1" max="2147483647" required>
    <input type="submit" value="Sprzedaj gruszkę">
</form>

<form action="${pageContext.request.contextPath}/index.jsp" method="get">
    <input type="submit" value="Rozmyśliłem się">
</form>

</body>
</html>
