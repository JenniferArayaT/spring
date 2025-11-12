package com.utn.productos.dto;

import com.utn.productos.model.Categoria;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProductoDTO {

    @NotBlank
    @Size(min = 3, max = 100)
    private String nombre;

    @Size(max = 500)
    private String descripcion;

    @NotNull
    @Min(1)
    private Double precio;

    @NotNull
    @Min(0)
    private Integer stock;

    @NotNull
    private Categoria categoria;
}
