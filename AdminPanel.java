package gui;

import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import db.db;
import java.sql.*;

public class AdminPanel extends JFrame {
    private Connection connection;
    private JTextField adminIdField;
    private JPasswordField passwordField;
    private String adminId;

    public AdminPanel() {
        setTitle("Admin Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Set up the connection to the database
        connection = db.getConnection(); // Ensure your db connection is set up properly.

        // Set up the login form layout
        JPanel loginPanel = new JPanel(new GridLayout(3, 2));
        JLabel adminIdLabel = new JLabel("Admin ID:");
        adminIdField = new JTextField(20);

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField(20);

        JButton loginButton = new JButton("Login");
        JButton cancelButton = new JButton("Cancel");

        // Add action listeners to the buttons
        loginButton.addActionListener(e -> login());
        cancelButton.addActionListener(e -> clearFields());

        // Add components to the login panel
        loginPanel.add(adminIdLabel);
        loginPanel.add(adminIdField);
        loginPanel.add(passwordLabel);
        loginPanel.add(passwordField);
        loginPanel.add(loginButton);
        loginPanel.add(cancelButton);

        add(loginPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Admin login functionality
    private void login() {
        adminId = adminIdField.getText();
        String password = new String(passwordField.getPassword());

        if (adminId.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Admin ID and Password.");
            return;
        }

        // Validate credentials in the database
        try {
            String sql = "SELECT * FROM Admin WHERE ID = ? AND Password = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, adminId);
            statement.setString(2, password);

            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                // Login successful
                JOptionPane.showMessageDialog(this, "Login successful!");
                dispose(); // Close the login frame
                showAdminDashboard(); // Proceed to the admin dashboard
            } else {
                // Incorrect credentials
                JOptionPane.showMessageDialog(this, "Invalid Admin ID or Password.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error while verifying credentials.");
            e.printStackTrace();
        }
    }

    // Clear the input fields
    private void clearFields() {
        adminIdField.setText("");
        passwordField.setText("");
    }

    // Admin Dashboard after successful login
    private void showAdminDashboard() {
        JFrame adminDashboard = new JFrame("Admin Dashboard");
        adminDashboard.setSize(500, 400);
        adminDashboard.setLayout(new GridLayout(5, 1));

        // Dashboard Buttons
        JButton manageStudentsButton = new JButton("Manage Students");
        JButton manageCompaniesButton = new JButton("Manage Companies");
        JButton manageJobsButton = new JButton("Manage Jobs");
        JButton managePlacementsButton = new JButton("Manage Placements");
        JButton logoutButton = new JButton("Logout");

        manageStudentsButton.addActionListener(e -> manageStudents());
        manageCompaniesButton.addActionListener(e -> manageCompanies1());
        manageJobsButton.addActionListener(e -> manageJobs());
        managePlacementsButton.addActionListener(e -> managePlacements());
        logoutButton.addActionListener(e -> logout(adminDashboard));

        // Add buttons to the admin dashboard
        adminDashboard.add(manageStudentsButton);
        adminDashboard.add(manageCompaniesButton);
        adminDashboard.add(manageJobsButton);
        adminDashboard.add(managePlacementsButton);
        adminDashboard.add(logoutButton);

        adminDashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        adminDashboard.setVisible(true);
    }

    // Log out the admin and return to the login screen
    private void logout(JFrame adminDashboard) {
        adminDashboard.dispose(); // Close the admin dashboard
        new AdminPanel(); // Return to the login panel
    }

    // Manage Students
    private void manageStudents() {
        String[] options = {"Add", "Update", "Delete", "Search", "Display"};
        int choice = JOptionPane.showOptionDialog(this, "Choose an action", "Manage Students",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        switch (choice) {
            case 0: 
                addStudent(); 
                break;
            case 1: 
                updateStudent(); 
                break;
            case 2: 
                deleteStudent(); 
                break;
            case 3: 
                searchStudent(); 
                break;
            case 4: 
                displayAllStudents(); 
                break;
            default:
                break;
        }
    }

    // Manage Companies
    private void manageCompanies1() {
        String[] options = {"Add", "Update", "Delete", "Search", "Display"};
        int choice = JOptionPane.showOptionDialog(this, "Choose an action", "Manage Companies",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        switch (choice) {
            case 0: 
                addCompany(); 
                break;
            case 1: 
                updateCompany(); 
                break;
            case 2: 
                deleteCompany(); 
                break;
            case 3: 
                searchCompany(); 
                break;
            case 4: 
                displayAllCompanies(); 
                break;
            default:
                break;
        }
    }
    
//    private void displayAllStudents() {
//   	    try {
//   	        String sql = "SELECT * FROM Student";
//   	        PreparedStatement statement = connection.prepareStatement(sql);
//   	        ResultSet rs = statement.executeQuery();
//   	        // Define column names for the table
//   	        String[] columnNames = {"Student ID", "First Name", "Last Name", "Reg Number", "Phone Number",
//   	                                "Date of Birth", "Address", "Email", "Gender", "Course ID", "CGPA", "Mentor ID","Current Semeter"};
//   	        // Collect data from ResultSet
//   	        ArrayList<Object[]> data = new ArrayList<>();
//   	        while (rs.next()) {
//   	            Object[] row = new Object[13];
//   	            row[0] = rs.getInt("Student_ID");
//   	            row[1] = rs.getString("First_Name");
//   	            row[2] = rs.getString("Last_Name");
//   	            row[3] = rs.getString("Reg_Number");
//   	            row[4] = rs.getString("Phone_Number");
//   	            row[5] = rs.getString("Date_Of_Birth");
//   	            row[6] = rs.getString("Address");
//   	            row[7] = rs.getString("Email");
//   	            row[8] = rs.getString("Gender");
//   	            row[9] = rs.getInt("Course_ID");
//   	            row[10] = rs.getDouble("CGPA");
//   	            row[11] = rs.getInt("Mentor_ID");
//   	            row[12] = rs.getInt("Current_Semester");
//   	            data.add(row);
//   	        }
//   	        // Convert the ArrayList into a 2D array
//   	        Object[][] dataArray = new Object[data.size()][12];
//   	        dataArray = data.toArray(dataArray);
//   	        // Create a JTable with the data and column names
//   	        JTable table = new JTable(dataArray, columnNames);
//   	        table.setPreferredScrollableViewportSize(new Dimension(800, 400));
//   	        // Place the JTable inside a JScrollPane for better scrolling
//   	        JScrollPane scrollPane = new JScrollPane(table);
//   	        // Display the table inside a JOptionPane
//   	        JOptionPane.showMessageDialog(null, scrollPane, "Student Details", JOptionPane.INFORMATION_MESSAGE);
//   	    } catch (SQLException e) {
//   	        JOptionPane.showMessageDialog(null, "Error displaying students: " + e.getMessage());
//   	    }
//   	
//   	}
    

private void displayAllStudents() {
   	    try {
   	        String sql = "SELECT * FROM Student";
   	        PreparedStatement statement = connection.prepareStatement(sql);
   	        ResultSet rs = statement.executeQuery();
   	        // Define column names for the table
   	        String[] columnNames = {"Student ID", "First Name", "Last Name", "Reg Number", "Phone Number",
   	                                "Date of Birth", "Address", "Email", "Gender", "Course ID", "CGPA", "Mentor ID","Current Semeter","Password"};
   	        // Collect data from ResultSet
   	        ArrayList<Object[]> data = new ArrayList<>();
   	        while (rs.next()) {
   	            Object[] row = new Object[14];
   	            row[0] = rs.getInt("Student_ID");
   	            row[1] = rs.getString("First_Name");
   	            row[2] = rs.getString("Last_Name");
   	            row[3] = rs.getString("Reg_Number");
   	            row[4] = rs.getString("Phone_Number");
   	            row[5] = rs.getString("Date_Of_Birth");
   	            row[6] = rs.getString("Address");
   	            row[7] = rs.getString("Email");
   	            row[8] = rs.getString("Gender");
   	            row[9] = rs.getInt("Course_ID");
   	            row[10] = rs.getDouble("CGPA");
   	            row[11] = rs.getInt("Mentor_ID");
   	            row[12] = rs.getInt("Current_Semester");
   	            row[13] = rs.getString("Password");
   	          
   	            data.add(row);
   	        }
   	        // Convert the ArrayList into a 2D array
   	        Object[][] dataArray = new Object[data.size()][12];
   	        dataArray = data.toArray(dataArray);
   	        // Create a JTable with the data and column names
   	        JTable table = new JTable(dataArray, columnNames);
   	        table.setPreferredScrollableViewportSize(new Dimension(800, 400));
   	        // Place the JTable inside a JScrollPane for better scrolling
   	        JScrollPane scrollPane = new JScrollPane(table);
   	        // Display the table inside a JOptionPane
   	        JOptionPane.showMessageDialog(null, scrollPane, "Student Details", JOptionPane.INFORMATION_MESSAGE);
   	    } catch (SQLException e) {
   	        JOptionPane.showMessageDialog(null, "Error displaying students: " + e.getMessage());
   	    }
   	
   	}


//    	private void displayAllStudents() {
//    	    try {
//    	        String sql = "SELECT * FROM Student";
//    	        PreparedStatement statement = connection.prepareStatement(sql);
//    	        ResultSet rs = statement.executeQuery();
//
//    	        // Define column names for the table
//    	        String[] columnNames = {"Student ID", "First Name", "Last Name", "Reg Number", "Phone Number", 
//    	                                "Date of Birth", "Address", "Email", "Gender", "Course ID", "CGPA", "Mentor ID","Current Semeter"};
//
//    	        // Collect data from ResultSet
//    	        ArrayList<Object[]> data = new ArrayList<>();
//    	        while (rs.next()) {
//    	            Object[] row = new Object[12];
//    	            row[0] = rs.getInt("Student_ID");
//    	            row[1] = rs.getString("First_Name");
//    	            row[2] = rs.getString("Last_Name");
//    	            row[3] = rs.getString("Reg_Number");
//    	            row[4] = rs.getString("Phone_Number");
//    	            row[5] = rs.getString("Date_Of_Birth");
//    	            row[6] = rs.getString("Address");
//    	            row[7] = rs.getString("Email");
//    	            row[8] = rs.getString("Gender");
//    	            row[9] = rs.getInt("Course_ID");
//    	            row[10] = rs.getDouble("CGPA");
//    	            row[11] = rs.getInt("Mentor_ID");
//    	            row[12] = rs.getInt("Current_Semester");
//    	            row[13] = rs.getInt("Password");
//    	            data.add(row);
//    	        }
//
//    	        // Convert the ArrayList into a 2D array
//    	        Object[][] dataArray = new Object[data.size()][13];
//    	        dataArray = data.toArray(dataArray);
//
//    	        // Create a JTable with the data and column names
//    	        JTable table = new JTable(dataArray, columnNames);
//    	        table.setPreferredScrollableViewportSize(new Dimension(800, 400));
//    	        // Place the JTable inside a JScrollPane for better scrolling
//    	        JScrollPane scrollPane = new JScrollPane(table);
//
//    	        // Display the table inside a JOptionPane
//    	        JOptionPane.showMessageDialog(null, scrollPane, "Student Details", JOptionPane.INFORMATION_MESSAGE);
//
//    	    } catch (SQLException e) {
//    	        JOptionPane.showMessageDialog(null, "Error displaying students: " + e.getMessage());
//    	    }
//    	
//    	}

    	// Add Student
    	private void addStudent() {
    		JTextField firstNameField = new JTextField();
    		JTextField lastNameField = new JTextField();
    		JTextField regNumberField = new JTextField();
    		JTextField phoneNumberField = new JTextField();
    		JTextField dateOfBirthField = new JTextField();
    		JTextField addressField = new JTextField();
    		JTextField emailField = new JTextField();
    		JTextField genderField = new JTextField();
    		JTextField courseIdField = new JTextField();
    		JTextField cgpaField = new JTextField();
    		JTextField mentorIdField = new JTextField();
    		JTextField currentSemesterField = new JTextField();
    
    		Object[] message = { "First Name:", firstNameField, "Last Name:", lastNameField, "Reg Number:", regNumberField,
    				"Phone Number:", phoneNumberField, "Date of Birth (YYYY-MM-DD):", dateOfBirthField, "Address:",
    				addressField, "Email:", emailField, "Gender (M/F):", genderField, "Course ID:", courseIdField, "CGPA:",
    				cgpaField, "Mentor ID:", mentorIdField, "Current Semester:", currentSemesterField
    
    		};
    
    		int option = JOptionPane.showConfirmDialog(null, message, "Enter Student Details",
    				JOptionPane.OK_CANCEL_OPTION);
    
    		if (option == JOptionPane.OK_OPTION) {
    			try {
    				String sql = "INSERT INTO Student (First_Name, Last_Name, Reg_Number, Phone_Number, Date_Of_Birth, Address, Email, Gender, Course_ID, CGPA, Mentor_ID,Current_Semester) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?)";
    				PreparedStatement statement = connection.prepareStatement(sql);
    				statement.setString(1, firstNameField.getText());
    				statement.setString(2, lastNameField.getText());
    				statement.setString(3, regNumberField.getText());
    				statement.setString(4, phoneNumberField.getText());
    				statement.setString(5, dateOfBirthField.getText());
    				statement.setString(6, addressField.getText());
    				statement.setString(7, emailField.getText());
    				statement.setString(8, genderField.getText());
    				statement.setInt(9, Integer.parseInt(courseIdField.getText()));
    				statement.setDouble(10, Double.parseDouble(cgpaField.getText()));
    				statement.setInt(11, Integer.parseInt(mentorIdField.getText()));
    				statement.setInt(12, Integer.parseInt(currentSemesterField.getText()));
    
    				statement.executeUpdate();
    				JOptionPane.showMessageDialog(null, "Student added successfully.");
    			} catch (SQLException e) {
    				JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
    			} catch (Exception e) {
                  JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
    	            }
    		}
    	}


    	
//    	private void updateStudent() {
//	    String regNumber = JOptionPane.showInputDialog("Enter Registration Number of student to update:");
//	    if (regNumber != null && !regNumber.trim().isEmpty()) {
//	        try {
//	            String sql = "SELECT * FROM Student WHERE Reg_Number = ?";
//	            PreparedStatement statement = connection.prepareStatement(sql);
//	            statement.setString(1, regNumber);
//	            ResultSet rs = statement.executeQuery();
//
//	            if (rs.next()) {
//	                // Pre-fill fields with existing values
//	                JTextField firstNameField = new JTextField(rs.getString("First_Name"));
//	                JTextField lastNameField = new JTextField(rs.getString("Last_Name"));
//	                JTextField phoneNumberField = new JTextField(rs.getString("Phone_Number"));
//	                JTextField dateOfBirthField = new JTextField(rs.getString("Date_Of_Birth"));
//	                JTextField addressField = new JTextField(rs.getString("Address"));
//	                JTextField emailField = new JTextField(rs.getString("Email"));
//	                JTextField genderField = new JTextField(rs.getString("Gender"));
//	                JTextField courseIdField = new JTextField(String.valueOf(rs.getInt("Course_ID")));
//	                JTextField cgpaField = new JTextField(String.valueOf(rs.getDouble("CGPA")));
//	                JTextField mentorIdField = new JTextField(String.valueOf(rs.getInt("Mentor_ID")));
//	                JTextField currentSemesterField = new JTextField(String.valueOf(rs.getInt("Current_Semester")));
//	                JTextField PasswordField = new JTextField(String.valueOf(rs.getInt("Password")));
//	                Object[] message = { 
//	                    "First Name:", firstNameField, 
//	                    "Last Name:", lastNameField, 
//	                    "Phone Number:", phoneNumberField, 
//	                    "Date of Birth (YYYY-MM-DD):", dateOfBirthField, 
//	                    "Address:", addressField, 
//	                    "Email:", emailField, 
//	                    "Gender (M/F):", genderField, 
//	                    "Course ID:", courseIdField, 
//	                    "CGPA:", cgpaField, 
//	                    "Mentor ID:", mentorIdField, 
//	                    "Current Semester:", currentSemesterField,
//	                   "Password",PasswordField
//	                };
//
//	                int option = JOptionPane.showConfirmDialog(null, message, "Update Student Details", JOptionPane.OK_CANCEL_OPTION);
//
//	                if (option == JOptionPane.OK_OPTION) {
//	                    try {
//	                        // Validate Current Semester and other numeric fields
//	                        int currentSemester = Integer.parseInt(currentSemesterField.getText().trim());
//	                        double cgpa = Double.parseDouble(cgpaField.getText().trim());
//	                        int courseId = Integer.parseInt(courseIdField.getText().trim());
//	                        int mentorId = Integer.parseInt(mentorIdField.getText().trim());
//
//	                        String updateSql = "UPDATE Student SET First_Name = ?, Last_Name = ?, Phone_Number = ?, Date_Of_Birth = ?, Address = ?, Email = ?, Gender = ?, Course_ID = ?, CGPA = ?, Mentor_ID = ?, Current_Semester = ?,Password = ? WHERE Reg_Number = ?";
//	                        PreparedStatement updateStmt = connection.prepareStatement(updateSql);
//	                        updateStmt.setString(1, firstNameField.getText());
//	                        updateStmt.setString(2, lastNameField.getText());
//	                        updateStmt.setString(3, phoneNumberField.getText());
//	                        updateStmt.setString(4, dateOfBirthField.getText());
//	                        updateStmt.setString(5, addressField.getText());
//	                        updateStmt.setString(6, emailField.getText());
//	                        updateStmt.setString(7, genderField.getText());
//	                        updateStmt.setInt(8, courseId);
//	                        updateStmt.setDouble(9, cgpa);
//	                        updateStmt.setInt(10, mentorId);
//	                        updateStmt.setInt(11, currentSemester);
//	                        updateStmt.setString(12, regNumber);
//	                        updateStmt.setString(13, PasswordField.getText());
//	                        updateStmt.executeUpdate();
//
//	                        JOptionPane.showMessageDialog(null, "Student details updated successfully.");
//	                    } catch (NumberFormatException e) {
//	                        JOptionPane.showMessageDialog(null, "Please enter valid numeric values for fields like CGPA, Current Semester, etc.");
//	                    }
//	                }
//	            } else {
//	                JOptionPane.showMessageDialog(null, "Student with this Registration Number not found.");
//	            }
//	        } catch (SQLException e) {
//	            JOptionPane.showMessageDialog(null, "Error updating student: " + e.getMessage());
//	        }
//	    }
//	}
    	private void updateStudent() {
       	    try {
       	        // Prompt for Student ID
       	        String studentId = JOptionPane.showInputDialog(this, "Enter Student ID to update:");
       	        if (studentId == null || studentId.trim().isEmpty()) {
       	            JOptionPane.showMessageDialog(this, "Student ID cannot be empty.");
       	            return;
       	        }
       	        // Query to get all attributes of the student
       	        String sql = "SELECT * FROM Student WHERE Student_ID = ?";
       	        PreparedStatement statement = connection.prepareStatement(sql);
       	        statement.setString(1, studentId);
       	        ResultSet resultSet = statement.executeQuery();
       	        if (!resultSet.next()) {
       	            JOptionPane.showMessageDialog(this, "Student not found.");
       	            return;
       	        }
       	        // Fetch current values
       	        String regNumber = resultSet.getString("Reg_Number");
       	        String firstName = resultSet.getString("First_Name");
       	        String lastName = resultSet.getString("Last_Name");
       	        String phoneNumber = resultSet.getString("Phone_Number");
       	        Date dob = resultSet.getDate("Date_Of_Birth");
       	        String address = resultSet.getString("Address");
       	        String email = resultSet.getString("Email");
       	        String gender = resultSet.getString("Gender");
       	        int courseId = resultSet.getInt("Course_ID");
       	        double cgpa = resultSet.getDouble("CGPA");
       	        String mentorId = resultSet.getString("Mentor_ID");
       	        int currentSemester = resultSet.getInt("Current_Semester");
       	        String password = resultSet.getString("Password");
       	        // Prompt for new values
       	        String newRegNumber = JOptionPane.showInputDialog(this, "Registration Number:", regNumber);
       	        String newFirstName = JOptionPane.showInputDialog(this, "First Name:", firstName);
       	        String newLastName = JOptionPane.showInputDialog(this, "Last Name:", lastName);
       	        String newPhoneNumber = JOptionPane.showInputDialog(this, "Phone Number:", phoneNumber);
       	        String newDobStr = JOptionPane.showInputDialog(this, "Date of Birth (YYYY-MM-DD):", dob != null ? dob.toString() : "");
       	        String newAddress = JOptionPane.showInputDialog(this, "Address:", address);
       	        String newEmail = JOptionPane.showInputDialog(this, "Email:", email);
       	        String newGender = JOptionPane.showInputDialog(this, "Gender (M/F):", gender);
       	        String newCourseIdStr = JOptionPane.showInputDialog(this, "Course ID:", String.valueOf(courseId));
       	        String newCgpaStr = JOptionPane.showInputDialog(this, "CGPA:", String.valueOf(cgpa));
       	        String newMentorId = JOptionPane.showInputDialog(this, "Mentor ID:", mentorId);
       	        String newSemesterStr = JOptionPane.showInputDialog(this, "Current Semester:", String.valueOf(currentSemester));
       	        String newPassword = JOptionPane.showInputDialog(this, "Password:", password);
       	        // Parse values
       	        int newCourseId = Integer.parseInt(newCourseIdStr);
       	        double newCgpa = Double.parseDouble(newCgpaStr);
       	        int newSemester = Integer.parseInt(newSemesterStr);
       	        Date newDob = Date.valueOf(newDobStr);
       	        // Update query
       	        String updateSql = "UPDATE Student SET Reg_Number = ?, First_Name = ?, Last_Name = ?, Phone_Number = ?, "
       	                         + "Date_Of_Birth = ?, Address = ?, Email = ?, Gender = ?, Course_ID = ?, CGPA = ?, "
       	                         + "Mentor_ID = ?, Current_Semester = ?, Password = ? WHERE Student_ID = ?";
       	        PreparedStatement updateStatement = connection.prepareStatement(updateSql);
       	        updateStatement.setString(1, newRegNumber);
       	        updateStatement.setString(2, newFirstName);
       	        updateStatement.setString(3, newLastName);
       	        updateStatement.setString(4, newPhoneNumber);
       	        updateStatement.setDate(5, newDob);
       	        updateStatement.setString(6, newAddress);
       	        updateStatement.setString(7, newEmail);
       	        updateStatement.setString(8, newGender);
       	        updateStatement.setInt(9, newCourseId);
       	        updateStatement.setDouble(10, newCgpa);
       	        updateStatement.setString(11, newMentorId);
       	        updateStatement.setInt(12, newSemester);
       	        updateStatement.setString(13, newPassword);
       	        updateStatement.setString(14, studentId);
       	        int rowsAffected = updateStatement.executeUpdate();
       	        if (rowsAffected > 0) {
       	            JOptionPane.showMessageDialog(this, "Student updated successfully.");
       	        } else {
       	            JOptionPane.showMessageDialog(this, "Failed to update student.");
       	        }
       	    } catch (SQLException e) {
       	        JOptionPane.showMessageDialog(this, "Error updating student.");
       	        e.printStackTrace();
       	    } catch (NumberFormatException e) {
       	        JOptionPane.showMessageDialog(this, "Invalid input for numeric fields.");
       	    }
       	}



        // Delete Student
        private void deleteStudent() {
            String regNumber = JOptionPane.showInputDialog("Enter Registration Number of student to delete:");
            if (regNumber != null && !regNumber.trim().isEmpty()) {
                try {
                    String sql = "DELETE FROM Student WHERE Reg_Number = ?";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setString(1, regNumber);
                    int rowsAffected = statement.executeUpdate();
                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(null, "Student deleted successfully.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Student not found.");
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error deleting student: " + e.getMessage());
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
                }
            }
        }

    	// Search Student
//    Shreya code
        //private void searchStudent() {
//    		String regNumber = JOptionPane.showInputDialog("Enter Registration Number to search:");
//    		if (regNumber != null && !regNumber.trim().isEmpty()) {
//    			try {
//    				String sql = "SELECT * FROM Student WHERE Reg_Number = ?";
//    				PreparedStatement statement = connection.prepareStatement(sql);
//    				statement.setString(1, regNumber);
//    				ResultSet rs = statement.executeQuery();
//    				if (rs.next()) {
//    					String studentInfo = "First Name: " + rs.getString("First_Name") + "\nLast Name: "
//    							+ rs.getString("Last_Name") + "\nPhone: " + rs.getString("Phone_Number") + "\nDOB: "
//    							+ rs.getString("Date_Of_Birth") + "\nAddress: " + rs.getString("Address") + "\nEmail: "
//    							+ rs.getString("Email") + "\nGender: " + rs.getString("Gender") + "\nCourse ID: "
//    							+ rs.getInt("Course_ID") + "\nCGPA: " + rs.getDouble("CGPA") + "\nMentor ID: "
//    							+ rs.getInt("Mentor_ID") + "\nCurrent Semester: " + rs.getInt("Current_Semester")+ rs.getInt("Password");
//    
//    					JOptionPane.showMessageDialog(null, studentInfo);
//    				} else {
//    					JOptionPane.showMessageDialog(null, "Student not found.");
//    				}
//    			} catch (SQLException e) {
//    				JOptionPane.showMessageDialog(null, "Error searching student: " + e.getMessage());
//    			}
//    		}
//    
//    		// Placeholder for other functions
//    
//    	}
     // Search Student
        private void searchStudent() {
            String regNumber = JOptionPane.showInputDialog("Enter Registration Number of student to search:");

            if (regNumber != null && !regNumber.trim().isEmpty()) {
                try {
                    String sql = "SELECT * FROM Student WHERE Reg_Number = ?";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setString(1, regNumber);
                    ResultSet rs = statement.executeQuery();

                    if (rs.next()) {
                        // Display the student details in a message dialog
                        String studentDetails = "Student ID: " + rs.getInt("Student_ID") + "\n" +
                                                "First Name: " + rs.getString("First_Name") + "\n" +
                                                "Last Name: " + rs.getString("Last_Name") + "\n" +
                                                "Reg Number: " + rs.getString("Reg_Number") + "\n" +
                                                "Phone Number: " + rs.getString("Phone_Number") + "\n" +
                                                "Date of Birth: " + rs.getString("Date_Of_Birth") + "\n" +
                                                "Address: " + rs.getString("Address") + "\n" +
                                                "Email: " + rs.getString("Email") + "\n" +
                                                "Gender: " + rs.getString("Gender") + "\n" +
                                                "Course ID: " + rs.getInt("Course_ID") + "\n" +
                                                "CGPA: " + rs.getDouble("CGPA") + "\n" +
                                                "Mentor ID: " + rs.getInt("Mentor_ID") + "\n" +
                                                "Current Semester: " + rs.getInt("Current_Semester");

                        JOptionPane.showMessageDialog(this, studentDetails, "Student Details", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this, "No student found with the given registration number.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(this, "Error searching for student: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }


   // Display All Companies

        private void manageCompanies() {
            String[] options = {"Add", "Update", "Delete", "Search", "Display All"};
            int choice = JOptionPane.showOptionDialog(this, "Choose an action", "Manage Companies", 
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

            switch (choice) {
                case 0: 
                    addCompany(); 
                    break;
                case 1: 
                    updateCompany(); 
                    break;
                case 2: 
                    deleteCompany(); 
                    break;
                case 3: 
                    searchCompany(); 
                    break;
                case 4: 
                    displayAllCompanies(); 
                    break;
                default:
                    break;
            }
        }

        
     // Add Company
        private void addCompany() {
            JTextField companyIdField = new JTextField();  // New field for Company_ID
            JTextField companyNameField = new JTextField();
            JTextField locationField = new JTextField();
            JTextField industryTypeField = new JTextField();
            JTextField contactField = new JTextField();
            JTextField emailField = new JTextField();

            Object[] message = {
                "Company ID (Enter unique ID):", companyIdField,
                "Company Name:", companyNameField,
                "Location:", locationField,
                "Industry Type:", industryTypeField,
                "Contact:", contactField,
                "Email:", emailField
            };

            int option = JOptionPane.showConfirmDialog(null, message, "Enter Company Details", JOptionPane.OK_CANCEL_OPTION);

            if (option == JOptionPane.OK_OPTION) {
                try {
                    // Check if the Company_ID already exists
                    String checkSql = "SELECT COUNT(*) FROM Company WHERE Company_ID = ?";
                    PreparedStatement checkStmt = connection.prepareStatement(checkSql);
                    checkStmt.setInt(1, Integer.parseInt(companyIdField.getText()));
                    ResultSet rs = checkStmt.executeQuery();
                    rs.next();
                    if (rs.getInt(1) > 0) {
                        JOptionPane.showMessageDialog(null, "Company ID already exists. Please enter a unique ID.");
                        return; // Exit the method if the ID is not unique
                    }

                    // Proceed to insert the new company
                    String sql = "INSERT INTO Company (Company_ID, Company_Name, Location, Industry_Type, Contact, Email) VALUES (?, ?, ?, ?, ?, ?)";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setInt(1, Integer.parseInt(companyIdField.getText())); // Set the Company_ID manually
                    statement.setString(2, companyNameField.getText());
                    statement.setString(3, locationField.getText());
                    statement.setString(4, industryTypeField.getText());
                    statement.setString(5, contactField.getText());
                    statement.setString(6, emailField.getText());
                    statement.executeUpdate();

                    JOptionPane.showMessageDialog(null, "Company added successfully.");
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error adding company: " + e.getMessage());
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
                }
            }
        }


        // Update Company
        private void updateCompany() {
            String companyId = JOptionPane.showInputDialog("Enter Company ID to update:");
            if (companyId != null && !companyId.trim().isEmpty()) {
                try {
                    String sql = "SELECT * FROM Company WHERE Company_ID = ?";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setString(1, companyId);
                    ResultSet rs = statement.executeQuery();

                    if (rs.next()) {
                        // Pre-fill fields with existing values
                        JTextField companyNameField = new JTextField(rs.getString("Company_Name"));
                        JTextField locationField = new JTextField(rs.getString("Location"));
                        JTextField industryTypeField = new JTextField(rs.getString("Industry_Type"));
                        JTextField contactField = new JTextField(rs.getString("Contact"));
                        JTextField emailField = new JTextField(rs.getString("Email"));

                        Object[] message = {
                            "Company Name:", companyNameField,
                            "Location:", locationField,
                            "Industry Type:", industryTypeField,
                            "Contact:", contactField,
                            "Email:", emailField
                        };

                        int option = JOptionPane.showConfirmDialog(null, message, "Update Company Details", JOptionPane.OK_CANCEL_OPTION);

                        if (option == JOptionPane.OK_OPTION) {
                            String updateSql = "UPDATE Company SET Company_Name = ?, Location = ?, Industry_Type = ?, Contact = ?, Email = ? WHERE Company_ID = ?";
                            PreparedStatement updateStmt = connection.prepareStatement(updateSql);
                            updateStmt.setString(1, companyNameField.getText());
                            updateStmt.setString(2, locationField.getText());
                            updateStmt.setString(3, industryTypeField.getText());
                            updateStmt.setString(4, contactField.getText());
                            updateStmt.setString(5, emailField.getText());
                            updateStmt.setInt(6, Integer.parseInt(companyId));
                            updateStmt.executeUpdate();
                            JOptionPane.showMessageDialog(null, "Company details updated successfully.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Company with this ID not found.");
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error updating company: " + e.getMessage());
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
                }
            }
        }

        // Delete Company
        private void deleteCompany() {
            String companyId = JOptionPane.showInputDialog("Enter Company ID to delete:");
            if (companyId != null && !companyId.trim().isEmpty()) {
                try {
                    String sql = "DELETE FROM Company WHERE Company_ID = ?";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setString(1, companyId);
                    int rowsAffected = statement.executeUpdate();
                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(null, "Company deleted successfully.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Company not found.");
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error deleting company: " + e.getMessage());
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
                }
            }
        }

        // Search Company
        private void searchCompany() {
            String companyId = JOptionPane.showInputDialog("Enter Company ID to search:");
            if (companyId != null && !companyId.trim().isEmpty()) {
                try {
                    String sql = "SELECT * FROM Company WHERE Company_ID = ?";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setString(1, companyId);
                    ResultSet rs = statement.executeQuery();
                    if (rs.next()) {
                        String companyInfo = "Company Name: " + rs.getString("Company_Name") +
                                "\nLocation: " + rs.getString("Location") +
                                "\nIndustry Type: " + rs.getString("Industry_Type") +
                                "\nContact: " + rs.getString("Contact") +
                                "\nEmail: " + rs.getString("Email");

                        JOptionPane.showMessageDialog(null, companyInfo);
                    } else {
                        JOptionPane.showMessageDialog(null, "Company not found.");
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error searching company: " + e.getMessage());
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
                }
            }
        }

        // Display All Companies
        private void displayAllCompanies() {
            try {
                String sql = "SELECT * FROM Company";
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery();

                // Create column names for the table
                String[] columnNames = {"Company ID", "Company Name", "Location", "Industry Type", "Contact", "Email"};

                // Collect data from ResultSet
                ArrayList<Object[]> data = new ArrayList<>();
                while (rs.next()) {
                    Object[] row = new Object[6];
                    row[0] = rs.getInt("Company_ID");
                    row[1] = rs.getString("Company_Name");
                    row[2] = rs.getString("Location");
                    row[3] = rs.getString("Industry_Type");
                    row[4] = rs.getString("Contact");
                    row[5] = rs.getString("Email");
                    data.add(row);
                }

                // Convert the ArrayList into a 2D array
                Object[][] dataArray = new Object[data.size()][6];
                dataArray = data.toArray(dataArray);

                // Create a JTable with the data and column names
                JTable table = new JTable(dataArray, columnNames);

                // Place the JTable inside a JScrollPane for better scrolling
                JScrollPane scrollPane = new JScrollPane(table);

                // Display the table inside a JOptionPane
                JOptionPane.showMessageDialog(null, scrollPane, "Company Details", JOptionPane.INFORMATION_MESSAGE);

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Error displaying companies: " + e.getMessage());
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
            }
        }

        
        private void manageJobs() {
            String[] options = {"Add", "Update", "Delete", "Search", "Display"};
            int choice = JOptionPane.showOptionDialog(this, "Choose an action", "Manage Jobs", 
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

            switch (choice) {
                case 0: 
                    addJob(); 
                    break;
                case 1: 
                    updateJob(); 
                    break;
                case 2: 
                    deleteJob(); 
                    break;
                case 3: 
                    searchJob(); 
                    break;
                case 4: 
                    displayAllJobs(); 
                    break;
                default:
                    break;
            }
        }
        private void addJob() {
            JTextField jobIDField = new JTextField();
            JTextField companyIDField = new JTextField();
            JTextField positionField = new JTextField();
            JTextField eligibleBranchField = new JTextField();
            JTextField locationField = new JTextField();
            JTextField jobTypeField = new JTextField();
            JTextField cgpaRequiredField = new JTextField();

            Object[] message = {
                "Job ID:", jobIDField,
                "Company ID:", companyIDField,
                "Position:", positionField,
                "Eligible Branch:", eligibleBranchField,
                "Location:", locationField,
                "Job Type:", jobTypeField,
                "CGPA Required:", cgpaRequiredField
            };

            int option = JOptionPane.showConfirmDialog(null, message, "Enter Job Details", JOptionPane.OK_CANCEL_OPTION);

            if (option == JOptionPane.OK_OPTION) {
                try {
                    String sql = "INSERT INTO jobs (Job_ID, Company_ID, Position, Eligible_Branch, Location, Job_Type, CGPA_Required) VALUES (?, ?, ?, ?, ?, ?, ?)";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setInt(1, Integer.parseInt(jobIDField.getText()));
                    statement.setInt(2, Integer.parseInt(companyIDField.getText()));
                    statement.setString(3, positionField.getText());
                    statement.setString(4, eligibleBranchField.getText());
                    statement.setString(5, locationField.getText());
                    statement.setString(6, jobTypeField.getText());
                    statement.setBigDecimal(7, new BigDecimal(cgpaRequiredField.getText()));
                    statement.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Job added successfully.");
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error adding job: " + e.getMessage());
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
                }
            }
        }
        private void updateJob() {
            String jobID = JOptionPane.showInputDialog("Enter Job ID to update:");
            if (jobID != null && !jobID.trim().isEmpty()) {
                try {
                    String sql = "SELECT * FROM jobs WHERE Job_ID = ?";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setInt(1, Integer.parseInt(jobID));
                    ResultSet rs = statement.executeQuery();

                    if (rs.next()) {
                        JTextField companyIDField = new JTextField(String.valueOf(rs.getInt("Company_ID")));
                        JTextField positionField = new JTextField(rs.getString("Position"));
                        JTextField eligibleBranchField = new JTextField(rs.getString("Eligible_Branch"));
                        JTextField locationField = new JTextField(rs.getString("Location"));
                        JTextField jobTypeField = new JTextField(rs.getString("Job_Type"));
                        JTextField cgpaRequiredField = new JTextField(String.valueOf(rs.getBigDecimal("CGPA_Required")));

                        Object[] message = {
                            "Company ID:", companyIDField,
                            "Position:", positionField,
                            "Eligible Branch:", eligibleBranchField,
                            "Location:", locationField,
                            "Job Type:", jobTypeField,
                            "CGPA Required:", cgpaRequiredField
                        };

                        int option = JOptionPane.showConfirmDialog(null, message, "Update Job Details", JOptionPane.OK_CANCEL_OPTION);

                        if (option == JOptionPane.OK_OPTION) {
                            String updateSql = "UPDATE jobs SET Company_ID = ?, Position = ?, Eligible_Branch = ?, Location = ?, Job_Type = ?, CGPA_Required = ? WHERE Job_ID = ?";
                            PreparedStatement updateStmt = connection.prepareStatement(updateSql);
                            updateStmt.setInt(1, Integer.parseInt(companyIDField.getText()));
                            updateStmt.setString(2, positionField.getText());
                            updateStmt.setString(3, eligibleBranchField.getText());
                            updateStmt.setString(4, locationField.getText());
                            updateStmt.setString(5, jobTypeField.getText());
                            updateStmt.setBigDecimal(6, new BigDecimal(cgpaRequiredField.getText()));
                            updateStmt.setInt(7, Integer.parseInt(jobID));
                            updateStmt.executeUpdate();
                            JOptionPane.showMessageDialog(null, "Job details updated successfully.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Job with this ID not found.");
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error updating job: " + e.getMessage());
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
                }
            }
        }
        private void deleteJob() {
            String jobID = JOptionPane.showInputDialog("Enter Job ID to delete:");
            if (jobID != null && !jobID.trim().isEmpty()) {
                try {
                    String sql = "DELETE FROM jobs WHERE Job_ID = ?";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setInt(1, Integer.parseInt(jobID));
                    int rowsAffected = statement.executeUpdate();
                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(null, "Job deleted successfully.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Job not found.");
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error deleting job: " + e.getMessage());
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
                }
            }
        }
        private void searchJob() {
            String jobID = JOptionPane.showInputDialog("Enter Job ID to search:");
            if (jobID != null && !jobID.trim().isEmpty()) {
                try {
                    String sql = "SELECT * FROM jobs WHERE Job_ID = ?";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setInt(1, Integer.parseInt(jobID));
                    ResultSet rs = statement.executeQuery();
                    if (rs.next()) {
                        String jobInfo = "Company ID: " + rs.getInt("Company_ID") +
                                "\nPosition: " + rs.getString("Position") +
                                "\nEligible Branch: " + rs.getString("Eligible_Branch") +
                                "\nLocation: " + rs.getString("Location") +
                                "\nJob Type: " + rs.getString("Job_Type") +
                                "\nCGPA Required: " + rs.getBigDecimal("CGPA_Required");

                        JOptionPane.showMessageDialog(null, jobInfo);
                    } else {
                        JOptionPane.showMessageDialog(null, "Job not found.");
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error searching job: " + e.getMessage());
                }
            }
        }
        private void displayAllJobs() {
            try {
                String sql = "SELECT * FROM jobs";
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery();

                String[] columnNames = {"Job ID", "Company ID", "Position", "Eligible Branch", "Location", "Job Type", "CGPA Required"};
                ArrayList<Object[]> data = new ArrayList<>();
                while (rs.next()) {
                    Object[] row = new Object[7];
                    row[0] = rs.getInt("Job_ID");
                    row[1] = rs.getInt("Company_ID");
                    row[2] = rs.getString("Position");
                    row[3] = rs.getString("Eligible_Branch");
                    row[4] = rs.getString("Location");
                    row[5] = rs.getString("Job_Type");
                    row[6] = rs.getBigDecimal("CGPA_Required");
                    data.add(row);
                }

                Object[][] dataArray = new Object[data.size()][7];
                dataArray = data.toArray(dataArray);

                JTable table = new JTable(dataArray, columnNames);
                table.setPreferredScrollableViewportSize(new Dimension(800, 400));
                JScrollPane scrollPane = new JScrollPane(table);

                JDialog dialog = new JDialog();
                dialog.setTitle("Job Details");
                dialog.getContentPane().add(scrollPane);
                dialog.setSize(900, 500);
                dialog.setLocationRelativeTo(null);
                dialog.setVisible(true);

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Error displaying jobs: " + e.getMessage());
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
            }
        }


    

        private void managePlacements() {
            String[] options = {"Add", "Update", "Delete", "Search", "Display"};
            int choice = JOptionPane.showOptionDialog(this, "Choose an action", "Manage Placements", 
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

            switch (choice) {
                case 0: 
                    addPlacement(); 
                    break;
                case 1: 
                    updatePlacement(); 
                    break;
                case 2: 
                    deletePlacement(); 
                    break;
                case 3: 
                    searchPlacement(); 
                    break;
                case 4: 
                    displayPlacements(); 
                    break;
                default:
                    break;
            }
        }

        // Add Placement
        private void addPlacement() {
            JTextField studentIdField = new JTextField();
            JTextField companyIdField = new JTextField();
            JTextField placementDateField = new JTextField();
            JTextField bondField = new JTextField();
            JTextField packageField = new JTextField();

            Object[] message = {
                "Student ID:", studentIdField,
                "Company ID:", companyIdField,
                "Placement Date (YYYY-MM-DD):", placementDateField,
                "Bond Amount:", bondField,
                "Package:", packageField
            };

            int option = JOptionPane.showConfirmDialog(null, message, "Enter Placement Details", JOptionPane.OK_CANCEL_OPTION);

            if (option == JOptionPane.OK_OPTION) {
                try {
                    if (studentIdField.getText().trim().isEmpty() || companyIdField.getText().trim().isEmpty() ||
                        placementDateField.getText().trim().isEmpty() || bondField.getText().trim().isEmpty() || 
                        packageField.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Error: All fields must be filled out.");
                        return;
                    }

                    String sql = "INSERT INTO placed (Student_ID, Company_ID, Placement_Date, Bond, Package) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setInt(1, Integer.parseInt(studentIdField.getText()));
                    statement.setInt(2, Integer.parseInt(companyIdField.getText()));
                    statement.setDate(3, Date.valueOf(placementDateField.getText()));
                    statement.setDouble(4, Double.parseDouble(bondField.getText()));
                    statement.setDouble(5, Double.parseDouble(packageField.getText()));
                    statement.executeUpdate();
                    JOptionPane.showMessageDialog(null, "Placement added successfully.");
                } catch (SQLException | IllegalArgumentException e) {
                    JOptionPane.showMessageDialog(null, "Error adding placement: " + e.getMessage());
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
                }
            }
        }

        // Update Placement
        private void updatePlacement() {
            String studentId = JOptionPane.showInputDialog("Enter Student ID to update placement:");
            if (studentId != null && !studentId.trim().isEmpty()) {
                try {
                    String sql = "SELECT * FROM placed WHERE Student_ID = ?";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setString(1, studentId);
                    ResultSet rs = statement.executeQuery();

                    if (rs.next()) {
                        JTextField companyIdField = new JTextField(String.valueOf(rs.getInt("Company_ID")));
                        JTextField placementDateField = new JTextField(rs.getString("Placement_Date"));
                        JTextField bondField = new JTextField(String.valueOf(rs.getDouble("Bond")));
                        JTextField packageField = new JTextField(String.valueOf(rs.getDouble("Package")));

                        Object[] message = {
                            "Company ID:", companyIdField,
                            "Placement Date (YYYY-MM-DD):", placementDateField,
                            "Bond Amount:", bondField,
                            "Package:", packageField
                        };

                        int option = JOptionPane.showConfirmDialog(null, message, "Update Placement Details", JOptionPane.OK_CANCEL_OPTION);

                        if (option == JOptionPane.OK_OPTION) {
                            if (companyIdField.getText().trim().isEmpty() || placementDateField.getText().trim().isEmpty() ||
                                bondField.getText().trim().isEmpty() || packageField.getText().trim().isEmpty()) {
                                JOptionPane.showMessageDialog(null, "Error: All fields must be filled out.");
                                return;
                            }

                            String updateSql = "UPDATE placed SET Company_ID = ?, Placement_Date = ?, Bond = ?, Package = ? WHERE Student_ID = ?";
                            PreparedStatement updateStmt = connection.prepareStatement(updateSql);
                            updateStmt.setInt(1, Integer.parseInt(companyIdField.getText()));
                            updateStmt.setDate(2, Date.valueOf(placementDateField.getText()));
                            updateStmt.setDouble(3, Double.parseDouble(bondField.getText()));
                            updateStmt.setDouble(4, Double.parseDouble(packageField.getText()));
                            updateStmt.setInt(5, Integer.parseInt(studentId));
                            updateStmt.executeUpdate();
                            JOptionPane.showMessageDialog(null, "Placement details updated successfully.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Placement for this student not found.");
                    }
                } catch (SQLException | IllegalArgumentException e) {
                    JOptionPane.showMessageDialog(null, "Error updating placement: " + e.getMessage());
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
                }
            }
        }

        // Delete Placement
        private void deletePlacement() {
            String studentId = JOptionPane.showInputDialog("Enter Student ID to delete placement:");
            if (studentId != null && !studentId.trim().isEmpty()) {
                try {
                    String sql = "DELETE FROM placed WHERE Student_ID = ?";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setString(1, studentId);
                    int rowsAffected = statement.executeUpdate();
                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(null, "Placement deleted successfully.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Placement not found.");
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error deleting placement: " + e.getMessage());
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
                }
            }
        }

        // Search Placement
        private void searchPlacement() {
            String studentId = JOptionPane.showInputDialog("Enter Student ID to search placement:");
            if (studentId != null && !studentId.trim().isEmpty()) {
                try {
                    String sql = "SELECT * FROM placed WHERE Student_ID = ?";
                    PreparedStatement statement = connection.prepareStatement(sql);
                    statement.setString(1, studentId);
                    ResultSet rs = statement.executeQuery();
                    if (rs.next()) {
                        String placementInfo = "Student ID: " + rs.getInt("Student_ID") +
                                               "\nCompany ID: " + rs.getInt("Company_ID") +
                                               "\nPlacement Date: " + rs.getDate("Placement_Date") +
                                               "\nBond Amount: " + rs.getDouble("Bond") +
                                               "\nPackage: " + rs.getDouble("Package");

                        JOptionPane.showMessageDialog(null, placementInfo);
                    } else {
                        JOptionPane.showMessageDialog(null, "Placement not found.");
                    }
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error searching placement: " + e.getMessage());
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
                }
            }
        }

        
     // Display all Placements in a JTable using ArrayList
        private void displayPlacements() {
            try {
                String sql = "SELECT * FROM placed";
                Statement statement = connection.createStatement();
                ResultSet rs = statement.executeQuery(sql);

                // Define column names for the table
                String[] columnNames = {"Student ID", "Company ID", "Placement Date", "Bond", "Package"};

                // Create an ArrayList to hold the rows of the table
                ArrayList<Object[]> data = new ArrayList<>();

                // Process the result set and fill the ArrayList with rows
                while (rs.next()) {
                    Object[] row = new Object[5];
                    row[0] = rs.getInt("Student_ID");
                    row[1] = rs.getInt("Company_ID");
                    row[2] = rs.getDate("Placement_Date");
                    row[3] = rs.getDouble("Bond");
                    row[4] = rs.getDouble("Package");
                    data.add(row);
                }

                // Create a JTable with the data and column names
                Object[][] tableData = new Object[data.size()][5];
                for (int i = 0; i < data.size(); i++) {
                    tableData[i] = data.get(i);
                }

                JTable table = new JTable(tableData, columnNames);

                // Make the table scrollable
                JScrollPane scrollPane = new JScrollPane(table);
                table.setFillsViewportHeight(true);

                // Show the table in a dialog
                JOptionPane.showMessageDialog(null, scrollPane, "All Placements", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Error displaying placements: " + e.getMessage());
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
            }
        }


}


//package gui;
//import java.util.ArrayList;
//import javax.swing.*;
//import javax.swing.table.DefaultTableModel;
//import java.awt.*;
//import java.math.BigDecimal;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import db.db;
//import java.sql.*;
//
//public class AdminPanel extends JFrame {
//    private Connection connection;
//
//    public AdminPanel() {
//        connection = db.getConnection();
//
//        setTitle("Admin Panel");
//        setSize(400, 300);
//        setLayout(new GridLayout(4, 1));
//
//        JButton manageStudentsButton = new JButton("Manage Students");
//        JButton manageCompaniesButton = new JButton("Manage Companies");
//        JButton manageJobsButton = new JButton("Manage Jobs");
//        JButton managePlacementsButton = new JButton("Manage Placements");
//        
//
//        manageStudentsButton.addActionListener(e -> manageStudents());
//        manageCompaniesButton.addActionListener(e -> manageCompanies());
//        manageJobsButton.addActionListener(e -> manageJobs());
//        managePlacementsButton.addActionListener(e -> managePlacements());
//        
//
//        add(manageStudentsButton);
//        add(manageCompaniesButton);
//        add(manageJobsButton);
//        add(managePlacementsButton);
//
//        setVisible(true);
//    }
//    
//    	private void manageStudents() {
//            String[] options = {"Add", "Update", "Delete", "Search","Display"};
//            int choice = JOptionPane.showOptionDialog(this, "Choose an action", "Manage Students", 
//                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
//
//            switch (choice) {
//                case 0: 
//                    addStudent(); 
//                    break;
//                case 1: 
//                    updateStudent(); 
//                    break;
//                case 2: 
//                    deleteStudent(); 
//                    break;
//                case 3: 
//                    searchStudent(); 
//                    break;
//                case 4: 
//                	displayAllStudents(); 
//                    break;
//                default:
//                    break;
//            }
//        }
//    	
//    	private void displayAllStudents() {
//    	    try {
//    	        String sql = "SELECT * FROM Student";
//    	        PreparedStatement statement = connection.prepareStatement(sql);
//    	        ResultSet rs = statement.executeQuery();
//
//    	        // Define column names for the table
//    	        String[] columnNames = {"Student ID", "First Name", "Last Name", "Reg Number", "Phone Number", 
//    	                                "Date of Birth", "Address", "Email", "Gender", "Course ID", "CGPA", "Mentor ID"};
//
//    	        // Collect data from ResultSet
//    	        ArrayList<Object[]> data = new ArrayList<>();
//    	        while (rs.next()) {
//    	            Object[] row = new Object[12];
//    	            row[0] = rs.getInt("Student_ID");
//    	            row[1] = rs.getString("First_Name");
//    	            row[2] = rs.getString("Last_Name");
//    	            row[3] = rs.getString("Reg_Number");
//    	            row[4] = rs.getString("Phone_Number");
//    	            row[5] = rs.getString("Date_Of_Birth");
//    	            row[6] = rs.getString("Address");
//    	            row[7] = rs.getString("Email");
//    	            row[8] = rs.getString("Gender");
//    	            row[9] = rs.getInt("Course_ID");
//    	            row[10] = rs.getDouble("CGPA");
//    	            row[11] = rs.getInt("Mentor_ID");
//    	            data.add(row);
//    	        }
//
//    	        // Convert the ArrayList into a 2D array
//    	        Object[][] dataArray = new Object[data.size()][12];
//    	        dataArray = data.toArray(dataArray);
//
//    	        // Create a JTable with the data and column names
//    	        JTable table = new JTable(dataArray, columnNames);
//    	        table.setPreferredScrollableViewportSize(new Dimension(800, 400));
//    	        // Place the JTable inside a JScrollPane for better scrolling
//    	        JScrollPane scrollPane = new JScrollPane(table);
//
//    	        // Display the table inside a JOptionPane
//    	        JOptionPane.showMessageDialog(null, scrollPane, "Student Details", JOptionPane.INFORMATION_MESSAGE);
//
//    	    } catch (SQLException e) {
//    	        JOptionPane.showMessageDialog(null, "Error displaying students: " + e.getMessage());
//    	    }
//    	
//    	}
//
//
//        // Add Student
//        private void addStudent() {
//            JTextField firstNameField = new JTextField();
//            JTextField lastNameField = new JTextField();
//            JTextField regNumberField = new JTextField();
//            JTextField phoneNumberField = new JTextField();
//            JTextField dateOfBirthField = new JTextField();
//            JTextField addressField = new JTextField();
//            JTextField emailField = new JTextField();
//            JTextField genderField = new JTextField();
//            JTextField courseIdField = new JTextField();
//            JTextField cgpaField = new JTextField();
//            JTextField mentorIdField = new JTextField();
//
//            Object[] message = {
//                "First Name:", firstNameField,
//                "Last Name:", lastNameField,
//                "Reg Number:", regNumberField,
//                "Phone Number:", phoneNumberField,
//                "Date of Birth (YYYY-MM-DD):", dateOfBirthField,
//                "Address:", addressField,
//                "Email:", emailField,
//                "Gender (M/F):", genderField,
//                "Course ID:", courseIdField,
//                "CGPA:", cgpaField,
//                "Mentor ID:", mentorIdField
//            };
//
//            int option = JOptionPane.showConfirmDialog(null, message, "Enter Student Details", JOptionPane.OK_CANCEL_OPTION);
//
//            if (option == JOptionPane.OK_OPTION) {
//                try {
//                    String sql = "INSERT INTO Student (First_Name, Last_Name, Reg_Number, Phone_Number, Date_Of_Birth, Address, Email, Gender, Course_ID, CGPA, Mentor_ID) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setString(1, firstNameField.getText());
//                    statement.setString(2, lastNameField.getText());
//                    statement.setString(3, regNumberField.getText());
//                    statement.setString(4, phoneNumberField.getText());
//                    statement.setString(5, dateOfBirthField.getText());
//                    statement.setString(6, addressField.getText());
//                    statement.setString(7, emailField.getText());
//                    statement.setString(8, genderField.getText());
//                    statement.setInt(9, Integer.parseInt(courseIdField.getText()));
//                    statement.setDouble(10, Double.parseDouble(cgpaField.getText()));
//                    statement.setInt(11, Integer.parseInt(mentorIdField.getText()));
//                    statement.executeUpdate();
//                    JOptionPane.showMessageDialog(null, "Student added successfully.");
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//             catch (Exception e) {
//                JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//            }
//            }
//        }
//
//        // Update Student
//        private void updateStudent() {
//            String regNumber = JOptionPane.showInputDialog("Enter Registration Number of student to update:");
//            if (regNumber != null && !regNumber.trim().isEmpty()) {
//                try {
//                    String sql = "SELECT * FROM Student WHERE Reg_Number = ?";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setString(1, regNumber);
//                    ResultSet rs = statement.executeQuery();
//
//                    if (rs.next()) {
//                        // Pre-fill fields with existing values
//                        JTextField firstNameField = new JTextField(rs.getString("First_Name"));
//                        JTextField lastNameField = new JTextField(rs.getString("Last_Name"));
//                        JTextField phoneNumberField = new JTextField(rs.getString("Phone_Number"));
//                        JTextField dateOfBirthField = new JTextField(rs.getString("Date_Of_Birth"));
//                        JTextField addressField = new JTextField(rs.getString("Address"));
//                        JTextField emailField = new JTextField(rs.getString("Email"));
//                        JTextField genderField = new JTextField(rs.getString("Gender"));
//                        JTextField courseIdField = new JTextField(String.valueOf(rs.getInt("Course_ID")));
//                        JTextField cgpaField = new JTextField(String.valueOf(rs.getDouble("CGPA")));
//                        JTextField mentorIdField = new JTextField(String.valueOf(rs.getInt("Mentor_ID")));
//
//                        Object[] message = {
//                            "First Name:", firstNameField,
//                            "Last Name:", lastNameField,
//                            "Phone Number:", phoneNumberField,
//                            "Date of Birth (YYYY-MM-DD):", dateOfBirthField,
//                            "Address:", addressField,
//                            "Email:", emailField,
//                            "Gender (M/F):", genderField,
//                            "Course ID:", courseIdField,
//                            "CGPA:", cgpaField,
//                            "Mentor ID:", mentorIdField
//                        };
//
//                        int option = JOptionPane.showConfirmDialog(null, message, "Update Student Details", JOptionPane.OK_CANCEL_OPTION);
//
//                        if (option == JOptionPane.OK_OPTION) {
//                            String updateSql = "UPDATE Student SET First_Name = ?, Last_Name = ?, Phone_Number = ?, Date_Of_Birth = ?, Address = ?, Email = ?, Gender = ?, Course_ID = ?, CGPA = ?, Mentor_ID = ? WHERE Reg_Number = ?";
//                            PreparedStatement updateStmt = connection.prepareStatement(updateSql);
//                            updateStmt.setString(1, firstNameField.getText());
//                            updateStmt.setString(2, lastNameField.getText());
//                            updateStmt.setString(3, phoneNumberField.getText());
//                            updateStmt.setString(4, dateOfBirthField.getText());
//                            updateStmt.setString(5, addressField.getText());
//                            updateStmt.setString(6, emailField.getText());
//                            updateStmt.setString(7, genderField.getText());
//                            updateStmt.setInt(8, Integer.parseInt(courseIdField.getText()));
//                            updateStmt.setDouble(9, Double.parseDouble(cgpaField.getText()));
//                            updateStmt.setInt(10, Integer.parseInt(mentorIdField.getText()));
//                            updateStmt.setString(11, regNumber);
//                            updateStmt.executeUpdate();
//                            JOptionPane.showMessageDialog(null, "Student details updated successfully.");
//                        }
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Student with this Registration Number not found.");
//                    }
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error updating student: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//
//        // Delete Student
//        private void deleteStudent() {
//            String regNumber = JOptionPane.showInputDialog("Enter Registration Number of student to delete:");
//            if (regNumber != null && !regNumber.trim().isEmpty()) {
//                try {
//                    String sql = "DELETE FROM Student WHERE Reg_Number = ?";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setString(1, regNumber);
//                    int rowsAffected = statement.executeUpdate();
//                    if (rowsAffected > 0) {
//                        JOptionPane.showMessageDialog(null, "Student deleted successfully.");
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Student not found.");
//                    }
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error deleting student: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//
//        // Search Student
//        private void searchStudent() {
//            String regNumber = JOptionPane.showInputDialog("Enter Registration Number to search:");
//            if (regNumber != null && !regNumber.trim().isEmpty()) {
//                try {
//                    String sql = "SELECT * FROM Student WHERE Reg_Number = ?";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setString(1, regNumber);
//                    ResultSet rs = statement.executeQuery();
//                    if (rs.next()) {
//                        String studentInfo = "First Name: " + rs.getString("First_Name") +
//                                "\nLast Name: " + rs.getString("Last_Name") +
//                                "\nPhone: " + rs.getString("Phone_Number") +
//                                "\nDOB: " + rs.getString("Date_Of_Birth") +
//                                "\nAddress: " + rs.getString("Address") +
//                                "\nEmail: " + rs.getString("Email") +
//                                "\nGender: " + rs.getString("Gender") +
//                                "\nCourse ID: " + rs.getInt("Course_ID") +
//                                "\nCGPA: " + rs.getDouble("CGPA") +
//                                "\nMentor ID: " + rs.getInt("Mentor_ID");
//
//                        JOptionPane.showMessageDialog(null, studentInfo);
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Student not found.");
//                    }
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error searching student: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        
//
//        // Placeholder for other functions
//
//    }
//        
////     // Display All Companies
//
//        private void manageCompanies() {
//            String[] options = {"Add", "Update", "Delete", "Search", "Display All"};
//            int choice = JOptionPane.showOptionDialog(this, "Choose an action", "Manage Companies", 
//                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
//
//            switch (choice) {
//                case 0: 
//                    addCompany(); 
//                    break;
//                case 1: 
//                    updateCompany(); 
//                    break;
//                case 2: 
//                    deleteCompany(); 
//                    break;
//                case 3: 
//                    searchCompany(); 
//                    break;
//                case 4: 
//                    displayAllCompanies(); 
//                    break;
//                default:
//                    break;
//            }
//        }
//
//       
//     // Add Company
//        private void addCompany() {
//            JTextField companyIdField = new JTextField();  // New field for Company_ID
//            JTextField companyNameField = new JTextField();
//            JTextField locationField = new JTextField();
//            JTextField industryTypeField = new JTextField();
//            JTextField contactField = new JTextField();
//            JTextField emailField = new JTextField();
//
//            Object[] message = {
//                "Company ID (Enter unique ID):", companyIdField,
//                "Company Name:", companyNameField,
//                "Location:", locationField,
//                "Industry Type:", industryTypeField,
//                "Contact:", contactField,
//                "Email:", emailField
//            };
//
//            int option = JOptionPane.showConfirmDialog(null, message, "Enter Company Details", JOptionPane.OK_CANCEL_OPTION);
//
//            if (option == JOptionPane.OK_OPTION) {
//                try {
//                    // Check if the Company_ID already exists
//                    String checkSql = "SELECT COUNT(*) FROM Company WHERE Company_ID = ?";
//                    PreparedStatement checkStmt = connection.prepareStatement(checkSql);
//                    checkStmt.setInt(1, Integer.parseInt(companyIdField.getText()));
//                    ResultSet rs = checkStmt.executeQuery();
//                    rs.next();
//                    if (rs.getInt(1) > 0) {
//                        JOptionPane.showMessageDialog(null, "Company ID already exists. Please enter a unique ID.");
//                        return; // Exit the method if the ID is not unique
//                    }
//
//                    // Proceed to insert the new company
//                    String sql = "INSERT INTO Company (Company_ID, Company_Name, Location, Industry_Type, Contact, Email) VALUES (?, ?, ?, ?, ?, ?)";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setInt(1, Integer.parseInt(companyIdField.getText())); // Set the Company_ID manually
//                    statement.setString(2, companyNameField.getText());
//                    statement.setString(3, locationField.getText());
//                    statement.setString(4, industryTypeField.getText());
//                    statement.setString(5, contactField.getText());
//                    statement.setString(6, emailField.getText());
//                    statement.executeUpdate();
//
//                    JOptionPane.showMessageDialog(null, "Company added successfully.");
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error adding company: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//
//
//        // Update Company
//        private void updateCompany() {
//            String companyId = JOptionPane.showInputDialog("Enter Company ID to update:");
//            if (companyId != null && !companyId.trim().isEmpty()) {
//                try {
//                    String sql = "SELECT * FROM Company WHERE Company_ID = ?";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setString(1, companyId);
//                    ResultSet rs = statement.executeQuery();
//
//                    if (rs.next()) {
//                        // Pre-fill fields with existing values
//                        JTextField companyNameField = new JTextField(rs.getString("Company_Name"));
//                        JTextField locationField = new JTextField(rs.getString("Location"));
//                        JTextField industryTypeField = new JTextField(rs.getString("Industry_Type"));
//                        JTextField contactField = new JTextField(rs.getString("Contact"));
//                        JTextField emailField = new JTextField(rs.getString("Email"));
//
//                        Object[] message = {
//                            "Company Name:", companyNameField,
//                            "Location:", locationField,
//                            "Industry Type:", industryTypeField,
//                            "Contact:", contactField,
//                            "Email:", emailField
//                        };
//
//                        int option = JOptionPane.showConfirmDialog(null, message, "Update Company Details", JOptionPane.OK_CANCEL_OPTION);
//
//                        if (option == JOptionPane.OK_OPTION) {
//                            String updateSql = "UPDATE Company SET Company_Name = ?, Location = ?, Industry_Type = ?, Contact = ?, Email = ? WHERE Company_ID = ?";
//                            PreparedStatement updateStmt = connection.prepareStatement(updateSql);
//                            updateStmt.setString(1, companyNameField.getText());
//                            updateStmt.setString(2, locationField.getText());
//                            updateStmt.setString(3, industryTypeField.getText());
//                            updateStmt.setString(4, contactField.getText());
//                            updateStmt.setString(5, emailField.getText());
//                            updateStmt.setInt(6, Integer.parseInt(companyId));
//                            updateStmt.executeUpdate();
//                            JOptionPane.showMessageDialog(null, "Company details updated successfully.");
//                        }
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Company with this ID not found.");
//                    }
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error updating company: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//
//        // Delete Company
//        private void deleteCompany() {
//            String companyId = JOptionPane.showInputDialog("Enter Company ID to delete:");
//            if (companyId != null && !companyId.trim().isEmpty()) {
//                try {
//                    String sql = "DELETE FROM Company WHERE Company_ID = ?";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setString(1, companyId);
//                    int rowsAffected = statement.executeUpdate();
//                    if (rowsAffected > 0) {
//                        JOptionPane.showMessageDialog(null, "Company deleted successfully.");
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Company not found.");
//                    }
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error deleting company: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//
//        // Search Company
//        private void searchCompany() {
//            String companyId = JOptionPane.showInputDialog("Enter Company ID to search:");
//            if (companyId != null && !companyId.trim().isEmpty()) {
//                try {
//                    String sql = "SELECT * FROM Company WHERE Company_ID = ?";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setString(1, companyId);
//                    ResultSet rs = statement.executeQuery();
//                    if (rs.next()) {
//                        String companyInfo = "Company Name: " + rs.getString("Company_Name") +
//                                "\nLocation: " + rs.getString("Location") +
//                                "\nIndustry Type: " + rs.getString("Industry_Type") +
//                                "\nContact: " + rs.getString("Contact") +
//                                "\nEmail: " + rs.getString("Email");
//
//                        JOptionPane.showMessageDialog(null, companyInfo);
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Company not found.");
//                    }
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error searching company: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//
//        // Display All Companies
//        private void displayAllCompanies() {
//            try {
//                String sql = "SELECT * FROM Company";
//                PreparedStatement statement = connection.prepareStatement(sql);
//                ResultSet rs = statement.executeQuery();
//
//                // Create column names for the table
//                String[] columnNames = {"Company ID", "Company Name", "Location", "Industry Type", "Contact", "Email"};
//
//                // Collect data from ResultSet
//                ArrayList<Object[]> data = new ArrayList<>();
//                while (rs.next()) {
//                    Object[] row = new Object[6];
//                    row[0] = rs.getInt("Company_ID");
//                    row[1] = rs.getString("Company_Name");
//                    row[2] = rs.getString("Location");
//                    row[3] = rs.getString("Industry_Type");
//                    row[4] = rs.getString("Contact");
//                    row[5] = rs.getString("Email");
//                    data.add(row);
//                }
//
//                // Convert the ArrayList into a 2D array
//                Object[][] dataArray = new Object[data.size()][6];
//                dataArray = data.toArray(dataArray);
//
//                // Create a JTable with the data and column names
//                JTable table = new JTable(dataArray, columnNames);
//
//                // Place the JTable inside a JScrollPane for better scrolling
//                JScrollPane scrollPane = new JScrollPane(table);
//
//                // Display the table inside a JOptionPane
//                JOptionPane.showMessageDialog(null, scrollPane, "Company Details", JOptionPane.INFORMATION_MESSAGE);
//
//            } catch (SQLException e) {
//                JOptionPane.showMessageDialog(null, "Error displaying companies: " + e.getMessage());
//            }
//            catch (Exception e) {
//                JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//            }
//        }
//
//        
//        private void manageJobs() {
//            String[] options = {"Add", "Update", "Delete", "Search", "Display"};
//            int choice = JOptionPane.showOptionDialog(this, "Choose an action", "Manage Jobs", 
//                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
//
//            switch (choice) {
//                case 0: 
//                    addJob(); 
//                    break;
//                case 1: 
//                    updateJob(); 
//                    break;
//                case 2: 
//                    deleteJob(); 
//                    break;
//                case 3: 
//                    searchJob(); 
//                    break;
//                case 4: 
//                    displayAllJobs(); 
//                    break;
//                default:
//                    break;
//            }
//        }
//        private void addJob() {
//            JTextField jobIDField = new JTextField();
//            JTextField companyIDField = new JTextField();
//            JTextField positionField = new JTextField();
//            JTextField eligibleBranchField = new JTextField();
//            JTextField locationField = new JTextField();
//            JTextField jobTypeField = new JTextField();
//            JTextField cgpaRequiredField = new JTextField();
//
//            Object[] message = {
//                "Job ID:", jobIDField,
//                "Company ID:", companyIDField,
//                "Position:", positionField,
//                "Eligible Branch:", eligibleBranchField,
//                "Location:", locationField,
//                "Job Type:", jobTypeField,
//                "CGPA Required:", cgpaRequiredField
//            };
//
//            int option = JOptionPane.showConfirmDialog(null, message, "Enter Job Details", JOptionPane.OK_CANCEL_OPTION);
//
//            if (option == JOptionPane.OK_OPTION) {
//                try {
//                    String sql = "INSERT INTO jobs (Job_ID, Company_ID, Position, Eligible_Branch, Location, Job_Type, CGPA_Required) VALUES (?, ?, ?, ?, ?, ?, ?)";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setInt(1, Integer.parseInt(jobIDField.getText()));
//                    statement.setInt(2, Integer.parseInt(companyIDField.getText()));
//                    statement.setString(3, positionField.getText());
//                    statement.setString(4, eligibleBranchField.getText());
//                    statement.setString(5, locationField.getText());
//                    statement.setString(6, jobTypeField.getText());
//                    statement.setBigDecimal(7, new BigDecimal(cgpaRequiredField.getText()));
//                    statement.executeUpdate();
//                    JOptionPane.showMessageDialog(null, "Job added successfully.");
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error adding job: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//        private void updateJob() {
//            String jobID = JOptionPane.showInputDialog("Enter Job ID to update:");
//            if (jobID != null && !jobID.trim().isEmpty()) {
//                try {
//                    String sql = "SELECT * FROM jobs WHERE Job_ID = ?";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setInt(1, Integer.parseInt(jobID));
//                    ResultSet rs = statement.executeQuery();
//
//                    if (rs.next()) {
//                        JTextField companyIDField = new JTextField(String.valueOf(rs.getInt("Company_ID")));
//                        JTextField positionField = new JTextField(rs.getString("Position"));
//                        JTextField eligibleBranchField = new JTextField(rs.getString("Eligible_Branch"));
//                        JTextField locationField = new JTextField(rs.getString("Location"));
//                        JTextField jobTypeField = new JTextField(rs.getString("Job_Type"));
//                        JTextField cgpaRequiredField = new JTextField(String.valueOf(rs.getBigDecimal("CGPA_Required")));
//
//                        Object[] message = {
//                            "Company ID:", companyIDField,
//                            "Position:", positionField,
//                            "Eligible Branch:", eligibleBranchField,
//                            "Location:", locationField,
//                            "Job Type:", jobTypeField,
//                            "CGPA Required:", cgpaRequiredField
//                        };
//
//                        int option = JOptionPane.showConfirmDialog(null, message, "Update Job Details", JOptionPane.OK_CANCEL_OPTION);
//
//                        if (option == JOptionPane.OK_OPTION) {
//                            String updateSql = "UPDATE jobs SET Company_ID = ?, Position = ?, Eligible_Branch = ?, Location = ?, Job_Type = ?, CGPA_Required = ? WHERE Job_ID = ?";
//                            PreparedStatement updateStmt = connection.prepareStatement(updateSql);
//                            updateStmt.setInt(1, Integer.parseInt(companyIDField.getText()));
//                            updateStmt.setString(2, positionField.getText());
//                            updateStmt.setString(3, eligibleBranchField.getText());
//                            updateStmt.setString(4, locationField.getText());
//                            updateStmt.setString(5, jobTypeField.getText());
//                            updateStmt.setBigDecimal(6, new BigDecimal(cgpaRequiredField.getText()));
//                            updateStmt.setInt(7, Integer.parseInt(jobID));
//                            updateStmt.executeUpdate();
//                            JOptionPane.showMessageDialog(null, "Job details updated successfully.");
//                        }
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Job with this ID not found.");
//                    }
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error updating job: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//        private void deleteJob() {
//            String jobID = JOptionPane.showInputDialog("Enter Job ID to delete:");
//            if (jobID != null && !jobID.trim().isEmpty()) {
//                try {
//                    String sql = "DELETE FROM jobs WHERE Job_ID = ?";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setInt(1, Integer.parseInt(jobID));
//                    int rowsAffected = statement.executeUpdate();
//                    if (rowsAffected > 0) {
//                        JOptionPane.showMessageDialog(null, "Job deleted successfully.");
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Job not found.");
//                    }
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error deleting job: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//        private void searchJob() {
//            String jobID = JOptionPane.showInputDialog("Enter Job ID to search:");
//            if (jobID != null && !jobID.trim().isEmpty()) {
//                try {
//                    String sql = "SELECT * FROM jobs WHERE Job_ID = ?";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setInt(1, Integer.parseInt(jobID));
//                    ResultSet rs = statement.executeQuery();
//                    if (rs.next()) {
//                        String jobInfo = "Company ID: " + rs.getInt("Company_ID") +
//                                "\nPosition: " + rs.getString("Position") +
//                                "\nEligible Branch: " + rs.getString("Eligible_Branch") +
//                                "\nLocation: " + rs.getString("Location") +
//                                "\nJob Type: " + rs.getString("Job_Type") +
//                                "\nCGPA Required: " + rs.getBigDecimal("CGPA_Required");
//
//                        JOptionPane.showMessageDialog(null, jobInfo);
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Job not found.");
//                    }
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error searching job: " + e.getMessage());
//                }
//            }
//        }
//        private void displayAllJobs() {
//            try {
//                String sql = "SELECT * FROM jobs";
//                PreparedStatement statement = connection.prepareStatement(sql);
//                ResultSet rs = statement.executeQuery();
//
//                String[] columnNames = {"Job ID", "Company ID", "Position", "Eligible Branch", "Location", "Job Type", "CGPA Required"};
//                ArrayList<Object[]> data = new ArrayList<>();
//                while (rs.next()) {
//                    Object[] row = new Object[7];
//                    row[0] = rs.getInt("Job_ID");
//                    row[1] = rs.getInt("Company_ID");
//                    row[2] = rs.getString("Position");
//                    row[3] = rs.getString("Eligible_Branch");
//                    row[4] = rs.getString("Location");
//                    row[5] = rs.getString("Job_Type");
//                    row[6] = rs.getBigDecimal("CGPA_Required");
//                    data.add(row);
//                }
//
//                Object[][] dataArray = new Object[data.size()][7];
//                dataArray = data.toArray(dataArray);
//
//                JTable table = new JTable(dataArray, columnNames);
//                table.setPreferredScrollableViewportSize(new Dimension(800, 400));
//                JScrollPane scrollPane = new JScrollPane(table);
//
//                JDialog dialog = new JDialog();
//                dialog.setTitle("Job Details");
//                dialog.getContentPane().add(scrollPane);
//                dialog.setSize(900, 500);
//                dialog.setLocationRelativeTo(null);
//                dialog.setVisible(true);
//
//            } catch (SQLException e) {
//                JOptionPane.showMessageDialog(null, "Error displaying jobs: " + e.getMessage());
//            }
//            catch (Exception e) {
//                JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//            }
//        }
//
//
//        private void managePlacements() {
//            String[] options = {"Add", "Update", "Delete", "Search", "Display"};
//            int choice = JOptionPane.showOptionDialog(this, "Choose an action", "Manage Placements", 
//                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
//
//            switch (choice) {
//                case 0: 
//                    addPlacement(); 
//                    break;
//                case 1: 
//                    updatePlacement(); 
//                    break;
//                case 2: 
//                    deletePlacement(); 
//                    break;
//                case 3: 
//                    searchPlacement(); 
//                    break;
//                case 4: 
//                    displayPlacements(); 
//                    break;
//                default:
//                    break;
//            }
//        }
//
//        // Add Placement
//        private void addPlacement() {
//            JTextField studentIdField = new JTextField();
//            JTextField companyIdField = new JTextField();
//            JTextField placementDateField = new JTextField();
//            JTextField bondField = new JTextField();
//            JTextField packageField = new JTextField();
//
//            Object[] message = {
//                "Student ID:", studentIdField,
//                "Company ID:", companyIdField,
//                "Placement Date (YYYY-MM-DD):", placementDateField,
//                "Bond Amount:", bondField,
//                "Package:", packageField
//            };
//
//            int option = JOptionPane.showConfirmDialog(null, message, "Enter Placement Details", JOptionPane.OK_CANCEL_OPTION);
//
//            if (option == JOptionPane.OK_OPTION) {
//                try {
//                    if (studentIdField.getText().trim().isEmpty() || companyIdField.getText().trim().isEmpty() ||
//                        placementDateField.getText().trim().isEmpty() || bondField.getText().trim().isEmpty() || 
//                        packageField.getText().trim().isEmpty()) {
//                        JOptionPane.showMessageDialog(null, "Error: All fields must be filled out.");
//                        return;
//                    }
//
//                    String sql = "INSERT INTO placed (Student_ID, Company_ID, Placement_Date, Bond, Package) VALUES (?, ?, ?, ?, ?)";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setInt(1, Integer.parseInt(studentIdField.getText()));
//                    statement.setInt(2, Integer.parseInt(companyIdField.getText()));
//                    statement.setDate(3, Date.valueOf(placementDateField.getText()));
//                    statement.setDouble(4, Double.parseDouble(bondField.getText()));
//                    statement.setDouble(5, Double.parseDouble(packageField.getText()));
//                    statement.executeUpdate();
//                    JOptionPane.showMessageDialog(null, "Placement added successfully.");
//                } catch (SQLException | IllegalArgumentException e) {
//                    JOptionPane.showMessageDialog(null, "Error adding placement: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//
//        // Update Placement
//        private void updatePlacement() {
//            String studentId = JOptionPane.showInputDialog("Enter Student ID to update placement:");
//            if (studentId != null && !studentId.trim().isEmpty()) {
//                try {
//                    String sql = "SELECT * FROM placed WHERE Student_ID = ?";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setString(1, studentId);
//                    ResultSet rs = statement.executeQuery();
//
//                    if (rs.next()) {
//                        JTextField companyIdField = new JTextField(String.valueOf(rs.getInt("Company_ID")));
//                        JTextField placementDateField = new JTextField(rs.getString("Placement_Date"));
//                        JTextField bondField = new JTextField(String.valueOf(rs.getDouble("Bond")));
//                        JTextField packageField = new JTextField(String.valueOf(rs.getDouble("Package")));
//
//                        Object[] message = {
//                            "Company ID:", companyIdField,
//                            "Placement Date (YYYY-MM-DD):", placementDateField,
//                            "Bond Amount:", bondField,
//                            "Package:", packageField
//                        };
//
//                        int option = JOptionPane.showConfirmDialog(null, message, "Update Placement Details", JOptionPane.OK_CANCEL_OPTION);
//
//                        if (option == JOptionPane.OK_OPTION) {
//                            if (companyIdField.getText().trim().isEmpty() || placementDateField.getText().trim().isEmpty() ||
//                                bondField.getText().trim().isEmpty() || packageField.getText().trim().isEmpty()) {
//                                JOptionPane.showMessageDialog(null, "Error: All fields must be filled out.");
//                                return;
//                            }
//
//                            String updateSql = "UPDATE placed SET Company_ID = ?, Placement_Date = ?, Bond = ?, Package = ? WHERE Student_ID = ?";
//                            PreparedStatement updateStmt = connection.prepareStatement(updateSql);
//                            updateStmt.setInt(1, Integer.parseInt(companyIdField.getText()));
//                            updateStmt.setDate(2, Date.valueOf(placementDateField.getText()));
//                            updateStmt.setDouble(3, Double.parseDouble(bondField.getText()));
//                            updateStmt.setDouble(4, Double.parseDouble(packageField.getText()));
//                            updateStmt.setInt(5, Integer.parseInt(studentId));
//                            updateStmt.executeUpdate();
//                            JOptionPane.showMessageDialog(null, "Placement details updated successfully.");
//                        }
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Placement for this student not found.");
//                    }
//                } catch (SQLException | IllegalArgumentException e) {
//                    JOptionPane.showMessageDialog(null, "Error updating placement: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//
//        // Delete Placement
//        private void deletePlacement() {
//            String studentId = JOptionPane.showInputDialog("Enter Student ID to delete placement:");
//            if (studentId != null && !studentId.trim().isEmpty()) {
//                try {
//                    String sql = "DELETE FROM placed WHERE Student_ID = ?";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setString(1, studentId);
//                    int rowsAffected = statement.executeUpdate();
//                    if (rowsAffected > 0) {
//                        JOptionPane.showMessageDialog(null, "Placement deleted successfully.");
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Placement not found.");
//                    }
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error deleting placement: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//
//        // Search Placement
//        private void searchPlacement() {
//            String studentId = JOptionPane.showInputDialog("Enter Student ID to search placement:");
//            if (studentId != null && !studentId.trim().isEmpty()) {
//                try {
//                    String sql = "SELECT * FROM placed WHERE Student_ID = ?";
//                    PreparedStatement statement = connection.prepareStatement(sql);
//                    statement.setString(1, studentId);
//                    ResultSet rs = statement.executeQuery();
//                    if (rs.next()) {
//                        String placementInfo = "Student ID: " + rs.getInt("Student_ID") +
//                                               "\nCompany ID: " + rs.getInt("Company_ID") +
//                                               "\nPlacement Date: " + rs.getDate("Placement_Date") +
//                                               "\nBond Amount: " + rs.getDouble("Bond") +
//                                               "\nPackage: " + rs.getDouble("Package");
//
//                        JOptionPane.showMessageDialog(null, placementInfo);
//                    } else {
//                        JOptionPane.showMessageDialog(null, "Placement not found.");
//                    }
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "Error searching placement: " + e.getMessage());
//                }
//                catch (Exception e) {
//                    JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//                }
//            }
//        }
//
//     // Display all Placements in a JTable using ArrayList
//        private void displayPlacements() {
//            try {
//                String sql = "SELECT * FROM placed";
//                Statement statement = connection.createStatement();
//                ResultSet rs = statement.executeQuery(sql);
//
//                // Define column names for the table
//                String[] columnNames = {"Student ID", "Company ID", "Placement Date", "Bond", "Package"};
//
//                // Create an ArrayList to hold the rows of the table
//                ArrayList<Object[]> data = new ArrayList<>();
//
//                // Process the result set and fill the ArrayList with rows
//                while (rs.next()) {
//                    Object[] row = new Object[5];
//                    row[0] = rs.getInt("Student_ID");
//                    row[1] = rs.getInt("Company_ID");
//                    row[2] = rs.getDate("Placement_Date");
//                    row[3] = rs.getDouble("Bond");
//                    row[4] = rs.getDouble("Package");
//                    data.add(row);
//                }
//
//                // Create a JTable with the data and column names
//                Object[][] tableData = new Object[data.size()][5];
//                for (int i = 0; i < data.size(); i++) {
//                    tableData[i] = data.get(i);
//                }
//
//                JTable table = new JTable(tableData, columnNames);
//
//                // Make the table scrollable
//                JScrollPane scrollPane = new JScrollPane(table);
//                table.setFillsViewportHeight(true);
//
//                // Show the table in a dialog
//                JOptionPane.showMessageDialog(null, scrollPane, "All Placements", JOptionPane.INFORMATION_MESSAGE);
//                
//            } catch (SQLException e) {
//                JOptionPane.showMessageDialog(null, "Error displaying placements: " + e.getMessage());
//            }
//            catch (Exception e) {
//                JOptionPane.showMessageDialog(null, "Error adding student: " + e.getMessage());
//            }
//        }
//
//}
