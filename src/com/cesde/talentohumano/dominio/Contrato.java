package src.com.cesde.talentohumano.dominio;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Contrato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String tipoContrato;

    @ManyToOne
    private Empleado empleado;

    @ManyToOne
    private Puesto puesto;

    // Getters y Setters
}

