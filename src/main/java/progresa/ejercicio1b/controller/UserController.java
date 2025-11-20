package progresa.ejercicio1b.controller;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import progresa.ejercicio1b.dto.Mensaje;
import progresa.ejercicio1b.dto.PostDTO;
import progresa.ejercicio1b.dto.UserDTO;
import progresa.ejercicio1b.entity.Post;
import progresa.ejercicio1b.entity.Rol;
import progresa.ejercicio1b.entity.User;
import progresa.ejercicio1b.entity.UserProfile;
import progresa.ejercicio1b.service.PostService;
import progresa.ejercicio1b.service.RolService;
import progresa.ejercicio1b.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {
    @Autowired
    UserService userService;
    @Autowired
    private PostService postService;
    @Autowired
    private List list;
    @Autowired
    private RolService  rolService;

    @GetMapping("lista")
    public ResponseEntity<List<User>> List(){
        List<User> list = userService.list();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @PostMapping("/create")
    public  ResponseEntity<?> create(
            @RequestBody UserDTO userDTO
    ){
        if (StringUtils.isBlank(userDTO.getNombre())) {
            return new ResponseEntity<>(
                    new Mensaje("el nombre no puede estar vacio"),
                    HttpStatus.BAD_REQUEST
            );
        }
        if (StringUtils.isBlank(userDTO.getNickname())) {
            return new ResponseEntity<>(
                    new Mensaje("el nickname no puede estar vacio"),
                    HttpStatus.BAD_REQUEST
            );
        }
        if(userService.existsByNickname(userDTO.getNickname())){
            return new ResponseEntity<>(
                    new Mensaje("el nickname ya esta en uso"),
                    HttpStatus.BAD_REQUEST
            );
        }
        if(!StringUtils.isAllLowerCase(userDTO.getNickname())){
            return new ResponseEntity<>(
                    new Mensaje("el nickname debe estar todo en minuscula"),
                    HttpStatus.BAD_REQUEST
            );
        }

        if (!rolService.rolExists(userDTO.getRol())) {
            return new ResponseEntity<>(
                    new Mensaje("rol no existe"),
                    HttpStatus.BAD_REQUEST
            );
        }

        Rol rol = rolService.getRol(userDTO.getRol()).get();
        User user = new User();
        user.setNombre(userDTO.getNombre());
        user.setRol(rol);

        UserProfile userProfile = new UserProfile();
        userProfile.setNickname(userDTO.getNickname());

        user.setUserProfile(userProfile);
        userService.create(user);

        return new ResponseEntity<>(
                new Mensaje("Usuario creado correctamente"),
                HttpStatus.OK);

    }

    @PutMapping("/update")
    public  ResponseEntity<?> update(
            @RequestBody UserDTO userDTO,
            @PathVariable Long id){
        if (StringUtils.isBlank(userDTO.getNombre())) {
            return new ResponseEntity<>(
                    new Mensaje("el nombre no puede estar vacio"),
                    HttpStatus.BAD_REQUEST
            );
        }
        if (StringUtils.isBlank(userDTO.getNickname())) {
            return new ResponseEntity<>(
                    new Mensaje("el nickname no puede estar vacio"),
                    HttpStatus.BAD_REQUEST
            );
        }
        if(userService.existsByNickname(userDTO.getNickname())){
            return new ResponseEntity<>(
                    new Mensaje("el nickname ya esta en uso"),
                    HttpStatus.BAD_REQUEST
            );
        }
        if(!StringUtils.isAllLowerCase(userDTO.getNickname())){
            return new ResponseEntity<>(
                    new Mensaje("el nickname debe estar todo en minuscula"),
                    HttpStatus.BAD_REQUEST
            );
        }
        User user = userService.findById(id).get();
        user.setNombre(userDTO.getNombre());
        user.getUserProfile().setNickname(userDTO.getNickname());

        userService.update(user);
        return new ResponseEntity<>(
                new Mensaje("Usuario actualizado correctamente"),
                HttpStatus.OK);

    }

    @PostMapping("/{id}/post/create")
    public ResponseEntity<?> createPost(
            @PathVariable Long id,
            @RequestBody PostDTO postDTO
            ){
//        comprobar si el usuario que haece el pos existe
        if (!userService.existsById(id)){
            new ResponseEntity<>(new Mensaje("el usuario no existe"),
                    HttpStatus.BAD_REQUEST);
        }
        if (StringUtils.isBlank(postDTO.getTitulo())){
            new ResponseEntity<>(new Mensaje("el titulo del post no puede estar vacio"),
                    HttpStatus.BAD_REQUEST);
        }
        if (StringUtils.isBlank(postDTO.getContenido())){
            new ResponseEntity<>(new Mensaje("el contenido del post no puede estar vacio"),
                    HttpStatus.BAD_REQUEST);
        }
        Post post = new Post();
        post.setUser(userService.findById(id).get());
        post.setTitulo(postDTO.getTitulo());
        post.setContenido(postDTO.getContenido());

        postService.save(post);
        return new ResponseEntity<>(new Mensaje("el post ha sido creado satisfactoriamente"),
                HttpStatus.OK);
    }

    @GetMapping("/{id}/post")
    public  ResponseEntity<?> getPosts(
            @PathVariable Long id
    )
    {
        if(!userService.existsById(id)){
            new ResponseEntity<>(new Mensaje("el usuario no existe"),
                    HttpStatus.BAD_REQUEST);
        }
        List<Post> posts = postService.findAllById(id);
        return new ResponseEntity<>(posts, HttpStatus.OK);
    }
}
