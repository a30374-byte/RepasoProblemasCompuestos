import java.util.Scanner;

public class ConectaCuatro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] tablero = new char[6][7];
        int i = 5;
        int iColumna;
        int fila;

        System.out.println("BIENVENIDO A CONECTA CUATRO!");
        System.out.println();

        inicializarTablero(tablero);
        mostrarTablero(tablero);

        do {
            do {
                do {
                    do {
                        System.out.println("Elige la columna donde colocar tu ficha (1 a 7)");
                        iColumna = sc.nextInt() - 1;
                    } while (iColumna < 0 || iColumna > 6);
                } while (!comprobarColumna(tablero, iColumna, i));

                fila = introducirFichaO(sc, tablero, iColumna, i);
                mostrarTablero(tablero);
            } while (!comprobarVictoria(tablero, fila, iColumna, 'O'));
            do {
                do {
                    do {
                        System.out.println("Elige la columna donde colocar tu ficha (1 a 7)");
                        iColumna = sc.nextInt() - 1;
                    } while (iColumna < 0 || iColumna > 6);
                } while (!comprobarColumna(tablero, iColumna, i));
                fila = introducirFichaX(sc, tablero, iColumna, i);
                mostrarTablero(tablero);
            } while (!comprobarVictoria(tablero, fila, iColumna, 'X'));

            iColumna = 0;
        } while (!comprobarEmpate(tablero, iColumna));
    }

    public static void inicializarTablero(char[][] tablero) {
        System.out.println("Cargando...");
        for (int iPosFila = 0; iPosFila < tablero.length; iPosFila++) {
            for (int iPosColumna = 0; iPosColumna < tablero[iPosFila].length; iPosColumna++) {
                tablero[iPosFila][iPosColumna] = '-';
            }
        }

        System.out.println("Tablero inicializado");
        System.out.println();
        System.out.println();
    }
    public static void mostrarTablero(char[][] tablero) {
        System.out.println("TABLERO UPDATE!");
        System.out.println();

        for (int iPosFila = 0; iPosFila < tablero.length; iPosFila++) {
            for (int iPosColumna = 0; iPosColumna < tablero[iPosFila].length; iPosColumna++) {
                System.out.printf("%c ", tablero[iPosFila][iPosColumna]);
            }
            System.out.println();
        }
    }

    public static boolean comprobarColumna(char[][] tablero, int iColumna, int i) {
        if (i < 0) {
            System.out.println("La columna está llena");
            return false;
        }
        if (tablero[i][iColumna] == '-') {
            return true;
        }
        else {
            return comprobarColumna(tablero, iColumna, i - 1);
        }
    }

    public static boolean comprobarEmpate(char[][] tablero, int iColumna) {

        if (tablero[5][iColumna] == '-') {
            return false;
        }

        if (iColumna < 6) {
            return comprobarEmpate(tablero, iColumna + 1);
        }

        return true;
    }

    public static boolean comprobarVictoria(char[][] tablero, int fila, int columna, char ficha) {
        if (comprobarHorizontal(tablero, fila, columna, ficha) >= 4) {
            return true;
        }

        return false;
    }

    public static int comprobarHorizontal(char[][] tablero, int fila, int columna, char ficha) {
        int total = 1;
        total += comprobarIzquierda(tablero, fila, columna - 1, ficha);
        total += comprobarDerecha(tablero, fila, columna + 1, ficha);
        return total;
    }

    public static int comprobarIzquierda(char[][] tablero, int fila, int columna, char ficha) {
        if (columna >= 0 && tablero[fila][columna] == ficha) {
            return 1 + comprobarIzquierda(tablero, fila, columna - 1, ficha);
        } else {
            return 0;
        }
    }

    public static int comprobarDerecha(char[][] tablero, int fila, int columna, char ficha) {
        if(columna <= 6 && tablero[fila][columna] == ficha) {
            return 1 + comprobarDerecha(tablero, fila, columna + 1, ficha);
        } else {
            return 0;
        }
    }
    public static int introducirFichaO(Scanner sc, char[][] tablero, int iColumna, int i) {
        if (tablero[i][iColumna] == '-') {
            tablero[i][iColumna] = 'O';
            return i;
        }
        else {
            return introducirFichaO(sc, tablero, iColumna,i - 1);
        }
    }

    public static int introducirFichaX(Scanner sc, char[][] tablero, int iColumna, int i) {
        if (tablero[i][iColumna] == '-') {
            tablero[i][iColumna] = 'X';
            return i;
        }
        else {
            return introducirFichaX(sc, tablero, iColumna,i - 1);
        }
    }
}
