package progresa.ejercicio1b.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import progresa.ejercicio1b.entity.Post;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private String nombre;
    private String nickname;
    private Set<Post> posts;
    private String rol;
}
//Estructura a mandar por el body de la peticion post
//{
//    "nombre": "Jose Luis Glez Perez"
//    "nickname": "Joselu93"
//    "post": {
//              {
//                  id:1
//                  titulo:"nchfahjhgsc"
//                  contenido: "jgcjgcmmvcm"
//               },
//        },
//      "rol": "admin"
// }

//public class UserDTO {
//    private String nombre;
//    private UserProfile userprofile;
//}
//Estructura a mandar por el body de la peticion post
//{
//    "nombre": "Jose Luis Glez Perez"
//    "userProfile": {
//            "nickname":"Joselu93"
//    }
// }
