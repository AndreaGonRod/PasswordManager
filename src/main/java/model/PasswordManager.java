package model;
import database.Database;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class PasswordManager {

    public void insertPassword(PasswordRecord passwordRecord) throws SQLException {
        Database db = new Database();
        String insert = "INSERT INTO passwords " +
                "(platform, username, email, password, created_at) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = db.setConnection();
             PreparedStatement insertStatement = connection.prepareStatement(insert)) {

            insertStatement.setString(1, passwordRecord.getPlatform());
            if (passwordRecord.getUsername() != null) {
                insertStatement.setString(2, passwordRecord.getUsername());
            } else {
                insertStatement.setNull(2, java.sql.Types.VARCHAR);
            }
            insertStatement.setString(3, passwordRecord.getEmail());
            insertStatement.setString(4, passwordRecord.getPassword());
            insertStatement.setTimestamp(5, Timestamp.valueOf(passwordRecord.getCreatedAt()));
            insertStatement.executeUpdate();
        }
    }

    public void updatePassword(PasswordRecord passwordRecord) throws SQLException{
        Database db = new Database();
        String update = "UPDATE passwords SET password = ? WHERE platform = ? AND email = ?";

        try (Connection connection = db.setConnection();
             PreparedStatement updateStatement = connection.prepareStatement(update)) {

            updateStatement.setString(1, passwordRecord.getPassword());
            updateStatement.setString(2, passwordRecord.getPlatform());
            updateStatement.setString(3, passwordRecord.getEmail());

            updateStatement.executeUpdate();
        }


    }

    public void deletePassword(PasswordRecord passwordRecord) throws SQLException{
        Database db = new Database();
        String delete = "DELETE FROM passwords " +
                "WHERE platform = ? " +
                "AND (email = ? OR username = ?)";

        try (Connection connection = db.setConnection();
             PreparedStatement deleteStatement = connection.prepareStatement(delete)) {

            deleteStatement.setString(1, passwordRecord.getPlatform());
            deleteStatement.setString(2, passwordRecord.getEmail());
            deleteStatement.setString(3, passwordRecord.getUsername());

            deleteStatement.executeUpdate();
        }

    }

    public PasswordRecord getPassword(String platform, String email, String username) throws SQLException {
        Database db = new Database();
        String select = "SELECT * FROM passwords WHERE platform = ? AND (email = ? OR username = ?)";
        try (Connection connection = db.setConnection();
             PreparedStatement selectStatement = connection.prepareStatement(select)) {

            selectStatement.setString(1, platform);
            selectStatement.setString(2, email);
            selectStatement.setString(3, username);

            ResultSet resultSet = selectStatement.executeQuery();
            if (resultSet.next()) {
                PasswordRecord record = new PasswordRecord(
                        resultSet.getString("platform"),
                        resultSet.getString("username"),
                        resultSet.getString("email"),
                        resultSet.getString("password")
                );
                record.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
                return record;
            } else return null;
        }
    }


    public List<PasswordRecord> getAllPasswords() throws SQLException {
        List<PasswordRecord> records = new ArrayList<>();
        Database db = new Database();
        try (Connection connection = db.setConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM passwords")) {
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String platform = resultSet.getString("platform");
                String username = resultSet.getString("username");
                String email = resultSet.getString("email");
                String password = resultSet.getString("password");
                Timestamp createdAt = resultSet.getTimestamp("created_at"); // si tienes la columna datetime
                PasswordRecord record = new PasswordRecord(platform, username, email, password);
                record.setCreatedAt(createdAt.toLocalDateTime());
                records.add(record);
            }

        }
        return records;
    }

}
