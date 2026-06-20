package ui;

import dao.ClassroomDAO;
import db.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClassroomFrame extends JFrame {

    JTextField txtRoomName, txtCapacity;
    JButton btnSave, btnDelete;
    JTable table;
    DefaultTableModel model;

    public ClassroomFrame() {

        setTitle("Salon İşlemleri");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitle = new JLabel("SALON EKLE / LİSTELE / SİL");
        lblTitle.setBounds(220, 20, 250, 30);

        JLabel lblRoomName = new JLabel("Salon Adı:");
        lblRoomName.setBounds(40, 80, 100, 25);
        txtRoomName = new JTextField();
        txtRoomName.setBounds(140, 80, 150, 25);

        JLabel lblCapacity = new JLabel("Kapasite:");
        lblCapacity.setBounds(40, 130, 100, 25);
        txtCapacity = new JTextField();
        txtCapacity.setBounds(140, 130, 150, 25);

        btnSave = new JButton("Kaydet");
        btnSave.setBounds(100, 190, 130, 35);

        btnDelete = new JButton("Seçili Salonu Sil");
        btnDelete.setBounds(75, 240, 180, 35);

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
                "ID", "Salon Adı", "Kapasite"
        });

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(320, 80, 280, 260);

        add(lblTitle);
        add(lblRoomName);
        add(txtRoomName);
        add(lblCapacity);
        add(txtCapacity);
        add(btnSave);
        add(btnDelete);
        add(scrollPane);

        btnSave.addActionListener(e -> saveClassroom());
        btnDelete.addActionListener(e -> deleteClassroom());

        loadClassrooms();
    }

    private void saveClassroom() {
        try {
            Connection connection = DatabaseConnection.getConnection();

            String sql = "INSERT INTO classrooms(room_name, capacity) VALUES (?, ?)";

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, txtRoomName.getText());
            statement.setInt(2, Integer.parseInt(txtCapacity.getText()));

            statement.executeUpdate();

            JOptionPane.showMessageDialog(this, "Salon başarıyla kaydedildi!");

            txtRoomName.setText("");
            txtCapacity.setText("");

            loadClassrooms();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Kayıt sırasında hata oluştu! Kapasite sayı olmalı.");
            e.printStackTrace();
        }
    }

    private void loadClassrooms() {
        try {
            model.setRowCount(0);

            ClassroomDAO classroomDAO = new ClassroomDAO();
            ResultSet resultSet = classroomDAO.getAllClassrooms();

            while (resultSet.next()) {
                model.addRow(new Object[]{
                        resultSet.getInt("id"),
                        resultSet.getString("room_name"),
                        resultSet.getInt("capacity")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteClassroom() {
        try {
            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Lütfen silinecek salonu tablodan seçin!");
                return;
            }

            int id = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Seçili salonu silmek istediğine emin misin?\nBu salona ait oturma kayıtları da silinir.",
                    "Silme Onayı",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            Connection connection = DatabaseConnection.getConnection();

            String deleteSeatingSql = "DELETE FROM seating WHERE classroom_id = ?";
            PreparedStatement deleteSeatingStatement = connection.prepareStatement(deleteSeatingSql);
            deleteSeatingStatement.setInt(1, id);
            deleteSeatingStatement.executeUpdate();

            String deleteClassroomSql = "DELETE FROM classrooms WHERE id = ?";
            PreparedStatement deleteClassroomStatement = connection.prepareStatement(deleteClassroomSql);
            deleteClassroomStatement.setInt(1, id);
            deleteClassroomStatement.executeUpdate();

            JOptionPane.showMessageDialog(this, "Salon başarıyla silindi!");

            loadClassrooms();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Silme sırasında hata oluştu!");
            e.printStackTrace();
        }
    }
}