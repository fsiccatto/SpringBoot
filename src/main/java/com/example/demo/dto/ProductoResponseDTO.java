package com.example.demo.dto;

import com.example.demo.model.Categoria;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Representa la información completa de un producto retornada por la API")
public class ProductoResponseDTO {

    @Schema(description = "Identificador único del producto", example = "1")
    private Long id;

    @Schema(description = "Nombre del producto", example = "Auriculares Bluetooth JBL Tune 510BT")
    private String nombre;

    @Schema(description = "Descripción del producto", example = "Auriculares inalámbricos con cancelación de ruido")
    private String descripcion;

    @Schema(description = "Precio actual del producto", example = "15999.99")
    private Double precio;

    @Schema(description = "Cantidad disponible en stock", example = "25")
    private Integer stock;

    @Schema(description = "Categoría del producto", example = "ELECTRONICA")
    private Categoria categoria;

    // Getters y Setters


}
