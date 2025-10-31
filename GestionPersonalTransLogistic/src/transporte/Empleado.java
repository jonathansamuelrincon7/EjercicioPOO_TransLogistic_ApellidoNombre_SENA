package transporte;

public class Empleado extends Conductor implements Reportable{

    double salarioBase;

    //Constructores sobrecargados

    public Empleado(String nombreE, String nombre, double salarioBase) {
        super(nombre);
        this.salarioBase = salarioBase;
    }

    //Encapsulación
    public Empleado(String nombre, String cedula, String salarioBase){
        super(nombre);
        this.salarioBase = 0;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    @Override
    public String describir(){
        return "Soy un empleado";
    }

    //Polimorfismo: implementación concreta
    @Override
    public double calcularPago(){
        return salarioBase;
    }
    public double calcularPago(double bono){
        return salarioBase + bono;
    }

    public String trabajar(){
        return getNombre() + "el conductor esta trabajando";
    }
    public String trabajar (int horas){
        return getNombre() + " el conductor trabajo  " + horas + " horas.";
    }

    @Override
    public String generarReporte(){
        return "Reporte Empleado: nombre=" + getNombre()
                + ", cedula=" + getcedula()
                + ", salarioBase=" + salarioBase;
    }

    public String toString (){
        return super.toString() + "\nSalario Base: " + salarioBase;
    }


}
