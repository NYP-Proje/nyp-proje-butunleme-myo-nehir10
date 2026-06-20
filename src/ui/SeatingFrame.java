package ui;

import dao.SeatingDAO;
import db.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class SeatingFrame extends JFrame {

    JComboBox<String> cmbStudents, cmbClassrooms;
    JTextField txtSeatNo;
    JButton btnSave, btnDelete;
    JTable table;
    DefaultTableModel model;

    public SeatingFrame() {

        setTitle("Oturma Düzeni İşlemleri");
        setSize(850, 520);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitle = new JLabel("OTURMA DÜZENİ OLUŞTUR / LİSTELE / SİL");
        lblTitle.setBounds(270, 20, 350, 30);

        JLabel lblStudent = new JLabel("Öğrenci:");
        lblStudent.setBounds(40, 80, 100, 25);
        cmbStudents = new JComboBox<>();
        cmbStudents.setBounds(140, 80, 220, 25);

        JLabel lblClassroom = new JLabel("Salon:");
        lblClassroom.setBounds(40, 130, 100, 25);
        cmbClassrooms = new JComboBox<>();
        cmbClassrooms.setBounds(140, 130, 220, 25);

        JLabel lblSeatNo = new JLabel("Koltuk No:");
        lblSeatNo.setBounds(40, 180, 100, 25);
        txtSeatNo = new JTextField();
        txtSeatNo.setBounds(140, 180, 220, 25);

        btnSave = new JButton("Oturma Kaydet");
        btnSave.setBounds(110, 240, 180, 35);

        btnDelete = new JButton("Seçili Kaydı Sil");
        btnDelete.setBounds(110, 290, 180, 35);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
                "ID", "Öğrenci No", "Ad", "Soyad", "Salon", "Koltuk No"
        });

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(390, 80, 410, 330);

        add(lblTitle);
        add(lblStudent);
        add(cmbStudents);
        add(lblClassroom);
        add(cmbClassrooms);
        add(lblSeatNo);
        add(txtSeatNo);
        add(btnSave);
        add(btnDelete);
        add(scrollPane);

        loadStudents();
        loadClassrooms();
        loadSeating();

        btnSave.addActionListener(e -> saveSeating());
        btnDelete.addActionListener(e -> deleteSeating());
    }

    private void loadStudents() {
        try {
            Connection connection = DatabaseConnection.getConnection();

            String sql = "SELECT id, student_no, name, surname FROM students";
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();

            cmbStudents.removeAllItems();

            while (resultSet.next()) {
                String item =
                        resultSet.getInt("id") + " - "
                                + resultSet.getString("student_no") + " - "
                                + resultSet.getString("name") + " "
                                + resultSet.getString("surname");

                cmbStudents.addItem(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadClassrooms() {
        try {
            Connection connection = DatabaseConnection.getConnection();

            String sql = "SELECT id, room_name, capacity FROM classrooms";
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();

            cmbClassrooms.removeAllItems();

            while (resultSet.next()) {
                String item =
                        resultSet.getInt("id") + " - "
                                + resultSet.getString("room_name")
                                + " - Kapasite: "
                                + resultSet.getInt("capacity");

                cmbClassrooms.addItem(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveSeating() {
        try {
            if (cmbStudents.getSelectedItem() == null || cmbClassrooms.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Önce öğrenci ve salon eklemelisin!");
                return;
            }

            String studentText = cmbStudents.getSelectedItem().toString();
            String classroomText = cmbClassrooms.getSelectedItem().toString();

            int studentId = Integer.parseInt(studentText.split(" - ")[0]);
            int classroomId = Integer.parseInt(classroomText.split(" - ")[0]);
            int seatNo = Integer.parseInt(txtSeatNo.getText());

            Connection connection = DatabaseConnection.getConnection();

            String sql = "INSERT INTO seating(student_id, classroom_id, seat_no) VALUES (?, ?, ?)";

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, studentId);
            statement.setInt(2, classroomId);
            statement.setInt(3, seatNo);

            statement.executeUpdate();

            JOptionPane.showMessageDialog(this, "Oturma düzeni kaydedildi!");

            txtSeatNo.setText("");

            loadSeating();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Kayıt sırasında hata oluştu! Koltuk numarası sayı olmalı.");
            e.printStackTrace();
        }
    }

    private void loadSeating() {
        try {
            model.setRowCount(0);

            SeatingDAO seatingDAO = new SeatingDAO();
            ResultSet resultSet = seatingDAO.getSeatingList();

            while (resultSet.next()) {
                model.addRow(new Object[]{
                        resultSet.getInt("id"),
                        resultSet.getString("student_no"),
                        resultSet.getString("name"),
                        resultSet.getString("surname"),
                        resultSet.getString("room_name"),
                        resultSet.getInt("seat_no")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteSeating() {
        try {
            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Lütfen silinecek kaydı tablodan seçin!");
                return;
            }

            int id = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Seçili oturma kaydını silmek istediğine emin misin?",
                    "Silme Onayı",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            Connection connection = DatabaseConnection.getConnection();

            String sql = "DELETE FROM seating WHERE id = ?";

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, id);

            statement.executeUpdate();

            JOptionPane.showMessageDialog(this, "Oturma kaydı silindi!");

            loadSeating();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Silme sırasında hata oluştu!");
            e.printStackTrace();
        }
    }
}