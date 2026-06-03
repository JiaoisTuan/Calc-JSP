<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Kết quả tính toán</title>
</head>
<body>
<h2>Kết quả:</h2>

<!-- Sử dụng Expression Language (EL) để đọc dữ liệu -->
<%-- Nếu có thuộc tính 'error' tồn tại, hiển thị màu đỏ --%>
<% if (request.getAttribute("error") != null) { %>
<h3 style="color: red;">
    ${error}
</h3>
<% } else { %>
<%-- Nếu không có lỗi, hiển thị phép tính --%>
<h3>
    ${firstOp} ${op} ${secondOp} = <strong>${result}</strong>
</h3>
<% } %>

<br>
<a href="index.jsp">Quay lại tính tiếp</a>
</body>
</html>