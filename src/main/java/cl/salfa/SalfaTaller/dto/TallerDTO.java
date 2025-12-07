package cl.salfa.SalfaTaller.dto;

import lombok.Data;

@Data
public class TallerDTO {

    private Integer id;
    private String nombre;
    private Integer rut;
    private Integer codigoVerificador;
    private String tipo;
    private String direccion;
    private String encargado;
    
}
