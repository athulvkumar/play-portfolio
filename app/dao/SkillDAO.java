package dao;

import models.Skill;
import play.db.Database;
import javax.inject.Inject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

public class SkillDAO {
    private final Database db;

    @Inject
    public SkillDAO(Database db) {
        this.db = db;
    }

    public CompletionStage<List<Skill>> getAllSkills() {
        return CompletableFuture.supplyAsync(() -> {
            List<Skill> skills = new ArrayList<>();
            try (Connection conn = db.getConnection();
                    PreparedStatement stmt = conn.prepareStatement("SELECT * FROM skills");
                    ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Skill skill = new Skill(
                            rs.getLong("id"),
                            rs.getString("name"),
                            rs.getString("icon_path"),
                            rs.getInt("percentage"));
                    skills.add(skill);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return skills;
        });
    }

    public CompletionStage<Long> addSkill(Skill skill) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection conn = db.getConnection();
                    PreparedStatement stmt = conn.prepareStatement(
                            "INSERT INTO skills (name, icon_path, percentage) VALUES (?, ?, ?)",
                            PreparedStatement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, skill.getName());
                stmt.setString(2, skill.getIconPath());
                stmt.setInt(3, skill.getPercentage());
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