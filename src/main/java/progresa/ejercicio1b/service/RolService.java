package progresa.ejercicio1b.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import progresa.ejercicio1b.dao.RolRepository;
import progresa.ejercicio1b.entity.Rol;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RolService {
    @Autowired
    private RolRepository rolRepository;

    public  boolean rolExists(String nombre){
        return rolRepository.existsByRol(nombre);
    }

    public void save(Rol rol){
        rolRepository.save(rol);
    }

    public Optional<Rol> getRol(String nombre){
        return rolRepository.findByRol(nombre);
    }

    public List<Rol> getRols(){
        return rolRepository.findAll();
    }
}
