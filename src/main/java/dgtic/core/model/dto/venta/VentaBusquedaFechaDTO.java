package dgtic.core.model.dto.venta;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VentaBusquedaFechaDTO {
    private LocalDate fechaUno;
    private LocalDate fechaDos;
}
