package org.example.dao;

import org.example.domain.Customer;
import org.example.util.DBConnectionUtil;

import java.sql.*;

public class CustomerDAO {

    public void saveCustomer(Customer customer) throws SQLException {
        String sql = "INSERT INTO CUSTOMER (customer_id, name, email, phone, dob) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, customer.getCustomerId());
            ps.setString(2, customer.getName());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getPhone());
            ps.setDate(5, Date.valueOf(customer.getDob()));
            ps.executeUpdate();
        }
    }

    public Customer getCustomerById(String customerId) throws SQLException {
        String sql = "SELECT * FROM CUSTOMER WHERE customer_id = ?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, customerId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Customer c = new Customer();
                c.setCustomerId(rs.getString("customer_id"));
                c.setName(rs.getString("name"));
                c.setEmail(rs.getString("email"));
                c.setPhone(rs.getString("phone"));
                c.setDob(rs.getDate("dob").toLocalDate());
                return c;
            }
        }
        return null;
    }
}
