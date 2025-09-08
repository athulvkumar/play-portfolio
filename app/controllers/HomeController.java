package controllers;

import play.mvc.*;
import dao.SkillDAO;
import dao.ProjectDAO;
import javax.inject.Inject;
import java.util.concurrent.CompletionStage;

public class HomeController extends Controller {

    private final SkillDAO skillDAO;
    private final ProjectDAO projectDAO;

    @Inject
    public HomeController(SkillDAO skillDAO, ProjectDAO projectDAO) {
        this.skillDAO = skillDAO;
        this.projectDAO = projectDAO;
    }

    public CompletionStage<Result> index(Http.Request request) {
        return skillDAO.getAllSkills().thenCombine(
                projectDAO.getAllProjects(),
                (skills, projects) -> ok(views.html.index.render(skills, projects)));
    }
}