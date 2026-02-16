package cleaningmanager.service;

import cleaningmanager.domain.Room;
import cleaningmanager.repository.RoomRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author awi
 */
@Service
public class RoomService {
    
    public final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }
    
    public Room getRoomById(Long id) {
        return roomRepository.findById(id).get();
    }
    public List<Room> getListOfAllRoom() {
        return roomRepository.findAll();
    }
    
}
