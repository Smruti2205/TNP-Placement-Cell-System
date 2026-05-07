package gui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import db.db;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.*;


public class CollegePanel extends JFrame {
    private Connection connection; // Assume db.getConnection() provides this connection

    public CollegePanel() {
    	connection = db.getConnection();
        setTitle("College Panel - Placement Information");
        setSize(400, 300);
        setLayout(new FlowLayout());

        JButton seePlacementButton = new JButton("See Placement");
        JButton averagePackageButton = new JButton("View Average Package");
        seePlacementButton.addActionListener(e -> seePlacement());
        averagePackageButton.addActionListener(e -> viewAveragePackage());

        add(seePlacementButton);
        add(averagePackageButton);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only this panel
        setVisible(true);
    }

    private void viewAveragePackage() {
        String sql = "SELECT Average_Package FROM Average_Package_View";
        
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            
            if (resultSet.next()) {
                double averagePackage = resultSet.getDouble("Average_Package");
                JOptionPane.showMessageDialog(this, "The average package is: " + averagePackage);
            } else {
                JOptionPane.showMessageDialog(this, "Error: Could not fetch average package.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error fetching average package: " + e.getMessage());
        }
    }

    private void seePlacement() {
        JFrame frame = new JFrame("Placement Details");
        frame.setSize(600, 400);
        
        // Define column names for the JTable
        String[] columnNames = {"RowIndex", "Company Name", "Package"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);

        // SQL query to fetch data from the 'Placement_View'
        String sql = "SELECT ROW_NUMBER() OVER (ORDER BY Package DESC) AS RowIndex, " +
                     "Company_Name, Package FROM Placement_View ORDER BY Package DESC";
        
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            // Populate the table model with data
            while (resultSet.next()) {
                int index = resultSet.getInt("RowIndex");
                String companyName = resultSet.getString("Company_Name");
                double packageAmount = resultSet.getDouble("Package");

                model.addRow(new Object[]{index, companyName, packageAmount});
            }

        } catch (SQLException e) {
            e.printStackTrace();  // Print the stack trace to debug the error
            JOptionPane.showMessageDialog(this, "Error fetching placement data: " + e.getMessage());
        }

        frame.add(new JScrollPane(table), BorderLayout.CENTER);
        frame.setVisible(true);
    }

}
