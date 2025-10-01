package LaboratorioPOOordinaria.Recuperacion.Repositories;

import LaboratorioPOOordinaria.Recuperacion.Entities.PeliculasEntity;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.print.Pageable;
import java.util.List;

public interface PeliculaRepository extends JpaRepository<PeliculasEntity, Long> {
    List<PeliculasEntity> findAll(Pageable pageable);
}
