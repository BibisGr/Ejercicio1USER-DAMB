package progresa.ejercicio1b.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import progresa.ejercicio1b.entity.User;
import progresa.ejercicio1b.entity.UserProfile;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface UserRepository
        extends JpaRepository <User, Long>{
    boolean existsById(Long id);
    Optional<User> findById(Long id);
}
