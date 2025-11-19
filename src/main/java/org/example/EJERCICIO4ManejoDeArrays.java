import java.util.InputMismatchException;
import java.util.Scanner;

public class EJERCICIO4ManejoDeArrays {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            String[] opciones = {"piedra", "papel", "tijera"};
            int rondas = 5;
            int puntosUsuario = 0;
            int puntosMaquina = 0;

            for (int i = 1; i <= rondas; i++) {

                System.out.println("\n--- RONDA " + i + " ---");
                System.out.print("Elige piedra, papel o tijera: ");
                String usuario = scanner.next().toLowerCase();

                // Validar entrada
                if (!usuario.equals("piedra") &&
                        !usuario.equals("papel") &&
                        !usuario.equals("tijera")) {
                    System.out.println("Opción no válida. Ronda repetida.");
                    i--;
                    continue;
                }

                // Elección aleatoria de la máquina
                String maquina = opciones[(int)(Math.random() * 3)];
                System.out.println("La máquina eligió: " + maquina);

                // Determinar ganador de la ronda
                if (usuario.equals(maquina)) {
                    System.out.println("Empate. No suma nadie.");
                }
                else if (
                        (usuario.equals("piedra") && maquina.equals("tijera")) ||
                                (usuario.equals("papel") && maquina.equals("piedra")) ||
                                (usuario.equals("tijera") && maquina.equals("papel"))
                ) {
                    System.out.println("Ganas la ronda.");
                    puntosUsuario++;
                } else {
                    System.out.println("La máquina gana la ronda.");
                    puntosMaquina++;
                }
            }

            // Marcador final
            System.out.println("\n--- MARCADOR FINAL ---");
            System.out.println("Usuario: " + puntosUsuario);
            System.out.println("Máquina: " + puntosMaquina);

            if (puntosUsuario > puntosMaquina) {
                System.out.println("¡Has ganado la partida!");
            } else if (puntosMaquina > puntosUsuario) {
                System.out.println("La máquina gana la partida.");
            } else {
                System.out.println("Empate total.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: entrada inválida.");
        } catch (NullPointerException e) {
            System.out.println("Error: algún valor no está inicializado.");
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
