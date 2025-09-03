package gestion.universidad;

public class FechaNacimiento {
    private int dia;
    private int mes;
    private int anio;

    public FechaNacimiento(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    @Override
    public String toString() {
        return dia + "/" + mes + "/" + anio;
    }
}
