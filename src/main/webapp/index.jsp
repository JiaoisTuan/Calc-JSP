<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Máy Tính Cơ Bản</title>
</head>
<body>
<h2>Ứng dụng Calculator</h2>
<!-- Dòng quan trọng nhất của Form -->
<form action="calculate" method="POST">
    <input type="text" name="firstOperand" placeholder="Toán hạng 1" required />

    <select name="operator">
        <option value="+">Cộng (+)</option>
        <option value="-">Trừ (-)</option>
        <option value="*">Nhân (*)</option>
        <option value="/">Chia (/)</option>
    </select>

    <input type="text" name="secondOperand" placeholder="Toán hạng 2" required />

    <button type="submit">Tính toán</button>
</form>
</body>
</html>