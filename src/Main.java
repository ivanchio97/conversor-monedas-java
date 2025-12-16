import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int num = 0;
        int cantidad = 0;
        while(num != 7){
            System.out.println("*********************************");
            System.out.println("Bienvenido al conversor de monedas");
            System.out.println("1) Dólar => Peso argentino ");
            System.out.println("2) Peso argentino => Dólar ");
            System.out.println("3) Dólar => Real Brasileño ");
            System.out.println("4) Real Brasileño => Dólar ");
            System.out.println("5) Dólar => Peso colombiano ");
            System.out.println("6) Peso colombiano => Dólar ");
            System.out.println("7) Salir");
            System.out.println("*********************************");
            System.out.println("Elija una opción: ");
            num = input.nextInt();
            if(num == 7){
                break;
            }
            System.out.println("Elije cantidad: ");
            cantidad = input.nextInt();

            if(num == 1){
                Conversor.convertir(cantidad, "USD","ARS");
            }
            else if(num == 2){
                Conversor.convertir(cantidad, "ARS","USD");
            }
            else if(num == 3){
                Conversor.convertir(cantidad, "USD","BRL");
            }
            else if(num == 4){
                Conversor.convertir(cantidad, "BRL","USD");
            }
            else if(num == 5){
                Conversor.convertir(cantidad, "USD","CLP");
            }
            else if(num == 6) {
                Conversor.convertir(cantidad, "CLP","USD");
            }
            else{
                System.out.println("Opción no encontrada");
            }

        }


    }
}