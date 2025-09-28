package app.routes;

import app.controllers.HotelController;
import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.*;
public class HotelRoutes {

    HotelController hotelController = new HotelController();


    public EndpointGroup getRoutes(){
        return () ->{
            get("", (ctx -> hotelController.getAllHotels(ctx)));
            get("/{id}", (ctx -> hotelController.getById(ctx)));
            post("", (ctx -> hotelController.createHotel(ctx)));
            put("/{id}", ctx -> hotelController.updateHotel(ctx));
            delete("/{id}", ctx -> hotelController.deleteHotel(ctx));
            get("/{id}/rooms", ctx -> hotelController.getRoomsForHotel(ctx));


        };
    }
}
