package com.expense.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import com.expense.dao.ExpenseAppDAO;
import com.expense.model.Category;

public class ExpenseAppGui extends JFrame {
    private ExpenseAppDAO expenseAppDAO;
    private JTable expenseTable;
    private DefaultTableModel tableModel;
    private JButton categoryButton, expenseButton;
    private JTextField nameField; 

    public ExpenseAppGui() {
        expenseAppDAO = new ExpenseAppDAO();
        expenseTable = new JTable();
        tableModel = new DefaultTableModel();
        nameField = new JTextField();
        initializeComponents();
        setupComponents();
        setupEventListeners();
    }

    private void initializeComponents() {
        setTitle("Expense APP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1080, 720);
        categoryButton = new JButton("Category");
        categoryButton.setPreferredSize(new Dimension(120, 50));
        expenseButton = new JButton("Expense");
        expenseButton.setPreferredSize(new Dimension(120, 50));
    }

    private void setupComponents() {
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 10, 0, 10);
        buttonPanel.add(categoryButton, gbc);
        gbc.gridx = 1;
        buttonPanel.add(expenseButton, gbc);
        add(buttonPanel, BorderLayout.CENTER);
    }

    private void setupEventListeners() {
        categoryButton.addActionListener(e -> onCategoryButton());
        expenseButton.addActionListener(e -> onExpenseButton());
    }

    private void onCategoryButton() {
    JFrame categoryFrame = new JFrame("Category Window");
    categoryFrame.setSize(400, 300);
    categoryFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    categoryFrame.setLocationRelativeTo(this);

    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JLabel nameLabel = new JLabel("Category Name:");
    nameField.setPreferredSize(new Dimension(200, 30));
    inputPanel.add(nameLabel);
    inputPanel.add(nameField);
    panel.add(inputPanel);

    panel.add(Box.createVerticalStrut(20));

    JButton addButton = new JButton("Add Category");
    addButton.setAlignmentX(Component.CENTER_ALIGNMENT);
    panel.add(addButton);
    addButton.addActionListener(e -> addCategory());

    categoryFrame.add(panel);
    categoryFrame.setVisible(true);
    }
    private void onExpenseButton() {
        JFrame expenseFrame = new JFrame("Expense Window");
        expenseFrame.setSize(400, 300);
        expenseFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        expenseFrame.setLocationRelativeTo(this);
        expenseFrame.setVisible(true);
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel nameLabel = new JLabel("Expense Name:");
        JLabel description = new JLabel("Expense Description");
        nameField.setPreferredSize(new Dimension(200,30));
        
        inputPanel.add(nameLabel);

    }
    private void addCategory() {
        String name = nameField.getText().trim();
        if(name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Category name is required");
            return;
        }
        try {
            Category category = new Category(name);
            int categoryId = expenseAppDAO.addCategory(category);
            if(categoryId != -1) {
                JOptionPane.showMessageDialog(this, "Category added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                nameField.setText("");
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this, "Error Adding Category: " + e.getMessage(), "Failure", JOptionPane.ERROR_MESSAGE);
        }
    }
}
