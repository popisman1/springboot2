package cleaningmanager.repository;

import cleaningmanager.domain.Room;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author awi
 */
public interface RoomRepository extends JpaRepository<Room, Long>{
    
    public Optional<Room> findByReaderId(int readerId);
    
}
