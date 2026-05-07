package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

import db.db;

public class StudentPanel extends JFrame {
	private Connection connection;
	private JTextField studentIdField;
	private JPasswordField passwordField;
	private String studentId; // Student ID for logged-in student
	
	// Constructor to set up the Student Panel layout
	public StudentPanel() {
		// Set up the panel layout
		setTitle("Student Login");
		setSize(400, 300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		
		// Initialize database connection
		connection = db.getConnection(); // Ensure your DB connection is set up properly.
		
		// Create UI components
		JPanel loginPanel = new JPanel(new GridLayout(3, 2));
		JLabel studentIdLabel = new JLabel("Student ID:");
		studentIdField = new JTextField(20);
		
		JLabel passwordLabel = new JLabel("Password:");
		passwordField = new JPasswordField(20);
		
		JButton loginButton = new JButton("Login");
		JButton cancelButton = new JButton("Cancel");
		
		// Add action listeners to buttons
		loginButton.addActionListener(e -> login());
		cancelButton.addActionListener(e -> clearFields());
		
		// Add components to login panel
		loginPanel.add(studentIdLabel);
		loginPanel.add(studentIdField);
		loginPanel.add(passwordLabel);
		loginPanel.add(passwordField);
		loginPanel.add(loginButton);
		loginPanel.add(cancelButton);
		
		// Add the login panel to the main panel
		add(loginPanel, BorderLayout.CENTER);
		
		setVisible(true);
	}
	
	// Student login functionality
	private void login() {
		studentId = studentIdField.getText();
		String password = new String(passwordField.getPassword());
		
		if (studentId.isEmpty() || password.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please enter both Student ID and Password.");
			return;
		}
		
		// Check credentials in the database
		try {
			String sql = "SELECT * FROM Student WHERE Student_ID = ? AND Password = ?";
			PreparedStatement statement = connection.prepareStatement(sql);
			statement.setString(1, studentId);
			statement.setString(2, password);
			
			ResultSet resultSet = statement.executeQuery();
			if (resultSet.next()) {
				// Student login successful
				JOptionPane.showMessageDialog(this, "Login successful!");
				dispose();  // Close the login frame
				showStudentDashboard(); // Proceed to student dashboard (or next screen)
			} else {
				// Incorrect credentials
				JOptionPane.showMessageDialog(this, "Invalid Student ID or Password.");
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(this, "Error while verifying credentials.");
			e.printStackTrace();
		}
	}
	
	// Clear the input fields
	private void clearFields() {
		studentIdField.setText("");
		passwordField.setText("");
	}

	//private Connection connection;
        


	public void showStudentDashboard() {
		// Set up the window for StudentPanel
		setTitle("Student Panel");
		setSize(400, 300);
		setLayout(new GridLayout(5, 1, 10, 10));
		//setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		connection = db.getConnection();

		// Create buttons for options
		JButton viewJobsButton = new JButton("View Jobs");
		JButton viewJobsDeadlineButton = new JButton("View Jobs deadline");
		JButton applyForJobButton = new JButton("Apply for Job");
		JButton viewPlacementStatusButton = new JButton("View Placement Status");
		JButton viewCompaniesButton = new JButton("View Companies");
		JButton viewCompanyJobsButton = new JButton("View Jobs by Company");

		// Attach action listeners with a switch-case method
		viewJobsButton.addActionListener(e -> handleStudentOption(1));
		viewJobsDeadlineButton.addActionListener(e -> handleStudentOption(2));
		applyForJobButton.addActionListener(e -> handleStudentOption(3));
		viewPlacementStatusButton.addActionListener(e -> handleStudentOption(4));
		viewCompaniesButton.addActionListener(e -> handleStudentOption(5));
		viewCompanyJobsButton.addActionListener(e -> handleStudentOption(6));

		// Add buttons to the frame
		add(viewJobsButton);
		add(viewJobsDeadlineButton);
		add(applyForJobButton);
		add(viewPlacementStatusButton);
		add(viewCompaniesButton);
		add(viewCompanyJobsButton);

		setVisible(true);
	}


	// Switch-case handler for student options
	private void handleStudentOption(int option) {
		switch (option) {
		case 1:
			viewJobs();
			break;

		case 2:
			viewJobApplicationTimeline();
			break;

		case 3:
			applyForJob();
			break;
		case 4:
			viewPlacementStatus();
			break;
		case 5:
			viewCompanies();
			break;
		case 6:
			viewJobsByCompany();
			break;

		default:
			JOptionPane.showMessageDialog(this, "Invalid Option");
			break;
		}
	}



	private void viewJobs() {
		try {
			String sql = "SELECT j.Job_ID, j.Company_ID, j.Position, j.Eligible_Branch, j.Location, j.Job_Type, j.CGPA_Required, "
					+ "c.Company_Name, c.Location AS Company_Location, c.Industry_Type " + "FROM Jobs j "
					+ "JOIN Company c ON j.Company_ID = c.Company_ID";
			PreparedStatement statement = connection.prepareStatement(sql);
			ResultSet resultSet = statement.executeQuery();

			// Column names for the table
			String[] columnNames = { "Job ID", "Company ID", "Position", "Eligible Branch", "Location", "Job Type",
					"CGPA Required", "Company Name", "Company Location", "Industry" };

			// Create a DefaultTableModel to hold the job data
			DefaultTableModel model = new DefaultTableModel(columnNames, 0);

			// Loop through the result set and add data to the table model
			while (resultSet.next()) {
				Object[] row = new Object[columnNames.length];
				row[0] = resultSet.getInt("Job_ID");
				row[1] = resultSet.getInt("Company_ID");
				row[2] = resultSet.getString("Position");
				row[3] = resultSet.getString("Eligible_Branch");
				row[4] = resultSet.getString("Location");
				row[5] = resultSet.getString("Job_Type");
				row[6] = resultSet.getDouble("CGPA_Required");
				row[7] = resultSet.getString("Company_Name");
				row[8] = resultSet.getString("Company_Location");
				row[9] = resultSet.getString("Industry_Type");

				model.addRow(row);
			}

			// Create the table with the data model
			JTable table = new JTable(model);
			table.setFillsViewportHeight(true); // Make the table fill the available space in the viewport
			JScrollPane scrollPane = new JScrollPane(table);
			scrollPane.setPreferredSize(new Dimension(800, 400)); // Set preferred size for the scrollable area

			// Display the table inside a dialog
			JOptionPane.showMessageDialog(this, scrollPane, "Available Jobs", JOptionPane.INFORMATION_MESSAGE);

		} catch (SQLException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Error retrieving job and company details.");
		}
	}
	
	private void viewCompanies() {
	    try {
	        String sql = "SELECT Company_ID, Company_Name, Location, Industry_Type FROM Company";
	        PreparedStatement statement = connection.prepareStatement(sql);
	        ResultSet resultSet = statement.executeQuery();

	        // Create a DefaultTableModel to hold the data
	        DefaultTableModel tableModel = new DefaultTableModel();
	        tableModel.addColumn("Company ID");
	        tableModel.addColumn("Company Name");
	        tableModel.addColumn("Location");
	        tableModel.addColumn("Industry");

	        // Loop through the result set and populate the table model
	        while (resultSet.next()) {
	            Object[] row = new Object[4];
	            row[0] = resultSet.getInt("Company_ID");
	            row[1] = resultSet.getString("Company_Name");
	            row[2] = resultSet.getString("Location");
	            row[3] = resultSet.getString("Industry_Type");
	            tableModel.addRow(row);
	        }

	        // Create the JTable with the model
	        JTable table = new JTable(tableModel);
	        table.setFillsViewportHeight(true); // Ensures the table takes up the entire height of the viewport

	        // Create a JScrollPane to enable scrolling
	        JScrollPane scrollPane = new JScrollPane(table);
	        scrollPane.setPreferredSize(new Dimension(600, 400));

	        // Display the JTable in a message dialog
	        JOptionPane.showMessageDialog(this, scrollPane, "List of Companies", JOptionPane.INFORMATION_MESSAGE);

	    } catch (Exception e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(this, "Error retrieving company list.");
	    }
	}



	// View jobs by specific company ID
	private void viewJobsByCompany() {
	    String companyIdStr = JOptionPane.showInputDialog(this, "Enter the Company ID:");

	    if (companyIdStr != null && !companyIdStr.trim().isEmpty()) {
	        try {
	            int companyId = Integer.parseInt(companyIdStr);

	            String sql = "SELECT Job_ID, Position, Eligible_Branch, Location, Job_Type, CGPA_Required FROM Jobs WHERE Company_ID = ?";
	            PreparedStatement statement = connection.prepareStatement(sql);
	            statement.setInt(1, companyId);
	            ResultSet resultSet = statement.executeQuery();

	            // Create a DefaultTableModel to hold the data
	            DefaultTableModel tableModel = new DefaultTableModel();
	            tableModel.addColumn("Job ID");
	            tableModel.addColumn("Position");
	            tableModel.addColumn("Eligible Branch");
	            tableModel.addColumn("Location");
	            tableModel.addColumn("Job Type");
	            tableModel.addColumn("CGPA Required");

	            // Loop through the result set and populate the table model
	            while (resultSet.next()) {
	                Object[] row = new Object[6];
	                row[0] = resultSet.getInt("Job_ID");
	                row[1] = resultSet.getString("Position");
	                row[2] = resultSet.getString("Eligible_Branch");
	                row[3] = resultSet.getString("Location");
	                row[4] = resultSet.getString("Job_Type");
	                row[5] = resultSet.getDouble("CGPA_Required");
	                tableModel.addRow(row);
	            }

	            // Create the JTable with the model
	            JTable table = new JTable(tableModel);
	            table.setFillsViewportHeight(true); // Ensures the table takes up the entire height of the viewport

	            // Create a JScrollPane to enable scrolling
	            JScrollPane scrollPane = new JScrollPane(table);
	            scrollPane.setPreferredSize(new Dimension(600, 400));

	            // Display the JTable in a message dialog
	            JOptionPane.showMessageDialog(this, scrollPane, "Jobs by Company", JOptionPane.INFORMATION_MESSAGE);

	        } catch (Exception e) {
	            e.printStackTrace();
	            JOptionPane.showMessageDialog(this, "Error retrieving jobs for the specified company.");
	        }
	    } else {
	        JOptionPane.showMessageDialog(this, "Please enter a valid Company ID.");
	    }
	}

    
//	private void applyForJob() {
//		String studentIdStr = JOptionPane.showInputDialog(this, "Enter your Student ID:");
//		String jobIdStr = JOptionPane.showInputDialog(this, "Enter the Job ID you want to apply for:");
//
//		if (studentIdStr != null && jobIdStr != null && !studentIdStr.trim().isEmpty() && !jobIdStr.trim().isEmpty()) {
//			try {
//				int studentId = Integer.parseInt(studentIdStr); // Convert the entered Student ID
//				int jobId = Integer.parseInt(jobIdStr); // Convert the entered Job ID
//
//				// Retrieve the application deadline from the Notice table for the selected job
//				String sql = "SELECT Deadline_Date FROM Notice WHERE Job_ID = ?";
//				PreparedStatement statement = connection.prepareStatement(sql);
//				statement.setInt(1, jobId);
//				ResultSet resultSet = statement.executeQuery();
//
//				if (resultSet.next()) {
//					Date deadlineDate = resultSet.getDate("Deadline_Date");
//
//					// Get the current date
//					Date currentDate = new Date(System.currentTimeMillis());
//
//					// Check if the current date is within the deadline
//					if (currentDate.before(deadlineDate) || currentDate.equals(deadlineDate)) {
//						// Proceed with the job application for the student
//						String insertSql = "INSERT INTO Statistics (Student_ID, Job_ID, Application_status) VALUES (?, ?, default)";
//						PreparedStatement insertStatement = connection.prepareStatement(insertSql);
//						insertStatement.setInt(1, studentId); // Use Student_ID
//						insertStatement.setInt(2, jobId);
//
//						int rowsInserted = insertStatement.executeUpdate();
//						if (rowsInserted > 0) {
//							JOptionPane.showMessageDialog(this, "Successfully applied for the job.");
//						} else {
//							JOptionPane.showMessageDialog(this, "Job application failed.");
//						}
//					} else {
//						JOptionPane.showMessageDialog(this, "The application deadline has passed for this job.");
//					}
//				} else {
//					JOptionPane.showMessageDialog(this, "No job found with the provided Job ID.");
//				}
//			} catch (Exception e) {
//				e.printStackTrace();
//				JOptionPane.showMessageDialog(this, "Error applying for job.");
//			}
//		} else {
//			JOptionPane.showMessageDialog(this, "Please enter a valid Student ID and Job ID.");
//		}
//	}

	private void applyForJob() {
	    String studentIdStr = JOptionPane.showInputDialog(this, "Enter your Student ID:");
	    String jobIdStr = JOptionPane.showInputDialog(this, "Enter the Job ID you want to apply for:");

	    if (studentIdStr != null && jobIdStr != null && !studentIdStr.trim().isEmpty() && !jobIdStr.trim().isEmpty()) {
	        try {
	            int studentId = Integer.parseInt(studentIdStr.trim()); // Convert the entered Student ID
	            int jobId = Integer.parseInt(jobIdStr.trim()); // Convert the entered Job ID

	            // Retrieve the application deadline from the Notice table for the selected job
	            String sql = "SELECT Deadline_Date FROM Notice WHERE Job_ID = ?";
	            PreparedStatement statement = connection.prepareStatement(sql);
	            statement.setInt(1, jobId);
	            ResultSet resultSet = statement.executeQuery();

	            if (resultSet.next()) {
	                Date deadlineDate = resultSet.getDate("Deadline_Date");

	                // Get the current date
	                Date currentDate = new Date(System.currentTimeMillis());

	                // Check if the current date is within the deadline
	                if (!currentDate.after(deadlineDate)) { // Equivalent to currentDate <= deadlineDate
	                    // Proceed with the job application for the student
	                    String insertSql = "INSERT INTO Statistics (Student_ID, Job_ID, Application_status) VALUES (?, ?, DEFAULT)";
	                    PreparedStatement insertStatement = connection.prepareStatement(insertSql);
	                    insertStatement.setInt(1, studentId); // Use Student_ID
	                    insertStatement.setInt(2, jobId);

	                    int rowsInserted = insertStatement.executeUpdate();
	                    if (rowsInserted > 0) {
	                        JOptionPane.showMessageDialog(this, "Successfully applied for the job.");
	                    } else {
	                        JOptionPane.showMessageDialog(this, "Job application failed.");
	                    }
	                    insertStatement.close();
	                } else {
	                    JOptionPane.showMessageDialog(this, "The application deadline has passed for this job.");
	                }
	            } else {
	                JOptionPane.showMessageDialog(this, "No job found with the provided Job ID.");
	            }
	            statement.close();
	            resultSet.close();
	        } catch (NumberFormatException e) {
	            JOptionPane.showMessageDialog(this, "Student ID and Job ID must be valid numbers.");
	        } catch (SQLException e) {
	            e.printStackTrace();
	            JOptionPane.showMessageDialog(this, "Error applying for job.");
	        }
	    } else {
	        JOptionPane.showMessageDialog(this, "Please enter a valid Student ID and Job ID.");
	    }
	}

	// View job application timeline (new method)
	private void viewJobApplicationTimeline() {
		String jobIdStr = JOptionPane.showInputDialog(this, "Enter the Job ID to view application timeline:");

		if (jobIdStr != null && !jobIdStr.trim().isEmpty()) {
			try {
				int jobId = Integer.parseInt(jobIdStr); // Convert the entered Job ID

				// Retrieve job details and application timeline (application date from
				// Statistics, deadline from Notice)
				String sql = "SELECT j.Job_ID, j.Position, j.Eligible_Branch, j.Location, j.Job_Type, j.CGPA_Required,  n.Deadline_Date, n.Application_Date " + "FROM Jobs j "
						+ "JOIN Notice n ON j.Job_ID = n.Job_ID "
						+ "WHERE j.Job_ID = ?";
				PreparedStatement statement = connection.prepareStatement(sql);
				statement.setInt(1, jobId);
				ResultSet resultSet = statement.executeQuery();

				if (resultSet.next()) {
					// Retrieve job and application time line details
					String position = resultSet.getString("Position");
					String eligibleBranch = resultSet.getString("Eligible_Branch");
					String location = resultSet.getString("Location");
					String jobType = resultSet.getString("Job_Type");
					double cgpaRequired = resultSet.getDouble("CGPA_Required");
					Date deadlineDate = resultSet.getDate("Deadline_Date");
					Date applicationDate = resultSet.getDate("Application_Date");

					StringBuilder timelineInfo = new StringBuilder();
					timelineInfo.append("Job ID: ").append(jobId).append("\nPosition: ").append(position)
							.append("\nEligible Branch: ").append(eligibleBranch).append("\nLocation: ")
							.append(location).append("\nJob Type: ").append(jobType).append("\nCGPA Required: ")
							.append(cgpaRequired).append("\nApplication Date: ").append(applicationDate)
							.append("\nApplication Deadline: ").append(deadlineDate);

					// Display the timeline information
					JOptionPane.showMessageDialog(this, timelineInfo.toString(), "Job Application Timeline",
							JOptionPane.INFORMATION_MESSAGE);
				} else {
					JOptionPane.showMessageDialog(this, "No details found for the provided Job ID.");
				}
			} catch (Exception e) {
				e.printStackTrace();
				JOptionPane.showMessageDialog(this, "Error retrieving job application timeline.");
			}
		} else {
			JOptionPane.showMessageDialog(this, "Please enter a valid Job ID.");
		}
	}



	// View placement status
	private void viewPlacementStatus() {
		String regNumber = JOptionPane.showInputDialog(this, "Enter your Student Id:");

		if (regNumber != null && !regNumber.trim().isEmpty()) {
			try {
				String sql = "SELECT * FROM Placed WHERE Student_ID = ?";
				PreparedStatement statement = connection.prepareStatement(sql);
				statement.setString(1, regNumber);

				ResultSet rs = statement.executeQuery();
				if (rs.next()) {
					String placementInfo = "Student ID: " + rs.getInt("Student_ID") + "\nCompany ID: "
							+ rs.getInt("Company_ID") + "\nPlacement Date: " + rs.getString("Placement_Date")
							+ "\nBond: " + rs.getDouble("Bond") + "\nPackage: " + rs.getDouble("Package");
					JOptionPane.showMessageDialog(this, placementInfo);
				} else {
					JOptionPane.showMessageDialog(this, "No placement record found for this Registration Number.");
				}
			} catch (Exception e) {
				e.printStackTrace();
				JOptionPane.showMessageDialog(this, "Error retrieving placement status.");
			}
		} else {
			JOptionPane.showMessageDialog(this, "Please enter a valid Registration Number.");
		}
	}

	
}

