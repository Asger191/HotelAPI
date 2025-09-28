package app.routes;

import app.controllers.RoomController;
import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.*;

public class RoomRoutes {

    RoomController roomController = new RoomController();

    public EndpointGroup getRoutes(){
        return () ->{
            post("/hotel/{id}/room", ctx -> roomController.addRoomToHotel(ctx));
            delete("/hotel/{hotelId}/room/{roomId}", ctx -> roomController.removeRoomFromHotel(ctx));
        };
    }
}
