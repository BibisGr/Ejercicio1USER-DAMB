package progresa.ejercicio1b.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "posts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "titulo")
    private String titulo;

    @Column(name = "contenido")
    private String contenido;

    @ManyToOne
    @JoinColumn(name = "user_id",  nullable = false)
    @JsonBackReference
    private User user;
}
