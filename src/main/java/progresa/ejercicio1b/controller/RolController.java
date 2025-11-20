package progresa.ejercicio1b.controller;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import progresa.ejercicio1b.dao.RolRepository;
import progresa.ejercicio1b.dto.Mensaje;
import progresa.ejercicio1b.dto.RolDTO;
import progresa.ejercicio1b.entity.Rol;
import progresa.ejercicio1b.service.RolService;

@RequestMapping("/api/rol")
@RestController
@CrossOrigin("*")
public class RolController {
    @Autowired
    private RolService rolService;

    @PostMapping("/create")
    public ResponseEntity<Rol> create(
            @RequestBody RolDTO roDTO
    ){
        if (StringUtils.isBlank(roDTO.getNombre())){
            return new ResponseEntity(new Mensaje("el nombre del rol no puede estar vacio"),
                    HttpStatus.BAD_REQUEST);
        }
        if (rolService.rolExists(roDTO.getNombre())){
            return new ResponseEntity(new Mensaje("el nombre del rol ya esta en uso"),
                    HttpStatus.BAD_REQUEST);
        }
        Rol rol = new Rol();
        rol.setNombre(roDTO.getNombre());
        rolService.save(rol);
        return new ResponseEntity(new Mensaje("el rol se ha creado correctamente"),
                HttpStatus.OK);

    }
}
