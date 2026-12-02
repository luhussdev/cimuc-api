package cl.cimuc.cimucapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "proyectos")
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String areaTematica;
    @Column(length = 1000)
    private String descripcion;
    private String investigadorPrincipal;
    private String estado;
    private String institucionFinanciadora;

    public Proyecto() {}

    public Proyecto(String titulo, String areaTematica, String descripcion, String investigadorPrincipal, String estado, String institucionFinanciadora) {
        this.titulo = titulo;
        this.areaTematica = areaTematica;
        this.descripcion = descripcion;
        this.investigadorPrincipal = investigadorPrincipal;
        this.estado = estado;
        this.institucionFinanciadora = institucionFinanciadora;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAreaTematica() { return areaTematica; }
    public void setAreaTematica(String areaTematica) { this.areaTematica = areaTematica; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getInvestigadorPrincipal() { return investigadorPrincipal; }
    public void setInvestigadorPrincipal(String investigadorPrincipal) { this.investigadorPrincipal = investigadorPrincipal; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getInstitucionFinanciadora() { return institucionFinanciadora; }
    public void setInstitucionFinanciadora(String institucionFinanciadora) { this.institucionFinanciadora = institucionFinanciadora; }
}
