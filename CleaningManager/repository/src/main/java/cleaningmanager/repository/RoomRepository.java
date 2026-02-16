package cleaningmanager.repository;

import cleaningmanager.domain.Room;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author awi
 */
public interface RoomRepository extends JpaRepository<Room, Long>{
    
}
