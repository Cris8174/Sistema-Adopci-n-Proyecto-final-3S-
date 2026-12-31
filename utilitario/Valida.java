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
            respuesta = leerString(mensaje).trim();
            if (respuesta.equalsIgnoreCase("sí")) {
                respuesta = "si";
            }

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

    public static boolean esCedulaValida(String cedula) {
        if (cedula== null || !cedula.matches("[0-9]{10}")) {
            return false;
        }

        int provincia = Integer.parseInt(cedula.substring(0, 2));
        if ((provincia < 1 || provincia > 24) && provincia != 30) {
            return false;
        }
        if (cedula.charAt(2) > '5') {
            return false;
        }

        int suma = 0;
        for (int i = 0; i < 9; i++) {
            int digito = cedula.charAt(i) - '0';
            if (i % 2 == 0) {
                digito = digito * 2;
                if (digito > 9) {
                    digito = digito - 9;
                }
            }
            suma += digito;
        }
        int verificador = (10 - suma % 10) % 10;
        return verificador == cedula.charAt(9) - '0';
    }

    public static String leerCedula(String mensaje) {
        String cedula = leerDiezDigitos(mensaje);
        while (!esCedulaValida(cedula)) {
            System.out.println("Error: La cédula no es válida. Revise los números ingresados.");
            cedula = leerDiezDigitos(mensaje);
        }
        return cedula;
    }

    public static String leerTelefono(String mensaje) {
        String telefono = leerDiezDigitos(mensaje);
        while (!telefono.startsWith("09")) {
            System.out.println("Error: El teléfono celular debe empezar con 09.");
            telefono = leerDiezDigitos(mensaje);
        }
        return telefono;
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

    public static LocalDate leerFecha(String mensaje,int mes) {
        while (true) {
            try {
                LocalDate fecha=LocalDate.parse(leerString(mensaje).trim());
                LocalDate hoy=LocalDate.now();
                if (!fecha.isBefore(hoy)&&!fecha.isAfter(hoy.plusMonths(mes))) {
                    return fecha;}
                System.out.println("Error: Fecha no válida. Fecha pasada o muy lejana");
            } catch (DateTimeParseException e) {
                System.out.println("Error: Fecha no válida. Use el formato AAAA-MM-DD, por ejemplo 2027-05-20.");
            }
        }
    }
}
