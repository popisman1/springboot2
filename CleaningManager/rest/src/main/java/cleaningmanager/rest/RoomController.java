package cleaningmanager.rest;

import cleaningmanager.domain.Room;
import cleaningmanager.service.RoomService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author awi
 */
@RestController
@RequestMapping(path = "/api/rooms")
public class RoomController {
    
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }
    
    @GetMapping(path = "/one")
    public Room getRoomById() {
        return roomService.getRoomById(1L);
    }
    
    @GetMapping(path = "/all")
    public List<Room> getListofAllRoom() {
        return roomService.getListOfAllRoom();
    }
    
}
