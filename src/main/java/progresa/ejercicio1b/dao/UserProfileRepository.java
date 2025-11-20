package progresa.ejercicio1b.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import progresa.ejercicio1b.entity.UserProfile;

public interface UserProfileRepository
        extends JpaRepository<UserProfile,Long> {
    boolean existsByNickname(String nickname);
    boolean existsById(Long id);
}
