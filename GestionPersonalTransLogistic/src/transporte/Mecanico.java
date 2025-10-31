package transporte;

public class Mecanico extends Empleado{
    public Mecanico(String nombre, String cedula, String salarioBase, double vehiculosRevisados) {
        super(nombre, cedula, salarioBase);


    }
    @Override
    public String describir(){
        return "Soy un Mecanico";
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
        return getNombre() + "el Mecanico esta trabajando";
    }
    public String trabajar (int horas){
        return getNombre() + " el Mecanico trabajo  " + horas + " horas.";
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


