package controller;
//
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.*;

@WebServlet("/ProductController")
public class ProductController extends HttpServlet {
    private ProductDAO dao;
    private static final long serialVersionUID = 1L;
    public void init() {
        try {
            dao = new ProductDAO();
            System.out.println("DAO khởi tạo thành công");
        } catch (Exception e) {
            System.out.println("Lỗi khởi tạo DAO: " + e.getMessage());
            e.printStackTrace();
        }
    }

 
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws javax.servlet.ServletException, IOException {
    	response.setContentType("text/html;charset=UTF-8");
    	request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        System.out.println("Servlet đã chạy, action=" + action);
        response.getWriter().println("<p>Servlet đã chạy, action=" + action + "</p>");
        try {
            if (action == null) action = "list";
            switch (action) {
                case "new": request.getRequestDispatcher("addProduct.jsp").forward(request, response); break;
                case "insert": insertProduct(request, response); break;
                case "delete": deleteProduct(request, response); break;
                case "edit": showEditForm(request, response); break;
                case "update": updateProduct(request, response); break;
                default: listProducts(request, response); break;
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    private void listProducts(HttpServletRequest request, HttpServletResponse response) throws Exception {
        List<ProductClass> list = dao.getAll();
        System.out.println("Số sản phẩm lấy được: " + (list != null ? list.size() : 0));
        request.setAttribute("products", list);
        request.getRequestDispatcher("/listProducts.jsp").forward(request, response);
    }

    private void insertProduct(HttpServletRequest request, HttpServletResponse response) throws Exception {
    	if(Integer.parseInt(request.getParameter("oder"))<0)
    	{ System.out.println("Order phải lớn hơn hoặc bằng 0");}
    	else {
    	ProductClass p = new ProductClass();
        p.setProName(request.getParameter("proName"));
        p.setOder(Integer.parseInt(request.getParameter("oder")));
        p.setActive(request.getParameter("isActive") != null);
        dao.insert(p);
    	}
        response.sendRedirect("ProductController");

    }

    private void deleteProduct(HttpServletRequest request, HttpServletResponse response) throws Exception {
        dao.delete(Integer.parseInt(request.getParameter("id")));
        response.sendRedirect("ProductController");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws Exception {
    	ProductClass existing = dao.getById(Integer.parseInt(request.getParameter("id")));
        request.setAttribute("product", existing);
        request.getRequestDispatcher("editProduct.jsp").forward(request, response);
    }

    private void updateProduct(HttpServletRequest request, HttpServletResponse response) throws Exception {
    	if(Integer.parseInt(request.getParameter("oder"))<0)
    	{ System.out.println("Order phải lớn hơn hoặc bằng 0");}
    	else {
    	ProductClass p = new ProductClass();
        p.setProductID(Integer.parseInt(request.getParameter("productID")));
        p.setProName(request.getParameter("proName"));
        p.setOder(Integer.parseInt(request.getParameter("oder")));
        p.setActive(request.getParameter("isActive") != null);
        dao.update(p);
    	}
        response.sendRedirect("ProductController");
    }
}
