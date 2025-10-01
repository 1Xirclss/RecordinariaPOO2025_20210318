package LaboratorioPOOordinaria.Recuperacion.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Table(name = "PELICULAS")

public class PeliculasEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_peliculas_id")
    @SequenceGenerator(sequenceName = "seq_peliculas_id", name = "seq_peliculas_id", allocationSize = 1)
    @Column(name = "ID")
    private Long idPelicula;

    @Column(name = "TITULO")
    private String Titulo;

    @Column(name = "DIRECTOR")
    private String director;

    @Column(name = "AÑO")
    private int anio;

    @Column(name = "GENERO")
    private String genero;

    @Column(name = "DURACION_MINUTOS")
    private int duracionMinutos;

    @Column(name = "PUNTUACION")
    private int puntuacion;

}
