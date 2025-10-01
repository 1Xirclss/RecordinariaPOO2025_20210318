package LaboratorioPOOordinaria.Recuperacion.Controllers;

import LaboratorioPOOordinaria.Recuperacion.Exceptions.ExceptionPeliculaNotFound;
import LaboratorioPOOordinaria.Recuperacion.Models.DTO.PeliculasDTO;
import LaboratorioPOOordinaria.Recuperacion.Services.PeliculasServices;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PeliculasController {

    private PeliculasServices service;

    @GetMapping("/getDataPeliculas")
    private ResponseEntity<List<PeliculasDTO>> getData(){
        List<PeliculasDTO> pelicula = service.getAllCategories();
        if (pelicula == null){
            ResponseEntity.badRequest().body(Map.of(
                    "status", "No hay categorias registradas"
            ));
        }
        return ResponseEntity.ok(pelicula);
    }



    @PostMapping("/newPelicula")
    private ResponseEntity<Map<String, Object>> insertPelicula(@Valid @RequestBody PeliculasDTO json, HttpServletRequest request){
        try{
            PeliculasDTO response =service.insert(json);
            if (response == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "Error", "Inserción incorrecta",
                        "Estatus", "Inserción incorrecta",
                        "Descripción", "Verifique los valores"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "Estado", "Completado",
                    "data", response
            ));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "status", "error",
                            "message", "Error al registrar Pelicula",
                            "detail", e.getMessage()
                    ));
        }
    }



    @DeleteMapping("/deletePelicula/{id}")
    public ResponseEntity<Map<String, Object>> eliminarPelicula(@PathVariable Long id) {
        try {

            if (!service.delete(id)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .header("X-Mensaje-Error", "Categoría no encontrada")
                        .body(Map.of(
                                "error", "Not found",
                                "mensaje", "La categoria no ha sido encontrada",
                                "timestamp", Instant.now().toString()
                        ));
            }


            return ResponseEntity.ok().body(Map.of(
                    "status", "Proceso completado",
                    "message", "Categoría eliminada exitosamente"
            ));

        } catch (Exception e) {

            return ResponseEntity.internalServerError().body(Map.of(
                    "status", "Error",
                    "message", "Error al eliminar la pelicula",
                    "detail", e.getMessage()
            ));
        }
    }





}
