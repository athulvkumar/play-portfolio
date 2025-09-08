package dao;

import models.Message;
import play.db.Database;
import javax.inject.Inject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

public class MessageDAO {
    private final Database db;

    @Inject
    public MessageDAO(Database db) {
        this.db = db;
    }

    public CompletionStage<Long> addMessage(Message message) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection conn = db.getConnection();
                    PreparedStatement stmt = conn.prepareStatement(
                            "INSERT INTO messages (name, email, message, created_at) VALUES (?, ?, ?, ?)",
                            PreparedStatement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, message.getName());
                stmt.setString(2, message.getEmail());
                stmt.setString(3, message.getMessage());
                stmt.setObject(4, message.getCreatedAt() != null ? message.getCreatedAt() : LocalDateTime.now());
                stmt.executeUpdate();
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getLong(1);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return 0L;
        });
    }
}