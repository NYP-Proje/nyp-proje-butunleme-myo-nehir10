package ui;

import javax.swing.*;

public class DashboardFrame extends JFrame {

    JButton btnStudents;
    JButton btnClassrooms;
    JButton btnSeating;
    JButton btnReport;
    JButton btnExit;

    public DashboardFrame() {

        setTitle("Sınav Oturma Düzeni - Ana Menü");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);

        JLabel lblTitle = new JLabel("ANA MENÜ");
        lblTitle.setBounds(210, 40, 150, 30);

        btnStudents = new JButton("Öğrenci İşlemleri");
        btnStudents.setBounds(130, 100, 200, 35);

        btnClassrooms = new JButton("Salon İşlemleri");
        btnClassrooms.setBounds(130, 150, 200, 35);

        btnSeating = new JButton("Oturma Düzeni");
        btnSeating.setBounds(130, 200, 200, 35);

        btnReport = new JButton("Rapor");
        btnReport.setBounds(130, 250, 200, 35);

        btnExit = new JButton("Çıkış");
        btnExit.setBounds(130, 300, 200, 35);

        add(lblTitle);
        add(btnStudents);
        add(btnClassrooms);
        add(btnSeating);
        add(btnReport);
        add(btnExit);

        btnStudents.addActionListener(e -> {
            StudentFrame studentFrame = new StudentFrame();
            studentFrame.setVisible(true);
        });

        btnClassrooms.addActionListener(e -> {
            ClassroomFrame classroomFrame = new ClassroomFrame();
            classroomFrame.setVisible(true);
        });

        btnSeating.addActionListener(e -> {
            SeatingFrame seatingFrame = new SeatingFrame();
            seatingFrame.setVisible(true);
        });

        btnReport.addActionListener(e -> {
            ReportFrame reportFrame = new ReportFrame();
            reportFrame.setVisible(true);
        });

        btnExit.addActionListener(e -> {
            System.exit(0);
        });
    }
}