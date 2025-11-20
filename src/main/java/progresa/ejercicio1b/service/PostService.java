package progresa.ejercicio1b.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import progresa.ejercicio1b.dao.PostRepository;
import progresa.ejercicio1b.dao.UserRepository;
import progresa.ejercicio1b.entity.Post;

import java.util.List;

@Service
@Transactional
public class PostService {
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private UserRepository userRepository;

    public List<Post> findAll(){
        return postRepository.findAll();
    }
    public List<Post> findAllById(long userId){
        return postRepository.findByUserId(userId);
    }
//    con esta funcion se encuentra el post
    public boolean findById(long idPost){
        return postRepository.existsById(idPost);
    }
//    guardamos el post creado
    public void save(Post post){
        postRepository.save(post);
    }

    public void deleteById(Post post){
        postRepository.delete(post);
    }
}
