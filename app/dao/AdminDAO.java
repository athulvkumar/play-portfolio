package dao;

import models.Admin;
import play.db.Database;
import javax.inject.Inject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import at.favre.lib.crypto.bcrypt.BCrypt;

public class AdminDAO {
    private final Database db;

    @Inject
    public AdminDAO(Database db) {
        this.db = db;
    }

    public CompletionStage<Boolean> validateAdmin(String username, String password) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection conn = db.getConnection();
                    PreparedStatement stmt = conn.prepareStatement("SELECT password FROM admin WHERE username = ?")) {
                stmt.setString(1, username);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    String hashedPassword = rs.getString("password");
                    return BCrypt.verifyer().verify(password.toCharArray(), hashedPassword).verified;
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return false;
        });
    }
}