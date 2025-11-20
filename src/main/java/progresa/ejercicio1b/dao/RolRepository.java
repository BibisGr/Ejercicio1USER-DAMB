package progresa.ejercicio1b.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import progresa.ejercicio1b.entity.Rol;

import java.util.Optional;

public interface RolRepository extends JpaRepository<Rol, Long> {
   boolean existsByRol(String nombre);
   Optional<Rol> findByRol(String nombre);
}
