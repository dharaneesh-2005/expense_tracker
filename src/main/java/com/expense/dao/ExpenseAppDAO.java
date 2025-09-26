package com.expense.dao;
 
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.expense.model.Expense;
import com.expense.model.Category;
import com.expense.util.DatabaseConnection;

public class ExpenseAppDAO {
    private static final String ADD_CATEGORY = "INSERT INTO categories(name) VALUES (?)";
    
    public int addCategory(Category category) throws SQLException {
        try (
            Connection conn = DatabaseConnection.getDBConnection();
            PreparedStatement stmt = conn.prepareStatement(ADD_CATEGORY, Statement.RETURN_GENERATED_KEYS);
        ) {
            stmt.setString(1, category.getName());
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
            return -1;
        }
    }
}
