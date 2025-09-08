package controllers;

import play.mvc.*;
import dao.MessageDAO;
import models.Message;
import javax.inject.Inject;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.CompletionStage;

public class ContactController extends Controller {

    private final MessageDAO messageDAO;

    @Inject
    public ContactController(MessageDAO messageDAO) {
        this.messageDAO = messageDAO;
    }

    public CompletionStage<Result> submit(Http.Request request) {
        Map<String, String[]> formData = request.body().asFormUrlEncoded();
        String name = formData.get("name")[0];
        String email = formData.get("email")[0];
        String messageText = formData.get("message")[0];

        Message message = new Message(null, name, email, messageText, LocalDateTime.now());
        return messageDAO.addMessage(message).thenApply(
                id -> redirect(routes.HomeController.index()).flashing("success", "Message sent successfully!"));
    }
}