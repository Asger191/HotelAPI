package app.daos;

import app.config.ApplicationConfig;
import app.config.HibernateConfig;
import app.entities.Hotel;
import app.entities.Room;
import io.javalin.Javalin;
import io.restassured.RestAssured;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

class HotelDAOTest {
    public static Javalin app;
    public static EntityManagerFactory emf;
    public static HotelDAO hotelDAO;

    @BeforeAll
    static void startUp(){

        emf = HibernateConfig.getEntityManagerFactoryForTest();
        //app = ApplicationConfig.startServer(7076);
        hotelDAO = new HotelDAO(emf);
        RestAssured.baseURI = "http://localhost:7076/api/v1";
    }

    @Test
    void getAll() {
        List<Room> list = new ArrayList<>();

        Hotel hotel = new Hotel();
        hotel.setAddress("Klintemarken 46");
        hotel.setName("Palace");
        hotel.setRooms(list);

        Hotel hotel2 = new Hotel();
        hotel.setAddress("Brudegård 46");
        hotel.setName("Vandfald");
        hotel.setRooms(list);

        Room room = new Room();
        room.setHotel(hotel);
        room.setPrice(90.0);
        room.setNumber("91D");

        Room room1 = new Room();
        room1.setHotel(hotel);
        room1.setPrice(6.0);
        room1.setNumber("654I");


        list.add(room);
        list.add(room1);

        hotel.setRooms(list);

        given()
                .contentType("application/json")
                .body(hotel)
                .when()
                .post("/hotel")
                .then()
                .statusCode(201)
                .body("id", notNullValue());

        given()
                .contentType("application/json")
                .body(hotel2)
                .when()
                .post("/poem")
                .then()
                .statusCode(201)
                .body("id", notNullValue());

        given()
                .contentType("application/json")
                .when()
                .get("/hotel")
                .then()
                .statusCode(200)
                .body("size()", greaterThanOrEqualTo(2));
    }

    @Test
    void getById() {
    }

    @Test
    void create() {

        Hotel hotel = new Hotel();
        hotel.setAddress("Klintemarken 46");
        hotel.setName("Palace");

        given()
                .contentType("application/json")
                .body(hotel)
                .when()
                .post("/hotel")
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("name", equalTo("Palace"));



        given()
                .contentType("application/json")
                .body(hotel)
                .when()
                .get("/hotel/1")
                .then()
                .statusCode(200)
                .body("address", equalTo("Klintemarken 46"));
    }



    @Test
    void update() {
        Hotel hotel = new Hotel();
        hotel.setAddress("Klintemarken 46");
        hotel.setName("Palace");

        int id =
                given()
                        .body(hotel)
                        .when()
                        .post("/hotel")
                        .then()
                        .statusCode(201)
                        .body("address", equalTo("Klintemarken 46"))
                        .body("name", equalTo("Palace"))
                        .extract()
                        .path("id");

        hotel.setName("Gryden");
        hotel.setAddress("Nordpolen 9");
        hotelDAO.update(hotel);

        given()
                .body(hotel)
                .when()
                .put("hotel/" + id)
                .then()
                .statusCode(200)
                .body("address", equalTo("Nordpolen 9"))
                .body("name", equalTo("Gryden"));


    }

    @Test
    void delete() {
        Hotel hotel = new Hotel();
        hotel.setAddress("Klintemarken 46");
        hotel.setName("Palace");

        int id =
                given()
                        .contentType("application/json")
                        .body(hotel)
                        .when()
                        .post("/hotel")
                        .then()
                        .statusCode(201)
                        .body("id", notNullValue())
                        .body("address", equalTo("Klintemarken 46"))
                        .body("name", equalTo("Palace"))
                        .extract()
                        .path("id");

        given()
                .when()
                .delete("/hotel/" + id)
                .then()
                .statusCode(200)
                .body(equalTo("Hotel deleted"));


        given()
                .when()
                .get("/hotel/" + id)
                .then()
                .statusCode(404)
                .body(equalTo("Hotel not found"));
    }

    @Test
    void getRoomsForHotel() {
        Hotel hotel = new Hotel();
        hotel.setName("Palace");
        hotel.setAddress("Klintemarken 46");

        Room room1 = new Room();
        room1.setNumber("101A");
        room1.setPrice(500.0);
        room1.setHotel(hotel);

        Room room2 = new Room();
        room2.setNumber("102B");
        room2.setPrice(750.0);
        room2.setHotel(hotel);

        List<Room> rooms = new ArrayList<>();
        rooms.add(room1);
        rooms.add(room2);

        hotel.setRooms(rooms);

        int id =
                given()
                        .contentType("application/json")
                        .body(hotel)
                        .when()
                        .post("/hotel")
                        .then()
                        .statusCode(201)
                        .body("id", notNullValue())
                        .body("address", equalTo("Klintemarken 46"))
                        .body("name", equalTo("Palace"))
                        .extract()
                        .path("id");

        given()
                .when()
                .get("/hotel/" + id + "/rooms")
                .then()
                .statusCode(200)
                .body("size()", equalTo(2))
                .body("[0].number", equalTo("101A"))
                .body("[0].price", equalTo(500.0F))
                .body("[1].number", equalTo("102B"))
                .body("[1].price", equalTo(750.0F));


    }
}

