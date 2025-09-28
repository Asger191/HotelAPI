package app.mapper;

import app.dtos.RoomDTO;
import app.entities.Room;

public class RoomMapper {

    public static RoomDTO toDto(Room room){

        RoomDTO roomDTO = new RoomDTO();

        roomDTO.setId(room.getId());
        roomDTO.setNumber(room.getNumber());
        roomDTO.setPrice(room.getPrice());
        roomDTO.setHotelId(room.getHotel() != null ? room.getHotel().getId() : room.getHotelId());

        return roomDTO;
    }

    public static Room toEntity(RoomDTO roomDTO){

        Room room = new Room();

        room.setId(roomDTO.getId());
        room.setNumber(roomDTO.getNumber());
        room.setPrice(roomDTO.getPrice());
        room.setHotelId(roomDTO.getHotelId());

        return room;
    }
}
