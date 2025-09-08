package controllers;

import play.mvc.*;
import dao.SkillDAO;
import models.Skill;
import javax.inject.Inject;
import java.util.Map;
import java.util.concurrent.CompletionStage;

public class SkillController extends Controller {

    private final SkillDAO skillDAO;

    @Inject
    public SkillController(SkillDAO skillDAO) {
        this.skillDAO = skillDAO;
    }

    public Result addSkillPage(Http.Request request) {
        String admin = request.session().get("admin").orElse(null);
        if (admin == null) {
            return redirect(routes.AdminController.loginPage());
        }
        return ok(views.html.admin.addSkill.render());
    }

    public CompletionStage<Result> addSkill(Http.Request request) {
        String admin = request.session().get("admin").orElse(null);
        if (admin == null) {
            return CompletableFuture.completedFuture(redirect(routes.AdminController.loginPage()));
        }

        Map<String, String[]> formData = request.body().asFormUrlEncoded();
        String name = formData.get("name")[0];
        String iconPath = formData.get("iconPath")[0];
        int percentage = Integer.parseInt(formData.get("percentage")[0]);

        Skill skill = new Skill(null, name, iconPath, percentage);
        return skillDAO.addSkill(skill).thenApply(
                id -> redirect(routes.AdminController.dashboard()).flashing("success", "Skill added successfully"));
    }
}