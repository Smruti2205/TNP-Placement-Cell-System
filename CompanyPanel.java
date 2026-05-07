//shreya recent
package gui;

import db.db;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class CompanyPanel extends JFrame {

    private Connection connection;
    private JTextField companyIdField;
    private JPasswordField passwordField;
    private String companyId; // Company ID for logged-in company

    // Constructor to set up the Company Panel layout
    public CompanyPanel() {
        // Set up the panel layout
        setTitle("Company Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initialize database connection
        connection = db.getConnection(); // Ensure your DB connection is set up properly.

        // Create UI components
        JPanel loginPanel = new JPanel(new GridLayout(3, 2));
        JLabel companyIdLabel = new JLabel("Company ID:");
        companyIdField = new JTextField(20);

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField(20);

        JButton loginButton = new JButton("Login");
        JButton cancelButton = new JButton("Cancel");

        // Add action listeners to buttons
        loginButton.addActionListener(e -> login());
        cancelButton.addActionListener(e -> clearFields());

        // Add components to login panel
        loginPanel.add(companyIdLabel);
        loginPanel.add(companyIdField);
        loginPanel.add(passwordLabel);
        loginPanel.add(passwordField);
        loginPanel.add(loginButton);
        loginPanel.add(cancelButton);

        // Add the login panel to the main panel
        add(loginPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Company login functionality
    private void login() {
        companyId = companyIdField.getText();
        String password = new String(passwordField.getPassword());

        if (companyId.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Company ID and Password.");
            return;
        }

        // Check credentials in the database
        try {
            String sql = "SELECT * FROM Company WHERE Company_ID = ? AND Company_Password = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, companyId);
            statement.setString(2, password);

            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                // Company login successful
                JOptionPane.showMessageDialog(this, "Login successful!");
                dispose();  // Close the login frame
                showCompanyDashboard(); // Proceed to company dashboard
            } else {
                // Incorrect credentials
                JOptionPane.showMessageDialog(this, "Invalid Company ID or Password.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error while verifying credentials.");
            e.printStackTrace();
        }
    }

    // Clear the input fields
    private void clearFields() {
        companyIdField.setText("");
        passwordField.setText("");
    }

    // Show company dashboard after successful login
    private void showCompanyDashboard() {
        // Create and display the Company Dashboard Frame
        JFrame companyDashboard = new JFrame("Company Dashboard");
        companyDashboard.setSize(500, 400);
        companyDashboard.setLayout(new GridLayout(4, 1));

        // Create dashboard options
        JButton viewJobOffersButton = new JButton("View Job Offers with Deadline");
        JButton viewStudentsAppliedButton = new JButton("View Students Applied for Jobs");
        JButton logoutButton = new JButton("Logout");

        // Add action listeners to buttons
        viewJobOffersButton.addActionListener(e -> viewJobOffers());
        viewStudentsAppliedButton.addActionListener(e -> viewStudentsApplied());
        logoutButton.addActionListener(e -> logout(companyDashboard));

        // Add buttons to dashboard frame
        companyDashboard.add(viewJobOffersButton);
        companyDashboard.add(viewStudentsAppliedButton);
        companyDashboard.add(logoutButton);

        companyDashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        companyDashboard.setVisible(true);
    }

    // Log out the company and go back to the main menu
    private void logout(JFrame companyDashboard) {
        companyDashboard.dispose(); // Close the Company Dashboard
        new MainFrame(); // Return to the main menu
    }

    // View job offers with deadlines
    private void viewJobOffers() {
        try {
            String sql = "SELECT j.Job_ID, j.Position, j.Eligible_Branch, n.Application_Date, n.Deadline_Date "
                       + "FROM Jobs j "
                       + "JOIN Notice n ON j.Job_ID = n.Job_ID "
                       + "WHERE j.Company_ID = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, companyId);
            ResultSet resultSet = statement.executeQuery();

            StringBuilder jobOffers = new StringBuilder("Job Offers with Deadlines:\n");
            while (resultSet.next()) {
                jobOffers.append("Job ID: ").append(resultSet.getInt("Job_ID"))
                        .append("\nPosition: ").append(resultSet.getString("Position"))
                        .append("\nEligible Branch: ").append(resultSet.getString("Eligible_Branch"))
                        .append("\nApplication Date: ").append(resultSet.getString("Application_Date"))
                        .append("\nDeadline Date: ").append(resultSet.getString("Deadline_Date"))
                        .append("\n\n");
            }

            JTextArea textArea = new JTextArea(jobOffers.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(400, 300));
            JOptionPane.showMessageDialog(this, scrollPane, "Job Offers", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error retrieving job offers.");
            e.printStackTrace();
        }
    }
    
    private void viewStudentsApplied() {
        try {
            String sql = "SELECT s.Student_ID, s.First_Name, s.Last_Name, j.Position, a.Application_Status "
                       + "FROM Statistics a "
                       + "JOIN Student s ON a.Student_ID = s.Student_ID "
                       + "JOIN Jobs j ON a.Job_ID = j.Job_ID "
                       + "WHERE j.Company_ID = ? AND a.Application_Status = 'Applied'";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, companyId);
            ResultSet resultSet = statement.executeQuery();

            StringBuilder studentsApplied = new StringBuilder("Students Who Applied for Jobs:\n");
            while (resultSet.next()) {
                studentsApplied.append("Student ID: ").append(resultSet.getInt("Student_ID"))
                        .append("\nName: ").append(resultSet.getString("First_Name")).append(" ")
                        .append(resultSet.getString("Last_Name"))
                        .append("\nJob Position: ").append(resultSet.getString("Position"))
                        .append("\nApplication Status: ").append(resultSet.getString("Application_Status"))
                        .append("\n\n");
            }

            JTextArea textArea = new JTextArea(studentsApplied.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(400, 300));
            JOptionPane.showMessageDialog(this, scrollPane, "Students Applied", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error retrieving student applications.");
            e.printStackTrace();
        }
    }
}

//package gui;
//
//import db.db;
//
//import javax.swing.*;
//import javax.swing.table.DefaultTableModel;
//
//import java.awt.*;
//import java.sql.*;
//
//public class MentorPanel extends JFrame {
//
//    private Connection connection;
//    private JTextField mentorIdField;
//    private JPasswordField passwordField;
//    private String mentorId; // Mentor ID for logged-in mentor
//
//    // Constructor to set up the Mentor Panel layout
//    public MentorPanel() {
//        // Set up the panel layout
//        setTitle("Mentor Login");
//        setSize(400, 300);
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        // Initialize database connection
//        connection = db.getConnection(); // Ensure your DB connection is set up properly.
//
//        // Create UI components
//        JPanel loginPanel = new JPanel(new GridLayout(3, 2));
//        JLabel mentorIdLabel = new JLabel("Mentor ID:");
//        mentorIdField = new JTextField(20);
//
//        JLabel passwordLabel = new JLabel("Password:");
//        passwordField = new JPasswordField(20);
//
//        JButton loginButton = new JButton("Login");
//        JButton cancelButton = new JButton("Cancel");
//
//        // Add action listeners to buttons
//        loginButton.addActionListener(e -> login());
//        cancelButton.addActionListener(e -> clearFields());
//
//        // Add components to login panel
//        loginPanel.add(mentorIdLabel);
//        loginPanel.add(mentorIdField);
//        loginPanel.add(passwordLabel);
//        loginPanel.add(passwordField);
//        loginPanel.add(loginButton);
//        loginPanel.add(cancelButton);
//
//        // Add the login panel to the main panel
//        add(loginPanel, BorderLayout.CENTER);
//
//        setVisible(true);
//    }
//
//    // Mentor login functionality
//    private void login() {
//        mentorId = mentorIdField.getText();
//        String password = new String(passwordField.getPassword());
//
//        if (mentorId.isEmpty() || password.isEmpty()) {
//            JOptionPane.showMessageDialog(this, "Please enter both Mentor ID and Password.");
//            return;
//        }
//
//        // Check credentials in the database
//        try {
//            String sql = "SELECT * FROM Mentor WHERE Mentor_ID = ? AND Password = ?";
//            PreparedStatement statement = connection.prepareStatement(sql);
//            statement.setString(1, mentorId);
//            statement.setString(2, password);
//
//            ResultSet resultSet = statement.executeQuery();
//            if (resultSet.next()) {
//                // Mentor login successful
//                JOptionPane.showMessageDialog(this, "Login successful!");
//                dispose();  // Close the login frame
//                showMentorDashboard(); // Proceed to mentor's dashboard
//            } else {
//                // Incorrect credentials
//                JOptionPane.showMessageDialog(this, "Invalid Mentor ID or Password.");
//            }
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(this, "Error while verifying credentials.");
//            e.printStackTrace();
//        }
//    }
//
//    // Clear the input fields
//    private void clearFields() {
//        mentorIdField.setText("");
//        passwordField.setText("");
//    }
//
//    // Show mentor dashboard after successful login
//    private void showMentorDashboard() {
//        // Create and display the Mentor Dashboard Frame
//        JFrame mentorDashboard = new JFrame("Mentor Dashboard");
//        mentorDashboard.setSize(500, 400);
//        mentorDashboard.setLayout(new GridLayout(4, 1));
//
//        // Create dashboard options
//        JButton viewApplicationsButton = new JButton("View Job Applications");
//        JButton viewPlacementsButton = new JButton("View Placements");
//        JButton viewStudentsButton = new JButton("View Student Details");
//        JButton logoutButton = new JButton("Logout");
//
//        // Add action listeners to buttons
//        viewApplicationsButton.addActionListener(e -> viewJobApplications());
//        viewPlacementsButton.addActionListener(e -> viewPlacements());
//        viewStudentsButton.addActionListener(e -> viewStudents());
//        logoutButton.addActionListener(e -> logout(mentorDashboard));
//
//        // Add buttons to dashboard frame
//        mentorDashboard.add(viewApplicationsButton);
//        mentorDashboard.add(viewPlacementsButton);
//        mentorDashboard.add(viewStudentsButton);
//        mentorDashboard.add(logoutButton);
//
//        mentorDashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        mentorDashboard.setVisible(true);
//    }
//
//    // Log out the mentor and go back to the main menu
//    private void logout(JFrame mentorDashboard) {
//        mentorDashboard.dispose(); // Close the Mentor Dashboard
//        new MainFrame(); // Return to the main menu (assuming MainFrame is your entry point)
//    }
//
//
//
//    private void viewJobApplications() {
//        try {
//            // Query to retrieve job applications for mentees of the logged-in mentor
//            String sql = "SELECT s.Student_ID, s.First_Name, s.Last_Name, st.Job_ID "
//                       + "FROM Student s "
//                       + "JOIN Statistics st ON s.Student_ID = st.Student_ID "
//                       + "WHERE s.Mentor_ID = ?";
//            
//            PreparedStatement statement = connection.prepareStatement(sql);
//            statement.setString(1, mentorId); // Use the logged-in mentor's ID
//            ResultSet resultSet = statement.executeQuery();
//
//            // Define column names for the table
//            String[] columnNames = {"Student ID", "First Name", "Last Name", "Job ID"};
//            
//            // Count rows for data array initialization
//            resultSet.last();
//            int rowCount = resultSet.getRow();
//            resultSet.beforeFirst();
//
//            // Populate data array
//            Object[][] data = new Object[rowCount][4];
//            int rowIndex = 0;
//            while (resultSet.next()) {
//                data[rowIndex][0] = resultSet.getInt("Student_ID");
//                data[rowIndex][1] = resultSet.getString("First_Name");
//                data[rowIndex][2] = resultSet.getString("Last_Name");
//                data[rowIndex][3] = resultSet.getInt("Job_ID");
//                rowIndex++;
//            }
//
//            // Create a JTable with the data and column names
//            JTable table = new JTable(data, columnNames);
//            JScrollPane scrollPane = new JScrollPane(table); // Add the table to a scroll pane for scrolling
//
//            // Display the table in a dialog
//            JOptionPane.showMessageDialog(this, scrollPane, "Job Applications", JOptionPane.INFORMATION_MESSAGE);
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(this, "Error retrieving job applications.");
//            e.printStackTrace();
//        }
//    }
//
// // View placements for mentees
//    private void viewPlacements() {
//        try {
//            // Query to fetch placement details for mentees of the mentor
//            String sql = "SELECT s.Student_ID, s.First_Name, s.Last_Name, p.Company_ID, p.Placement_Date, p.Bond, p.Package "
//                       + "FROM Placed p "
//                       + "JOIN Student s ON p.Student_ID = s.Student_ID "
//                       + "WHERE s.Mentor_ID = ?";
//            
//            PreparedStatement statement = connection.prepareStatement(sql);
//            statement.setString(1, mentorId); // Assuming mentorId is properly initialized
//            ResultSet resultSet = statement.executeQuery();
//
//            // Build the placements details to display
//            StringBuilder placements = new StringBuilder("Placements for Mentees:\n");
//            while (resultSet.next()) {
//                placements.append("Student ID: ").append(resultSet.getInt("Student_ID"))
//                          .append("\nName: ").append(resultSet.getString("First_Name")).append(" ")
//                          .append(resultSet.getString("Last_Name"))
//                          .append("\nCompany ID: ").append(resultSet.getInt("Company_ID"))
//                          .append("\nPlacement Date: ").append(resultSet.getDate("Placement_Date"))
//                          .append("\nBond: ").append(resultSet.getDouble("Bond"))
//                          .append("\nPackage: ").append(resultSet.getDouble("Package"))
//                          .append("\n\n");
//            }
//
//            // Display the placements in a scrollable text area
//            JTextArea textArea = new JTextArea(placements.toString());
//            textArea.setEditable(false);
//            JScrollPane scrollPane = new JScrollPane(textArea);
//            scrollPane.setPreferredSize(new Dimension(400, 300));
//            JOptionPane.showMessageDialog(this, scrollPane, "Placements", JOptionPane.INFORMATION_MESSAGE);
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(this, "Error retrieving placement details.");
//            e.printStackTrace();
//        }
//    }
//
//    
//    private void viewStudents() {
//        try {
//            String sql = "SELECT Student_ID, First_Name, Last_Name, Email, CGPA, Current_Semester "
//                       + "FROM Student "
//                       + "WHERE Mentor_ID = ?";
//            PreparedStatement statement = connection.prepareStatement(sql);
//            statement.setString(1, mentorId);
//            ResultSet resultSet = statement.executeQuery();
//
//            // Create a DefaultTableModel to hold the data
//            DefaultTableModel tableModel = new DefaultTableModel();
//            tableModel.addColumn("Student ID");
//            tableModel.addColumn("Name");
//            tableModel.addColumn("Email");
//            tableModel.addColumn("CGPA");
//            tableModel.addColumn("Current Semester");
//
//            // Loop through the result set and populate the table model
//            while (resultSet.next()) {
//                Object[] row = new Object[5];
//                row[0] = resultSet.getInt("Student_ID");
//                row[1] = resultSet.getString("First_Name") + " " + resultSet.getString("Last_Name");
//                row[2] = resultSet.getString("Email");
//                row[3] = resultSet.getDouble("CGPA");
//                row[4] = resultSet.getInt("Current_Semester");
//                tableModel.addRow(row);
//            }
//
//            // Create the JTable with the model
//            JTable table = new JTable(tableModel);
//            table.setFillsViewportHeight(true); // Ensures the table takes up the entire height of the viewport
//
//            // Create a JScrollPane to enable scrolling
//            JScrollPane scrollPane = new JScrollPane(table);
//            scrollPane.setPreferredSize(new Dimension(600, 400));
//
//            // Display the JTable in a message dialog
//            JOptionPane.showMessageDialog(this, scrollPane, "Mentee Students Details", JOptionPane.INFORMATION_MESSAGE);
//
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(this, "Error retrieving student details.");
//            e.printStackTrace();
//        }
//    }
//
//}


////package gui;
////
////public class CompanyPanel {
////
////}
//package gui;
//
//import db.db;
//
//import javax.swing.*;
//import java.awt.*;
//import java.sql.*;
//
//public class CompanyPanel extends JFrame {
//
//    private Connection connection;
//    private JTextField companyIdField;
//    private JPasswordField passwordField;
//    private String companyId; // Company ID for logged-in company
//
//    // Constructor to set up the Company Panel layout
//    public CompanyPanel() {
//        // Set up the panel layout
//        setTitle("Company Login");
//        setSize(400, 300);
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setLocationRelativeTo(null);
//
//        // Initialize database connection
//        connection = db.getConnection(); // Ensure your DB connection is set up properly.
//
//        // Create UI components
//        JPanel loginPanel = new JPanel(new GridLayout(3, 2));
//        JLabel companyIdLabel = new JLabel("Company ID:");
//        companyIdField = new JTextField(20);
//
//        JLabel passwordLabel = new JLabel("Password:");
//        passwordField = new JPasswordField(20);
//
//        JButton loginButton = new JButton("Login");
//        JButton cancelButton = new JButton("Cancel");
//
//        // Add action listeners to buttons
//        loginButton.addActionListener(e -> login());
//        cancelButton.addActionListener(e -> clearFields());
//
//        // Add components to login panel
//        loginPanel.add(companyIdLabel);
//        loginPanel.add(companyIdField);
//        loginPanel.add(passwordLabel);
//        loginPanel.add(passwordField);
//        loginPanel.add(loginButton);
//        loginPanel.add(cancelButton);
//
//        // Add the login panel to the main panel
//        add(loginPanel, BorderLayout.CENTER);
//
//        setVisible(true);
//    }
//
//    // Company login functionality
//    private void login() {
//        companyId = companyIdField.getText();
//        String password = new String(passwordField.getPassword());
//
//        if (companyId.isEmpty() || password.isEmpty()) {
//            JOptionPane.showMessageDialog(this, "Please enter both Company ID and Password.");
//            return;
//        }
//
//        // Check credentials in the database
//        try {
//            String sql = "SELECT * FROM Company WHERE Company_ID = ? AND Password = ?";
//            PreparedStatement statement = connection.prepareStatement(sql);
//            statement.setString(1, companyId);
//            statement.setString(2, password);
//
//            ResultSet resultSet = statement.executeQuery();
//            if (resultSet.next()) {
//                // Company login successful
//                JOptionPane.showMessageDialog(this, "Login successful!");
//                dispose();  // Close the login frame
//                showCompanyDashboard(); // Proceed to company dashboard
//            } else {
//                // Incorrect credentials
//                JOptionPane.showMessageDialog(this, "Invalid Company ID or Password.");
//            }
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(this, "Error while verifying credentials.");
//            e.printStackTrace();
//        }
//    }
//
//    // Clear the input fields
//    private void clearFields() {
//        companyIdField.setText("");
//        passwordField.setText("");
//    }
//
//    // Show company dashboard after successful login
//    private void showCompanyDashboard() {
//        // Create and display the Company Dashboard Frame
//        JFrame companyDashboard = new JFrame("Company Dashboard");
//        companyDashboard.setSize(500, 400);
//        companyDashboard.setLayout(new GridLayout(4, 1));
//
//        // Create dashboard options
//        JButton viewJobOffersButton = new JButton("View Job Offers with Deadline");
//        JButton viewStudentsAppliedButton = new JButton("View Students Applied for Jobs");
//        JButton logoutButton = new JButton("Logout");
//
//        // Add action listeners to buttons
//        viewJobOffersButton.addActionListener(e -> viewJobOffers());
//        viewStudentsAppliedButton.addActionListener(e -> viewStudentsApplied());
//        logoutButton.addActionListener(e -> logout(companyDashboard));
//
//        // Add buttons to dashboard frame
//        companyDashboard.add(viewJobOffersButton);
//        companyDashboard.add(viewStudentsAppliedButton);
//        companyDashboard.add(logoutButton);
//
//        companyDashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        companyDashboard.setVisible(true);
//    }
//
//    // Log out the company and go back to the main menu
//    private void logout(JFrame companyDashboard) {
//        companyDashboard.dispose(); // Close the Company Dashboard
//        new MainFrame(); // Return to the main menu
//    }
//
//    // View job offers with deadlines
//    private void viewJobOffers() {
//        try {
//            String sql = "SELECT j.Job_ID, j.Position, j.Eligible_Branch, n.Application_Date, n.Deadline_Date "
//                       + "FROM Jobs j "
//                       + "JOIN Notice n ON j.Job_ID = n.Job_ID "
//                       + "WHERE j.Company_ID = ?";
//            PreparedStatement statement = connection.prepareStatement(sql);
//            statement.setString(1, companyId);
//            ResultSet resultSet = statement.executeQuery();
//
//            StringBuilder jobOffers = new StringBuilder("Job Offers with Deadlines:\n");
//            while (resultSet.next()) {
//                jobOffers.append("Job ID: ").append(resultSet.getInt("Job_ID"))
//                        .append("\nPosition: ").append(resultSet.getString("Position"))
//                        .append("\nEligible Branch: ").append(resultSet.getString("Eligible_Branch"))
//                        .append("\nApplication Date: ").append(resultSet.getString("Application_Date"))
//                        .append("\nDeadline Date: ").append(resultSet.getString("Deadline_Date"))
//                        .append("\n\n");
//            }
//
//            JTextArea textArea = new JTextArea(jobOffers.toString());
//            textArea.setEditable(false);
//            JScrollPane scrollPane = new JScrollPane(textArea);
//            scrollPane.setPreferredSize(new Dimension(400, 300));
//            JOptionPane.showMessageDialog(this, scrollPane, "Job Offers", JOptionPane.INFORMATION_MESSAGE);
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(this, "Error retrieving job offers.");
//            e.printStackTrace();
//        }
//    }
//
//    // View students who applied for jobs posted by the company
//    private void viewStudentsApplied() {
//        try {
//            String sql = "SELECT s.Student_ID, s.First_Name, s.Last_Name, j.Position, a.Application_Status "
//                       + "FROM Statistics a "
//                       + "JOIN Student s ON a.Student_ID = s.Student_ID "
//                       + "JOIN Jobs j ON a.Job_ID = j.Job_ID "
//                       + "WHERE j.Company_ID = ? AND a.Application_Status = 'Applied'";
//            PreparedStatement statement = connection.prepareStatement(sql);
//            statement.setString(1, companyId);
//            ResultSet resultSet = statement.executeQuery();
//
//            StringBuilder studentsApplied = new StringBuilder("Students Who Applied for Jobs:\n");
//            while (resultSet.next()) {
//                studentsApplied.append("Student ID: ").append(resultSet.getInt("Student_ID"))
//                        .append("\nName: ").append(resultSet.getString("First_Name")).append(" ")
//                        .append(resultSet.getString("Last_Name"))
//                        .append("\nJob Position: ").append(resultSet.getString("Position"))
//                        .append("\nApplication Status: ").append(resultSet.getString("Application_Status"))
//                        .append("\n\n");
//            }
//
//            JTextArea textArea = new JTextArea(studentsApplied.toString());
//            textArea.setEditable(false);
//            JScrollPane scrollPane = new JScrollPane(textArea);
//            scrollPane.setPreferredSize(new Dimension(400, 300));
//            JOptionPane.showMessageDialog(this, scrollPane, "Students Applied", JOptionPane.INFORMATION_MESSAGE);
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(this, "Error retrieving student applications.");
//            e.printStackTrace();
//        }
//    }
//}