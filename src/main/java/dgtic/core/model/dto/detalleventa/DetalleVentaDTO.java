package dgtic.core.model.dto.detalleventa;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetalleVentaDTO {
    private String productoNombre;
    private String cantidad;
    private String precioUnitario;
}
