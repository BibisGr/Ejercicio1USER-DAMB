package progresa.ejercicio1b.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import progresa.ejercicio1b.entity.Post;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByUserId(long id);
}

