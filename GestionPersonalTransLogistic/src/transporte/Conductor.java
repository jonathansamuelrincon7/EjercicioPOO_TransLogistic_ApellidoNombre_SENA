package transporte;

public abstract class Conductor {
    private String nombre;
    private String cedula;
    private double salarioBase;
    private int vehiculosRevisados;


    //Constructor
    public Conductor(String nombre) {
        this.nombre = nombre;
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getcedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = this.cedula;
    }
    //Abstraccion: comportamiento que cada tipo de persona define a su manera
    public abstract String describir();

    //Abstracción y Polimorfismo: cada subclase calcula pago de forma distinta
    public abstract double calcularPago();

    @Override
    public String toString() {
        return  getClass().getSimpleName() + "[nombre=" + nombre + ", cedula=" + cedula + "]" ;}



}
