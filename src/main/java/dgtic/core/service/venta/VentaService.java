package dgtic.core.service.venta;

import dgtic.core.model.dto.venta.FormularioItemsDTO;
import dgtic.core.model.dto.venta.VentaDTO;
import dgtic.core.model.dto.venta.VentaDetalleVentaDTO;
import dgtic.core.model.entity.Venta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface VentaService {
    List<VentaDTO> findAll();
    VentaDTO findById(Long id);
    Venta findByIdReturnEntity(Long id);
    VentaDTO save(VentaDTO ventaDTO);
    void deleteById(Long id);
    void registerSale(FormularioItemsDTO formulario);
    Page<VentaDetalleVentaDTO> findDateVenta(LocalDate fechaUno, LocalDate  fechaDos, Pageable pageable);
}
