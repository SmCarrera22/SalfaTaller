package cl.salfa.SalfaTaller.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "talleres")
public class TallerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private Integer rut;
    private Integer codigoVerificador;
    private String tipo;
    private String direccion;
    private String encargado;
    
}
