package progresa.ejercicio1b.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import progresa.ejercicio1b.dao.UserProfileRepository;
import progresa.ejercicio1b.dao.UserRepository;
import progresa.ejercicio1b.entity.User;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserProfileRepository userProfileRepository;

    public boolean existsByNickname(String nickname) {
        return userProfileRepository.existsByNickname(nickname);
    }

    public boolean existsById(Long id) {
        return userRepository.existsById(id);
    }
    public List<User> list(){
        return userRepository.findAll();
    }
    //funciones de crear , actualizar y eliminar
    public  void create(User user){
        userRepository.save(user);
    }
    public  void update(User user){
        userRepository.save(user);
    }
    public  void deleteByID(Long id){
        userRepository.deleteById(id);
    }
    public List<User> findAll(){
        return userRepository.findAll();
    }
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }
}
