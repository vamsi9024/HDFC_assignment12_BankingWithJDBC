package org.example.dao;

import org.example.domain.Transcation;
import org.example.util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    public void saveTransaction(Transcation txn) throws SQLException {
        String sql = "INSERT INTO TRANSACTION (txn_id, account_no, txn_type, amount, timestamp) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, txn.getTxnId());
            ps.setString(2, txn.getAccountNo());
            ps.setString(3, txn.getTxnType());
            ps.setBigDecimal(4, txn.getAmount());
            ps.setTimestamp(5, Timestamp.valueOf(txn.getTimestamp()));
            ps.executeUpdate();
        }
    }

    public List<Transcation> getTransactionsByAccount(String accountNo) throws SQLException {
        List<Transcation> list = new ArrayList<>();
        String sql = "SELECT * FROM TRANSACTION WHERE account_no = ? ORDER BY timestamp DESC";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, accountNo);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Transcation txn = new Transcation(
                        rs.getString("txn_id"),
                        rs.getString("account_no"),
                        rs.getString("txn_type"),
                        rs.getBigDecimal("amount"),
                        rs.getTimestamp("timestamp").toLocalDateTime()
                );
                list.add(txn);
            }
        }
        return list;
    }
}
