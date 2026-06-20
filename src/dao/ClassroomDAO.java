package dao;

import db.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClassroomDAO {

    public ResultSet getAllClassrooms() {
        try {
            Connection connection = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM classrooms";

            PreparedStatement statement = connection.prepareStatement(sql);

            return statement.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}