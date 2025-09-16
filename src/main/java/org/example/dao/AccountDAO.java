package org.example.dao;

import org.example.domain.accounts.Account;
import org.example.util.DBConnectionUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDAO {

    public void saveAccount(Account account, String accountType) throws SQLException {
        String sql = "INSERT INTO ACCOUNT (account_no, customer_id, account_type, balance) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, account.getAccountNo());
            ps.setString(2, account.getCustomerId());
            ps.setString(3, accountType);
            ps.setBigDecimal(4, account.getBalance());
            ps.executeUpdate();
        }
    }

    public void updateBalance(String accountNo, BigDecimal newBalance) throws SQLException {
        String sql = "UPDATE ACCOUNT SET balance = ? WHERE account_no = ?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, newBalance);
            ps.setString(2, accountNo);
            ps.executeUpdate();
        }
    }

    public BigDecimal getBalance(String accountNo) throws SQLException {
        String sql = "SELECT balance FROM ACCOUNT WHERE account_no = ?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, accountNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getBigDecimal("balance");
            }
        }
        return BigDecimal.ZERO;
    }
}
