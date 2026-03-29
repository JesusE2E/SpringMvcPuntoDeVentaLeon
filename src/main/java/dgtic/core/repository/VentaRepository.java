package dgtic.core.repository;

import dgtic.core.model.dto.venta.VentaDetalleVentaDTO;
import dgtic.core.model.entity.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface VentaRepository extends JpaRepository<Venta,Long> {
    @Query(value="SELECT a FROM Venta a WHERE a.fecha BETWEEN ?1 AND ?2 ORDER BY a.fecha ASC")
    List<Venta> findDateVenta(LocalDate fechaUno, LocalDate  fechaDos);
}
