package com.daw.parcelas.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity(name = "sensores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Sensor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "La fecha de instalación no puede estar vacía")
    @PastOrPresent(message = "La fecha de instalación no puede ser posterior a hoy")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(nullable = false)
    private LocalDate fechaInstalacion;

    @NotBlank(message = "El modelo no puede estar vacío")
    @Column(nullable = false)
    private String model;

    @NotNull(message = "El tipo sensor no puede estar vacío")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "tipo_sensor")
    private TipoSensor tipo;

    @Column(name = "unidad_medida")
    private String unidadMedida;

    private String estado;

    @Column(nullable = true)
    private Double latitud;

    @Column(nullable = true)
    private Double longitud;

    @NotBlank(message = "El código no puede estar vacío")
    @Size(max = 20, message = "El código no puede tener más de 20 caracteres")
    @Column(nullable = false, unique = true, length = 20)
    private String codigo;

    @NotNull(message = "{sensor.parcela.obligatoria}")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parcela_id", nullable = false)
    private Parcela parcela;


    public void setCodigo(String codigo) {

        if (codigo != null) {

            this.codigo = codigo.toUpperCase();

        } else {

            this.codigo = null;

        }

    }
}