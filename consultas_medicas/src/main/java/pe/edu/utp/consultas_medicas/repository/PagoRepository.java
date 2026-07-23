package pe.edu.utp.consultas_medicas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.utp.consultas_medicas.model.entity.Pago;

import java.util.List;

public interface PagoRepository extends JpaRepository<Pago, Long> {

    List<Pago> findByCitaId(Long citaId);

    List<Pago> findByCitaMedicoId(Long medicoId);
}

