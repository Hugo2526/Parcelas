package com.daw.parcelas.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "parcela")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Parcela {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "El ubicacion no puede estar vacío")
    @Column(nullable = false)
    private String ubicacion;

    @NotNull(message = "superficie no puede estar vacío")
    @Column(nullable = false)
    private Double superficie;

    @NotNull(message = "El tipo cultivo no puede estar vacío")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "tipo_cultivo")
    private TipoCultivo tipoCultivo;
}
