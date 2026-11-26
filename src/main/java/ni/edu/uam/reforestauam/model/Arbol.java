package ni.edu.uam.reforestauam.model;

import java.time.LocalDate;

public class Arbol {
    private int idArbol;
    private String codigo;
    private int idEspecie;
    private String nombreEspecie;
    private String ubicacion;
    private LocalDate fechaSiembra;
    private String estado;
    private String rutaFoto;
    private String responsable;

    public Arbol() {}

    public int getIdArbol() { return idArbol; }
    public void setIdArbol(int idArbol) { this.idArbol = idArbol; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public int getIdEspecie() { return idEspecie; }
    public void setIdEspecie(int idEspecie) { this.idEspecie = idEspecie; }

    public String getNombreEspecie() { return nombreEspecie; }
    public void setNombreEspecie(String nombreEspecie) { this.nombreEspecie = nombreEspecie; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public LocalDate getFechaSiembra() { return fechaSiembra; }
    public void setFechaSiembra(LocalDate fechaSiembra) { this.fechaSiembra = fechaSiembra; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getRutaFoto() { return rutaFoto; }
    public void setRutaFoto(String rutaFoto) { this.rutaFoto = rutaFoto; }

    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }

    @Override
    public String toString() {
        return codigo + " - " + nombreEspecie + " (" + ubicacion + ")";
    }
}