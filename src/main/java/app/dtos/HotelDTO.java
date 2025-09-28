package app.dtos;


import lombok.*;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class HotelDTO {

    private int id;
    private String name;
    private String address;
    private List<RoomDTO> rooms;

}
