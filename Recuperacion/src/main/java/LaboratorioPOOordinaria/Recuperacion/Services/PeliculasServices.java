package LaboratorioPOOordinaria.Recuperacion.Services;

import LaboratorioPOOordinaria.Recuperacion.Entities.PeliculasEntity;
import LaboratorioPOOordinaria.Recuperacion.Exceptions.ExceptionPeliculaNotFound;
import LaboratorioPOOordinaria.Recuperacion.Models.DTO.PeliculasDTO;
import LaboratorioPOOordinaria.Recuperacion.Repositories.PeliculaRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class PeliculasServices {

    @Autowired
    private PeliculaRepository repo;



    public List<PeliculasDTO> getAllCategories(){
        List<PeliculasEntity> pageEntity = repo.findAll();
        return pageEntity.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public PeliculasDTO insert(@Valid PeliculasDTO jsonData) {
        if (jsonData == null){
            throw new IllegalArgumentException("La pelicula no puede ser nula");
        }
        try {
            PeliculasEntity categoryEntity = convertirAEntity(jsonData);
            PeliculasEntity categorySave = repo.save(categoryEntity);
            return convertirADTO(categorySave);
        }catch (Exception e){
            log.error("Error al registrar pelicula: " + e.getMessage());
            throw new ExceptionPeliculaNotFound("Error al registrar la Pelicula: " + e.getMessage());
        }
    }


    public PeliculasDTO update(Long id, @Valid PeliculasEntity jsonDTO) {
        if (jsonDTO == null){
            throw new IllegalArgumentException("La categoria no puede ser nula");
        }
        //1. Verificar la existencia del usuario
        PeliculasEntity peliculaData = repo.findById(id).orElseThrow(()-> new ExceptionPeliculaNotFound("Categoría no encontrada"));
        //2. Actualizar campos
        peliculaData.setTitulo(jsonDTO.getTitulo());
        peliculaData.setGenero(jsonDTO.getGenero());
        //3. Actualizar registro
        PeliculasEntity categoryUpdate = repo.save(peliculaData);
        //4. Retonar y convertir a DTO
        return convertirADTO(categoryUpdate);
    }

    public boolean delete(Long id) {
        try{
            //1. Verificar la existencia de la pelicula
            PeliculasEntity objEntity = repo.findById(id).orElse(null);
            //2. Si el objeto existe se procede a eliminar
            if (objEntity != null){
                repo.deleteById(id);
                return true;
            }
            return false;
        }catch (EmptyResultDataAccessException e){
            throw new EmptyResultDataAccessException("No se encontró pelicula con ID: "+id,1);
        }
    }

    private PeliculasDTO convertirADTO(PeliculasEntity objEntity) {
        PeliculasDTO dto = new PeliculasDTO();
        dto.setIdPelicula(objEntity.getIdPelicula());
        dto.setTitulo(objEntity.getTitulo());
        dto.setGenero(objEntity.getGenero());
        dto.setAnio(objEntity.getAnio());
        dto.setDuracionMinutos(objEntity.getDuracionMinutos());
        dto.setPuntuacion(objEntity.getPuntuacion());
        return dto;
    }

    private PeliculasEntity convertirAEntity(@Valid PeliculasDTO json) {
        PeliculasEntity objEntity = new PeliculasEntity();
        objEntity.setIdPelicula(json.getIdPelicula());
        objEntity.setTitulo(json.getTitulo());
        objEntity.setGenero(json.getGenero());
        objEntity.setDirector(json.getDirector());
        objEntity.setDuracionMinutos(json.getDuracionMinutos());
        objEntity.setPuntuacion(json.getPuntuacion());
        objEntity.setAnio(json.getAnio());
        return objEntity;
    }

    public Page<PeliculasDTO> getAllCategories(int page, int size) {
        Pageable pageable = PageRequest.of(page, size); //linea 1
        Page<PeliculasEntity> pageEntity = repo.findAll(pageable); // linea 2
        return pageEntity.map(this::convertirADTO);
    }




}
