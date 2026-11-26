package ni.edu.uam.reforestauam.model;

import java.time.LocalDate;

public class Mantenimiento {
    private int idMantenimiento;
    private int idArbol;
    private LocalDate fecha;
    private String tipoActividad;
    private double alturaCm;
    private String observaciones;
    private String responsable;

    public Mantenimiento() {}

    public int getIdMantenimiento() { return idMantenimiento; }
    public void setIdMantenimiento(int idMantenimiento) { this.idMantenimiento = idMantenimiento; }

    public int getIdArbol() { return idArbol; }
    public void setIdArbol(int idArbol) { this.idArbol = idArbol; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getTipoActividad() { return tipoActividad; }
    public void setTipoActividad(String tipoActividad) { this.tipoActividad = tipoActividad; }

    public double getAlturaCm() { return alturaCm; }
    public void setAlturaCm(double alturaCm) { this.alturaCm = alturaCm; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }
}