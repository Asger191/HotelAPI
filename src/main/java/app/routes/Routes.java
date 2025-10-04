package app.routes;

import app.utils.Utils;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.javalin.apibuilder.EndpointGroup;
import io.javalin.security.RouteRole;

import static io.javalin.apibuilder.ApiBuilder.*;

public class Routes {
    //Ændre det til din egne routes
   // private PoemRoutes poemRoutes = new PoemRoutes();
    HotelRoutes hotelRoutes = new HotelRoutes();
    RoomRoutes roomRoutes = new RoomRoutes();
    UserRoutes userRoutes = new UserRoutes();
    private static ObjectMapper jsonMapper = new Utils().getObjectMapper();

    public EndpointGroup getRoutes(){
        return () -> {
            //get("/", ctx -> ctx.result("Hej"));
            path("/hotel", hotelRoutes.getRoutes());
            path("/rooms", roomRoutes.getRoutes());
            path("/auth", userRoutes.getSecurityRoutes);
            //Lav din egne paths
            //path("/poem", poemRoutes.getRoutes());
        };
    }

    public EndpointGroup getSecuredRoutes(){
        return ()->{
            path("/protected", ()->{
                get("/user_demo",(ctx)->ctx.json(jsonMapper.createObjectNode().put("msg",  "Hello from USER Protected")),Role.USER);
                get("/admin_demo",(ctx)->ctx.json(jsonMapper.createObjectNode().put("msg",  "Hello from ADMIN Protected")),Role.ADMIN);
            });
        };
    }
    public enum Role implements RouteRole { ANYONE, USER, ADMIN }

}