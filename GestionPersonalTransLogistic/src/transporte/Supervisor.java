package transporte;

public class Supervisor extends Empleado{
    public Supervisor(String nombre, int cedula, double salarioG, double salarioBase, String nombreE) {
        super(nombreE, nombre, salarioBase);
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