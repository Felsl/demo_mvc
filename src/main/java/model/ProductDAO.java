package model;
import java.sql.*;
import java.util.*;

public class ProductDAO {
    private Connection conn;

    public ProductDAO() throws Exception {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mvc_demo?useSSL=false&serverTimezone=UTC",
                "root",
                ""
            );
            System.out.println("DAO: Kết nối DB thành công");
        } catch (Exception e) {
            System.out.println("DAO: Lỗi kết nối DB - " + e.getMessage());
            throw e;
        }
    }


    public void insert(ProductClass p) throws SQLException {
        String sql = "INSERT INTO Product(proName, oder, isActive) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, p.getProName());
        ps.setInt(2, p.getOder());
        ps.setBoolean(3, p.isActive());
        ps.executeUpdate();
    }

    public List<ProductClass> getAll() throws SQLException {
        List<ProductClass> list = new ArrayList<>();
        String sql = "SELECT * FROM Product";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
        	ProductClass p = new ProductClass();
            p.setProductID(rs.getInt("productID"));
            p.setProName(rs.getString("proName"));
            p.setOder(rs.getInt("oder"));
            p.setActive(rs.getBoolean("isActive"));
            list.add(p);
        }
        return list;
    }

    public ProductClass getById(int id) throws SQLException {
        String sql = "SELECT * FROM Product WHERE productID=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
        	ProductClass p = new ProductClass();
            p.setProductID(rs.getInt("productID"));
            p.setProName(rs.getString("proName"));
            p.setOder(rs.getInt("oder"));
            p.setActive(rs.getBoolean("isActive"));
            return p;
        }
        return null;
    }

    public void update(ProductClass p) throws SQLException {
        String sql = "UPDATE Product SET proName=?, oder=?, isActive=? WHERE productID=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, p.getProName());
        ps.setInt(2, p.getOder());
        ps.setBoolean(3, p.isActive());
        ps.setInt(4, p.getProductID());
        ps.executeUpdate();
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM Product WHERE productID=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
