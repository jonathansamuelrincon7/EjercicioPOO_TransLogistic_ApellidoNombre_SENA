package transporte;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)){
            System.out.println("Ingrese el nombre del conductor: ");
            String nombreE = sc.nextLine();
            System.out.println("Ingrese la cedula del conductor: ");
            String cedulaE = sc.nextLine();
            System.out.println("Ingrese el salario base del conductor: ");
            double salarioE = Double.parseDouble(sc.nextLine());

            Empleado e1 = new Empleado(nombreE, cedulaE, salarioE);


            System.out.println("Ingrese el nombre del mecanico");
            String nombreM = sc.nextLine();
            System.out.println("Ingrese la placa de el vehiculo");
            String placaM = sc.nextLine();
            System.out.println("Ingrese la cedula del mecanico");
            String cedulaM = sc.nextLine();
            System.out.println("Ingrese el salario base del mecanico");
            double salarioM = Double.parseDouble(sc.nextLine());

            Mecanico m1 = new Mecanico(nombreM, placaM, cedulaM, salarioM);



            System.out.println("Ingrese nombre del supervisor: ");
            String nombreG = sc.nextLine();
            System.out.println("Ingrese la cedula del supervisor: ");
            int cedulaG = Integer.parseInt(sc.nextLine());
            System.out.println("Ingrese el salario base del supervisor: ");
            double salarioG = Double.parseDouble(sc.nextLine());
            System.out.println("Ingrese el numero de empleados a cargo del supervisor: ");
            int numEmp = Integer.parseInt(sc.nextLine());

            Supervisor g1 = new Supervisor(nombreG, cedulaG, salarioG, numEmp, nombreE);



            //toString
            System.out.println(e1.toString());
            System.out.println(g1.toString());
            System.out.println(m1.toString());

            //Polimorfismo: referencia base
            Conductor[] personas = new Conductor[0];
            for (Conductor p : personas){
                System.out.println(p.describir());
                System.out.println("Pago= " + p.calcularPago());
            }

            //Sobrecarga de Empleado
            System.out.println("Ingrese bono para el empleado: ");
            double bonoE = Double.parseDouble(sc.nextLine());
            System.out.println("Pago empleado con bono: " + e1.calcularPago(bonoE));

            //Sobrecarga y sobrescritura en Gerente
            System.out.println(g1.trabajar());
            System.out.println("Ingrese horas trabajadas del gerente: ");
            int horasG = Integer.parseInt(sc.nextLine());
            System.out.println(g1.trabajar(horasG));

            System.out.println("Ingrese bono variable para el gerente:");
            double bonoVar = Double.parseDouble(sc.nextLine());
            System.out.println("Ingrese bono de liderazgo para el gerente:");
            double bonoLider = Double.parseDouble(sc.nextLine());


            //Interfaz y reporte
            System.out.println(((Reportable)e1).generarReporte());
            System.out.println("¿Gerente implementa Reportable? " + (g1 instanceof Reportable));
        }
    }
}


