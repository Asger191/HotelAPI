package app.routes;

import app.controllers.security.rest.SecurityController;
import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.path;
import static io.javalin.apibuilder.ApiBuilder.post;

public class UserRoutes {


    SecurityController securityController = new SecurityController();


    public EndpointGroup getSecurityRoutes = () -> {
            post("/login", securityController.login());
            post("/register", securityController.register());
    };


}







