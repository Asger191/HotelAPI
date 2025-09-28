package app.controllers;

import app.config.HibernateConfig;
import app.daos.HotelDAO;
import app.daos.RoomDAO;
import app.dtos.RoomDTO;
import app.entities.Hotel;
import app.entities.Room;
import app.mapper.RoomMapper;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import jakarta.persistence.EntityManagerFactory;

public class RoomController {

    private final EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();
    private final HotelDAO hotelDAO = new HotelDAO(emf);
    private final RoomDAO roomDAO = new RoomDAO(emf);

    // POST /hotel/{id}/rooms
    public void addRoomToHotel(Context ctx) {
        int hotelId = Integer.parseInt(ctx.pathParam("id"));
        RoomDTO dto = ctx.bodyAsClass(RoomDTO.class);
        Hotel hotel = hotelDAO.getById(hotelId);
        if (hotel == null) {
            ctx.status(HttpStatus.NOT_FOUND).result("Hotel not found");
            return;
        }
        Room room = RoomMapper.toEntity(dto);
        hotelDAO.addRoom(hotel, room);
        ctx.status(HttpStatus.CREATED).json(RoomMapper.toDto(room));
    }

    // DELETE /hotel/{hotelId}/rooms/{roomId}
    public void removeRoomFromHotel(Context ctx) {
        int hotelId = Integer.parseInt(ctx.pathParam("hotelId"));
        int roomId = Integer.parseInt(ctx.pathParam("roomId"));

        Hotel hotel = hotelDAO.getById(hotelId);
        Room room = roomDAO.getById(roomId);

        if (hotel == null || room == null || room.getHotel().getId() != hotelId) {
            ctx.status(HttpStatus.NOT_FOUND).result("Room not found in this hotel");
            return;
        }

        boolean deleted = roomDAO.delete(roomId);
        if (deleted) {
            ctx.status(HttpStatus.OK).json(RoomMapper.toDto(room));
        } else {
            ctx.status(HttpStatus.INTERNAL_SERVER_ERROR).result("Failed to delete room");
        }
    }
}
