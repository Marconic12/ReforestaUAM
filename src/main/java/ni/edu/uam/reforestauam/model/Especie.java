package ni.edu.uam.reforestauam.model;

public class Especie {

    private int idEspecie;
    private String nombreComun;
    private String nombreCientifico;
    private double co2AnualKg;
    private double o2AnualKg;
    private String recomendacionesCuidado;
    private String beneficios;

    public Especie() {
    }

    public Especie(int idEspecie, String nombreComun, String nombreCientifico,
                   double co2AnualKg, double o2AnualKg,
                   String recomendacionesCuidado, String beneficios) {
        this.idEspecie = idEspecie;
        this.nombreComun = nombreComun;
        this.nombreCientifico = nombreCientifico;
        this.co2AnualKg = co2AnualKg;
        this.o2AnualKg = o2AnualKg;
        this.recomendacionesCuidado = recomendacionesCuidado;
        this.beneficios = beneficios;
    }

    public int getIdEspecie() {
        return idEspecie;
    }

    public void setIdEspecie(int idEspecie) {
        this.idEspecie = idEspecie;
    }

    public String getNombreComun() {
        return nombreComun;
    }

    public void setNombreComun(String nombreComun) {
        this.nombreComun = nombreComun;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }

    public double getCo2AnualKg() {
        return co2AnualKg;
    }

    public void setCo2AnualKg(double co2AnualKg) {
        this.co2AnualKg = co2AnualKg;
    }

    public double getO2AnualKg() {
        return o2AnualKg;
    }

    public void setO2AnualKg(double o2AnualKg) {
        this.o2AnualKg = o2AnualKg;
    }

    public String getRecomendacionesCuidado() {
        return recomendacionesCuidado;
    }

    public void setRecomendacionesCuidado(String recomendacionesCuidado) {
        this.recomendacionesCuidado = recomendacionesCuidado;
    }

    public String getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(String beneficios) {
        this.beneficios = beneficios;
    }

    @Override
    public String toString() {
        return nombreComun;
    }
}