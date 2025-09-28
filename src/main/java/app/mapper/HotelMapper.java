package app.mapper;

import app.dtos.HotelDTO;
import app.entities.Hotel;

public class HotelMapper {

    public static HotelDTO toDTO(Hotel hotel){
        HotelDTO hotelDTO = new HotelDTO();

        hotelDTO.setAddress(hotel.getAddress());
        hotelDTO.setName(hotel.getName());
        hotelDTO.setId(hotel.getId());

        if(hotel.getRooms() != null){
           hotelDTO.setRooms(
                   hotel.getRooms().stream()
                           .map(room -> RoomMapper.toDto(room))
                           .toList());
        }
        return hotelDTO;
    }

    public static Hotel toEntity(HotelDTO hotelDTO){
        Hotel hotel = new Hotel();

        hotel.setAddress(hotelDTO.getAddress());
        hotel.setName(hotelDTO.getName());
        hotel.setId(hotelDTO.getId());

        if(hotelDTO.getRooms() != null){
            hotel.setRooms(hotelDTO.getRooms()
                    .stream()
                    .map(roomDTO -> RoomMapper.toEntity(roomDTO))
                    .toList());

            hotel.getRooms().forEach(r -> r.setHotelId(hotel.getId()));
        }
        return hotel;
    }
}
