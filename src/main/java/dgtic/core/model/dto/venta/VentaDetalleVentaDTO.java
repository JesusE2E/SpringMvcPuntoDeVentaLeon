package dgtic.core.model.dto.venta;


import dgtic.core.model.dto.detalleventa.DetalleVentaDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VentaDetalleVentaDTO {
    private String fecha;
    private String total;
    private List<DetalleVentaDTO> detalle;
    private String cliente;
}
