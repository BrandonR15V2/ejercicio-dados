//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Random r = new Random();
        int jugador1 = 0;
        int jugador2 = 0;
        int jugador3 = 0;
        int dadoA;
        int dadoB;
        int dadoC;
        for (int i = 1; i <= 20; i++) {
            dadoA= r.nextInt(7) ;
            dadoB= r.nextInt(7) ;
            dadoC= r.nextInt(7);
            jugador1 = jugador1 + dadoA;
            jugador2 = jugador2 + dadoB;
            jugador3 = jugador3 + dadoC;
        }
        System.out.println("Total A: " + jugador1);
        System.out.println("Total B: " + jugador2);
        System.out.println("Total C: " + jugador3);
        if (jugador1 >= jugador2 && jugador1 >= jugador3) {
            System.out.print("1°: Dado 1 (" + jugador1 + ")");
            if (jugador2 >= jugador3) {
                System.out.println(" - 2°: Dado 2  - 3°: Dado 3 ");
            } else {
                System.out.println(" - 2°: Dado 3  - 3°: Dado 2");
            }
        } else if (jugador2 >= jugador1 && jugador2 >= jugador3) {
            System.out.print("1°: Dado 2");
            if (jugador1 >= jugador3) {
                System.out.println(" - 2°: Dado 1  - 3°: Dado 3 ");
            } else {
                System.out.println(" - 2°: Dado 3 - 3°: Dado 1 ");
            }
        } else {
            System.out.print("1°: Dado 3 ");
            if (jugador1 >= jugador2) {
                System.out.println(" - 2°: Dado 1  - 3°: Dado 2");
            } else {
                System.out.println(" - 2°: Dado 2  - 3°: Dado 1 ");
            }
        }
    }
}