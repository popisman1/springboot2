package cleaningmanager.rest;

import cleaningmanager.domain.Room;
import cleaningmanager.service.RoomService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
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
    
    @GetMapping(path = "/byreaderid/{readerId}")
    public Room findRoomByReaderId(@PathVariable(name = "readerid") int readerId) {
        return roomService.findRoomByReaderId(readerId);
    }
    
    @PostMapping(path = "")
    public Room saveNewRoom(@RequestBody Room room,
                            @RequestHeader(name = "user-uuid") String userUuid) {
        return roomService.saveNewRoom(room, userUuid);
    }
    
    @GetMapping(path = "/roomId")
    public Room findRoomById(@PathVariable(name = "roomId")Long roomId) {
        return roomService.findRoomById(roomId);
    }
    
    @GetMapping(path = "")
    public List<Room> getListofAllRoom() {
        return roomService.getListOfAllRoom();
    }
    
}
