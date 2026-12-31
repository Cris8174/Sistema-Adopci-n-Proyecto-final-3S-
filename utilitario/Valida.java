package adopcion.utilitario;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Valida {
    private static Scanner sc = new Scanner(System.in);

    public static String leerString(String mensaje) {

        String valor;

        do {
            System.out.print(mensaje + ": ");
            valor = sc.nextLine();

            if (valor == null || valor.trim().isEmpty()) {
                System.out.println("Error. El dato no puede estar vacio.");
            }

        } while (valor == null || valor.trim().isEmpty());

        return valor;
    }

    public static int leerEntero(String mensaje) {

        int valor;

        do {

            System.out.print(mensaje + ": ");

            while (!sc.hasNextInt()) {
                System.out.println("Ingrese un numero entero valido.");
                sc.next();
                System.out.print(mensaje + ": ");
            }

            valor = sc.nextInt();
            sc.nextLine();

            if (valor <= 0) {
                System.out.println("El numero debe ser mayor que cero.");
            }

        } while (valor <= 0);

        return valor;
    }

    public static double leerDouble(String mensaje) {

        double valor;

        do {

            System.out.print(mensaje + ": ");

            while (!sc.hasNextDouble()) {
                System.out.println("Ingrese un numero valido.");
                sc.next();
                System.out.print(mensaje + ": ");
            }

            valor = sc.nextDouble();
            sc.nextLine();

            if (valor <= 0) {
                System.out.println("El numero debe ser mayor que cero.");
            }

        } while (valor <= 0);

        return valor;
    }

    public static double leerDoubleDesdeCero(String mensaje) {
        double valor;

        do {
            System.out.print(mensaje + ": ");

            while (!sc.hasNextDouble()) {
                System.out.println("Ingrese un numero valido.");
                sc.next();
                System.out.print(mensaje + ": ");
            }

            valor = sc.nextDouble();
            sc.nextLine();

            if (valor < 0) {
                System.out.println("El numero no puede ser negativo.");
            }

        } while (valor < 0);

        return valor;
    }

    public static String validarRespuestaSiNo(String mensaje) {
        String respuesta;

        do {
            System.out.println(mensaje);
            respuesta = leerString(mensaje).trim();

            if (!respuesta.equalsIgnoreCase("si") && !respuesta.equalsIgnoreCase("no")) {
                System.out.println("Ingrese lo solicitado (si/no).");
            }

        } while (!respuesta.equalsIgnoreCase("si") && !respuesta.equalsIgnoreCase("no"));

        return respuesta;
    }

    public static String leerDiezDigitos(String mensaje) {
        String valor;

        do {
            System.out.print(mensaje + ": ");
            valor = sc.nextLine();

            if (valor == null || valor.trim().isEmpty()) {
                System.out.println("Error: El dato no puede estar vacío.");

            } else if (!valor.matches("[0-9]{10}")) {
                System.out.println("Error: Debe ingresar exactamente 10 dígitos numéricos.");
            }

        } while (valor == null || valor.trim().isEmpty() || !valor.matches("[0-9]{10}"));

        return valor;
    }

    public static String validacedula(String mensaje) {
        String valor;
        int pro;
        int tre;
        boolean ult;

        do {
            System.out.print(mensaje + ": ");
            valor = sc.nextLine();
            int posicion;
            int suma1=0;
            int suma2=0;
            ult=true;

            if (valor == null || valor.trim().isEmpty()) {
                System.out.println("Error: El dato no puede estar vacío.");}
            else if (!valor.matches("[0-9]{10}")) {
                System.out.println("Error: Debe ingresar exactamente 10 dígitos numéricos.");}
            else { pro = Integer.parseInt(valor.substring (0, 2));
                tre = Integer.parseInt(valor.substring (2, 3));
                if(pro<1|| pro>24){
                    System.out.println("Error: Los primeros numeros deben corresponder al numero de una provincia del Ecuador");}
                if(tre<6){
                    System.out.println("Error: El numero deben ser un numero entre 0 o 6");
                    System.out.println("Solo se acepta las personas naturales");}
                for (int i = 0; i < 10; i=i+2) {
                    posicion=Integer.parseInt(valor.substring (i, i+1));
                    posicion=posicion*2;
                    if (posicion>9){
                        posicion=posicion-9;
                    }
                    suma1+=posicion;}
                for (int i = 1; i < 10; i=i+2) {
                    posicion=Integer.parseInt(valor.substring (i, i+1));
                    suma2+=posicion;}
                int resultado=10-((suma1+suma2)%10);
                if (resultado==10){
                    resultado=0;}
                if (resultado!=Integer.parseInt(valor.substring (9))){
                    ult=false;}
            }

        } while (valor == null || valor.trim().isEmpty() || !valor.matches("[0-9]{10}")||pro<1|| pro>24||tre<6||!ult);
        return valor;
    }

    public static int leerIntervalo(String mensaje, int minimo, int maximo) {
        int valor;

        do {
            System.out.print(mensaje + ": ");

            while (!sc.hasNextInt()) {
                System.out.println("Error: Ingrese un número entero válido.");
                sc.next();
                System.out.print(mensaje + ": ");
            }

            valor = sc.nextInt();
            sc.nextLine();

            if (valor < minimo || valor > maximo) {
                System.out.println("Error: El número debe estar entre " + minimo + " y " + maximo + ".");
            }

        } while (valor < minimo || valor > maximo);

        return valor;
    }

    public static String leerObservaciones(String mensaje) {
        String valor;

        do {
            System.out.print(mensaje + ": ");
            valor = sc.nextLine();

            if (valor == null || valor.trim().isEmpty()) {
                System.out.println("Error: La observación no puede estar vacía.");

            } else {

                if (valor.length() > 150) {
                    System.out.println("Error: La observación supera el límite de 150 caracteres.");
                }
            }

        } while (valor == null || valor.trim().isEmpty() || valor.length() > 150);

        return valor;
    }
}
