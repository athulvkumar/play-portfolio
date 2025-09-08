package controllers;

import play.mvc.*;
import dao.ProjectDAO;
import models.Project;
import javax.inject.Inject;
import java.util.Map;
import java.util.concurrent.CompletionStage;

public class ProjectController extends Controller {

    private final ProjectDAO projectDAO;

    @Inject
    public ProjectController(ProjectDAO projectDAO) {
        this.projectDAO = projectDAO;
    }

    public Result addProjectPage(Http.Request request) {
        String admin = request.session().get("admin").orElse(null);
        if (admin == null) {
            return redirect(routes.AdminController.loginPage());
        }
        return ok(views.html.admin.addProject.render());
    }

    public CompletionStage<Result> addProject(Http.Request request) {
        String admin = request.session().get("admin").orElse(null);
        if (admin == null) {
            return CompletableFuture.completedFuture(redirect(routes.AdminController.loginPage()));
        }

        Map<String, String[]> formData = request.body().asFormUrlEncoded();
        String name = formData.get("name")[0];
        String tech = formData.get("tech")[0];
        String description = formData.get("description")[0];
        String image = formData.get("image")[0];
        String github = formData.get("github")[0];

        Project project = new Project(null, name, tech, description, image, github);
        return projectDAO.addProject(project).thenApply(
                id -> redirect(routes.AdminController.dashboard()).flashing("success", "Project added successfully"));
    }
}