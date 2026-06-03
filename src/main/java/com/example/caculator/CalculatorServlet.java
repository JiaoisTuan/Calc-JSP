package com.example.caculator;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// 1. Khai báo địa chỉ định tuyến
@WebServlet(name = "CalculatorServlet", urlPatterns = {"/calculate"})
public class CalculatorServlet extends HttpServlet {

    // 2. Tiếp nhận gói tin POST từ form
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 3. Rút trích và ép kiểu dữ liệu từ HTTP Request
            String firstStr = request.getParameter("firstOperand");
            String secondStr = request.getParameter("secondOperand");
            String operator = request.getParameter("operator");

            double firstOperand = Double.parseDouble(firstStr);
            double secondOperand = Double.parseDouble(secondStr);

            // 4. Gọi Model thực hiện nghiệp vụ
            double result = Calculator.calculate(firstOperand, secondOperand, operator);

            // 5. Gói kết quả thành công vào Request để gửi đi
            request.setAttribute("result", result);
            request.setAttribute("firstOp", firstOperand);
            request.setAttribute("secondOp", secondOperand);
            request.setAttribute("op", operator);

        } catch (NumberFormatException e) {
            // Xử lý khi người dùng nhập chữ cái thay vì số
            request.setAttribute("error", "Lỗi: Dữ liệu nhập vào phải là các con số hợp lệ.");
        } catch (ArithmeticException e) {
            // Xử lý khi chia cho 0 (Model ném ra)
            request.setAttribute("error", e.getMessage());
        } catch (Exception e) {
            // Lưới an toàn cuối cùng cho các lỗi không lường trước
            request.setAttribute("error", "Lỗi hệ thống: " + e.getMessage());
        }

        // 6. Điều hướng nội bộ (Forward) sang trang kết quả
        request.getRequestDispatcher("result.jsp").forward(request, response);
    }
}