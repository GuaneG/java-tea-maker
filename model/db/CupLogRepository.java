package model.db;

import java.sql.*;
import java.time.LocalDate;

public class CupLogRepository {

    private final Database db = new Database();

    public void insertCupLog(LocalDate date, int cups, String action) {

        String sql =
                "INSERT INTO cup_log (log_date, cups, action) VALUES (?,?,?)";

        try (Connection c = db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(date));
            ps.setInt(2, cups);
            ps.setString(3, action);

            ps.executeUpdate();
        }
        catch (Exception e) {
            throw new RuntimeException("Insert failed", e);
        }
    }
    public int getTotalCupsForMonth(int year, int month) {

        String sql =
                "SELECT SUM(cups) FROM cup_log " +
                        "WHERE YEAR(log_date)=? AND MONTH(log_date)=?";

        try (Connection c = db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, year);
            ps.setInt(2, month);

            ResultSet rs = ps.executeQuery();
            rs.next();
            if (rs.wasNull()) {
                return 0;
            }
            return rs.getInt(1);

        }
        catch (Exception e) {
            throw new RuntimeException("Select failed", e);
        }
    }
    public int getTotalCupsForDay(LocalDate date) {

        String sql =
                "SELECT SUM(cups) FROM cup_log WHERE log_date=?";

        try (Connection c = db.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(date));

            ResultSet rs = ps.executeQuery();
            rs.next();

            int total = rs.getInt(1);

            if (rs.wasNull()) {
                return 0;
            }

            return total;
        }
        catch (Exception e) {
            throw new RuntimeException("Daily select failed", e);
        }
    }
}
