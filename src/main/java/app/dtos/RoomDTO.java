package app.dtos;

import app.entities.Room;
import jakarta.persistence.MapsId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RoomDTO {

    private int id;
    private int hotelId;
    private String number;
    private double price;

}
