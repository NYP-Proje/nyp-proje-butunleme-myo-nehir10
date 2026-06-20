package ui;

import dao.ReportDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class ReportFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ReportFrame() {

        setTitle("Sınav Oturma Düzeni Raporu");
        setSize(850, 450);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitle = new JLabel("SINAV OTURMA DÜZENİ RAPORU");
        lblTitle.setBounds(310, 20, 300, 30);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
                "Öğrenci No", "Ad", "Soyad", "Bölüm", "Salon", "Kapasite", "Koltuk No"
        });

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(40, 80, 760, 280);

        add(lblTitle);
        add(scrollPane);

        loadReport();
    }

    private void loadReport() {
        try {
            model.setRowCount(0);

            ReportDAO reportDAO = new ReportDAO();
            ResultSet resultSet = reportDAO.getSeatingReport();

            while (resultSet.next()) {
                model.addRow(new Object[]{
                        resultSet.getString("student_no"),
                        resultSet.getString("name"),
                        resultSet.getString("surname"),
                        resultSet.getString("department"),
                        resultSet.getString("room_name"),
                        resultSet.getInt("capacity"),
                        resultSet.getInt("seat_no")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}