package dao;

import models.Project;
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

public class ProjectDAO {
    private final Database db;

    @Inject
    public ProjectDAO(Database db) {
        this.db = db;
    }

    public CompletionStage<List<Project>> getAllProjects() {
        return CompletableFuture.supplyAsync(() -> {
            List<Project> projects = new ArrayList<>();
            try (Connection conn = db.getConnection();
                    PreparedStatement stmt = conn.prepareStatement("SELECT * FROM projects");
                    ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Project project = new Project(
                            rs.getLong("id"),
                            rs.getString("name"),
                            rs.getString("tech"),
                            rs.getString("description"),
                            rs.getString("image"),
                            rs.getString("github"));
                    projects.add(project);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return projects;
        });
    }

    public CompletionStage<Long> addProject(Project project) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection conn = db.getConnection();
                    PreparedStatement stmt = conn.prepareStatement(
                            "INSERT INTO projects (name, tech, description, image, github) VALUES (?, ?, ?, ?, ?)",
                            PreparedStatement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, project.getName());
                stmt.setString(2, project.getTech());
                stmt.setString(3, project.getDescription());
                stmt.setString(4, project.getImage());
                stmt.setString(5, project.getGithub());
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