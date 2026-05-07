package gui;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Training & Placement System");
        setSize(400, 400);
        setLayout(new FlowLayout());

        JButton adminButton = new JButton("Admin");
        JButton studentButton = new JButton("Student");
        JButton mentorButton = new JButton("Mentor");
        JButton companyButton = new JButton("Company");
        JButton collegeButton = new JButton("College");

        adminButton.addActionListener(e -> new AdminPanel());
        studentButton.addActionListener(e -> new StudentPanel());
        mentorButton.addActionListener(e -> new MentorPanel());
        companyButton.addActionListener(e -> new CompanyPanel());
        collegeButton.addActionListener(e -> new CollegePanel());
        
        add(collegeButton);

        add(adminButton);
        add(studentButton);
        add(mentorButton);
        add(companyButton);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}
