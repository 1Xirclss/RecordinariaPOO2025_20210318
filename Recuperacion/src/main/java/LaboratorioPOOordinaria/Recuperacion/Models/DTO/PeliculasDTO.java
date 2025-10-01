package LaboratorioPOOordinaria.Recuperacion.Models.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDate;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PeliculasDTO {


        private Long idPelicula;

        @NotBlank
        private String Titulo;

        @NotBlank
        private String director;

        @PastOrPresent
        private int anio;

        @NotBlank
        private String genero;

        @NotBlank
            private int duracionMinutos;

        @NotBlank
        private int puntuacion;

}
