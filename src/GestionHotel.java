import java.util.Scanner;

public class GestionHotel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double dIngresosTotales = 0.0;
        int opcionElegida;
        String[] arrTiposHabitacion = {
                "Individual", "Doble", "Suite"
        };
        double[] dPreciosNoche = {
                40.0, 60.0, 90.0
        };
        String[][] matHuespedes = new String[3][4];
        int[][] matTipoHabitacion = {
                {0, 1, 1, 2},
                {0, 0, 1, 2},
                {1, 1, 2, 2}
        };
        int[][] matNochesReservadas = new int[3][4];

        do {
            System.out.println("Selecciona una opción del 1 al 5");
            opcionElegida = sc.nextInt();

            switch (opcionElegida) {
                case 1:
                    registrarEntradaHuesped(sc, matHuespedes, matNochesReservadas);

                    break;
                case 2:
                    dIngresosTotales = registrarSalidaHuesped(sc, matHuespedes, dIngresosTotales, dPreciosNoche, matTipoHabitacion,
                            matNochesReservadas);

                    break;
                case 3:
                    mostrarHabitaciones(matTipoHabitacion, arrTiposHabitacion, dPreciosNoche, matHuespedes);

                    break;
                case 4:
                    resumenHotel(matTipoHabitacion, matHuespedes, dIngresosTotales);

                    break;
                case 5:
                    System.out.println("Apagando programa");
                    System.out.printf("Ingresos totales: %f", dIngresosTotales);
                    break;
            }
            if (opcionElegida < 1 || opcionElegida > 5) {
                System.out.println("Opcion no válida");
            }
        } while (opcionElegida < 5);


}
    public static void registrarEntradaHuesped(Scanner sc, String[][] matHuespedes, int[][] matNochesReservadas) {
        int iCodigo;
        int iPlanta;
        int iPuerta;
        int iNoches;

        do {
            do {
                System.out.println("Dame un código de habitación");
                iCodigo = sc.nextInt();
                sc.nextLine();

                iPlanta = damePlanta(iCodigo);
                iPuerta = damePuerta(iCodigo);

                if (0 > iPlanta || iPlanta > 2 || 0 > iPuerta || iPuerta > 3) {
                    System.out.println("Código inválido");
                }
            } while (0 > iPlanta || iPlanta > 2 || 0 > iPuerta || iPuerta > 3);

            if (matHuespedes[iPlanta][iPuerta] != null) {
                System.out.println("La habitación está ocupada");
            }
        } while (matHuespedes[iPlanta][iPuerta] != null);

        if (matHuespedes[iPlanta][iPuerta] == null) {
            System.out.println("Introduce tu nombre");
            matHuespedes[iPlanta][iPuerta] = sc.nextLine();

            do {
                System.out.println("Cuantas noches quieres alojarte");
                iNoches = sc.nextInt();
            } while (iNoches < 0);

            matNochesReservadas[iPlanta][iPuerta] = iNoches;
        }
    }

    public static double registrarSalidaHuesped(Scanner sc, String[][] matHuespedes, double dIngresosTotales,
                                                double[] dPreciosNoche, int[][] matTipoHabitacion,
                                                int[][] matNochesReservadas) {
        int iCodigo;
        int iPlanta;
        int iPuerta;
        int iNoches;
        double dImporteBase;
        double dImporteTotal;
        int iTipoHabitacion;

        do {
            do {
                System.out.println("Dame un código de habitación");
                iCodigo = sc.nextInt();
                sc.nextLine();

                iPlanta = damePlanta(iCodigo);
                iPuerta = damePuerta(iCodigo);

                if (0 > iPlanta || iPlanta > 2 || 0 > iPuerta || iPuerta > 3) {
                    System.out.println("Código inválido");
                }
            } while (0 > iPlanta || iPlanta > 2 || 0 > iPuerta || iPuerta > 3);

            if (matHuespedes[iPlanta][iPuerta] == null) {
                System.out.println("La habitación no está ocupada");
            }
        } while (matHuespedes[iPlanta][iPuerta] == null);

        iTipoHabitacion = matTipoHabitacion[iPlanta][iPuerta];
        dImporteBase = dPreciosNoche[iTipoHabitacion];
        iNoches = matNochesReservadas[iPlanta][iPuerta];
        dImporteTotal = dImporteBase * iNoches;

        System.out.printf("El nombre del huesped es %s%n", matHuespedes[iPlanta][iPuerta]);
        System.out.printf("El importe total de la estancia es %.2f%n", dImporteTotal);

        vaciarHabitacion(iCodigo, matNochesReservadas, matHuespedes);

        dIngresosTotales += dImporteTotal;
        return dIngresosTotales;
    }

    public static int damePlanta(int iCodigo) {
        return iCodigo / 10;
    }

    public static int damePuerta(int iCodigo) {
        return iCodigo % 10;
    }

    public static void vaciarHabitacion(int iCodigo, int[][] matNochesReservadas, String[][] matHuespedes) {
        int iPlanta;
        int iPuerta;

        iPlanta = damePlanta(iCodigo);
        iPuerta = damePuerta(iCodigo);

        matNochesReservadas[iPlanta][iPuerta] = 0;
        matHuespedes[iPlanta][iPuerta] = null;
    }

    public static void mostrarHabitaciones(int[][] matTipoHabitacion, String[] arrTiposHabitacion,
                                           double[] dPreciosNoche, String[][] matHuespedes) {
        int iTipoHabitacion;
        int iEstado = 0;
        String[] arrEstado = {"Libre", "Ocupada"};

        System.out.println("Habitaciones");
        System.out.println("------------");
        System.out.println();
        for (int iPlanta = 0; iPlanta < 3; iPlanta++) {
            for (int iPuerta = 0; iPuerta < 4; iPuerta++) {
                iTipoHabitacion = matTipoHabitacion[iPlanta][iPuerta];
                if (matHuespedes[iPlanta][iPuerta] != null) {
                    iEstado = 1;
                }
                if (matHuespedes[iPlanta][iPuerta] == null) {
                    iEstado = 0;
                }

                System.out.printf("HABITACIÓN %d%d%n", iPlanta, iPuerta);
                System.out.printf("Tipo: %s%n", arrTiposHabitacion[iTipoHabitacion]);
                System.out.printf("Precio: %.2f%n", dPreciosNoche[iTipoHabitacion]);
                System.out.printf("Estado: %s%n", arrEstado[iEstado]);
                if (iEstado == 1) {
                    System.out.printf("Huesped: %s%n%n", matHuespedes[iPlanta][iPuerta]);
                }
                else {
                    System.out.printf("Huesped: N/A%n%n");
                }
            }
            System.out.println();
        }
    }

    public static void resumenHotel(int[][] matTipoHabitacion, String[][] matHuespedes, double dIngresosTotales) {
        int iHabitacionesTotales = 0;
        int iHabitacionesOcupadas = 0;
        int iHabitacionesLibres;
        double dOcupacion;
        double dOcupacionPorcentaje;

        for (int iPlanta = 0; iPlanta < matTipoHabitacion.length; iPlanta++) {
            for (int iPuerta = 0; iPuerta < matTipoHabitacion[iPlanta].length; iPuerta++) {
                if (matHuespedes[iPlanta][iPuerta] != null) {
                    iHabitacionesOcupadas++;
                }
                iHabitacionesTotales++;
            }
        }

        iHabitacionesLibres = iHabitacionesTotales - iHabitacionesOcupadas;
        dOcupacion = (double) iHabitacionesOcupadas / iHabitacionesTotales;
        dOcupacionPorcentaje = dOcupacion * 100;

        System.out.println("¨º*-._ Resumen Hotel _.-*º¨");
        System.out.println("---------------------------");
        System.out.printf("Habitaciones: %d%n", iHabitacionesTotales);
        System.out.printf("Hab. Ocupadas: %d%n", iHabitacionesOcupadas);
        System.out.printf("Hab. Libres: %d%n", iHabitacionesLibres);
        System.out.printf("%% Ocupacion: %d%%%n", (int) dOcupacionPorcentaje);
        System.out.printf("Ingresos: %.2f%n", dIngresosTotales);

        System.out.println();
    }
}
