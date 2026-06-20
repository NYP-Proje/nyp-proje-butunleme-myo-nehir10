package dao;

import db.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReportDAO {

    public ResultSet getSeatingReport() {
        try {
            Connection connection = DatabaseConnection.getConnection();

            String sql = """
                    SELECT 
                        st.student_no,
                        st.name,
                        st.surname,
                        st.department,
                        c.room_name,
                        c.capacity,
                        se.seat_no
                    FROM seating se
                    INNER JOIN students st ON se.student_id = st.id
                    INNER JOIN classrooms c ON se.classroom_id = c.id
                    ORDER BY c.room_name, se.seat_no
                    """;

            PreparedStatement statement = connection.prepareStatement(sql);

            return statement.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}