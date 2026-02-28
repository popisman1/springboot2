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
    public final EmployeeService employeeService;

    public RoomService(RoomRepository roomRepository, EmployeeService employeeService) {
        this.roomRepository = roomRepository;
        this.employeeService = employeeService;
    }

    public Room findRoomByReaderId(int readerId) {
        return roomRepository.findByReaderId(readerId).get();
    }

    public Room saveNewRoom(Room newRoom, String userUuid) {
        if (employeeService.isAdmin(userUuid)) {
            return roomRepository.save(newRoom);
        } else {
            throw new SecurityException("Access denied for operation, no admin rights");
        }
    }

    public Room findRoomById(Long id) {
        return roomRepository.findById(id).get();
    }

    public List<Room> getListOfAllRoom() {
        return roomRepository.findAll();
    }
}
