package controllers;

import play.mvc.*;
import dao.AdminDAO;
import javax.inject.Inject;
import java.util.Map;
import java.util.concurrent.CompletionStage;

public class AdminController extends Controller {

    private final AdminDAO adminDAO;

    @Inject
    public AdminController(AdminDAO adminDAO) {
        this.adminDAO = adminDAO;
    }

    public Result loginPage(Http.Request request) {
        return ok(views.html.admin.login.render());
    }

    public CompletionStage<Result> login(Http.Request request) {
        Map<String, String[]> formData = request.body().asFormUrlEncoded();
        String username = formData.get("username")[0];
        String password = formData.get("password")[0];

        return adminDAO.validateAdmin(username, password).thenApply(valid -> {
            if (valid) {
                return redirect(routes.AdminController.dashboard())
                        .addingToSession(request, "admin", username);
            } else {
                return redirect(routes.AdminController.loginPage())
                        .flashing("error", "Invalid credentials");
            }
        });
    }

    public Result dashboard(Http.Request request) {
        String admin = request.session().get("admin").orElse(null);
        if (admin == null) {
            return redirect(routes.AdminController.loginPage());
        }
        return ok(views.html.admin.dashboard.render());
    }

    public Result logout(Http.Request request) {
        return redirect(routes.HomeController.index()).withNewSession();
    }
}