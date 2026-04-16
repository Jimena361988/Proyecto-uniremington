package Uniremingtonal.parque.model;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data; 

@Entity
@Table(name = "atenciones")
@Data // Esto elimina la necesidad de escribir Getters y Setters manualmente
public class Atencion {

    @Id
    private String id; // UUID generado en el cliente

    private String ciudadano;

    private String servicio; // SALUD, VETERINARIA, JURIDICO , CONTABLE, IGENIERIA , AMBIENTE

    @Column(columnDefinition = "TEXT")
    private String transcripcion;

    private LocalDateTime fecha = LocalDateTime.now();
}

    

