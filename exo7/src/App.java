import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {

        //Declaration des variables
        Scanner scanner = new Scanner(System.in);
        System.out.print("saisi de la resistance 1 (r1): ");
        int r1 = scanner.nextInt();
        System.out.print("saisi de la resistance 2 (r2): ");
        int r2 = scanner.nextInt();
        System.out.print("saisi de la resistance 3 (r3): ");
        int r3 = scanner.nextInt();

        //Calaculs
        int resistanceEnSerie = r1 + r2 + r3 ;
        int resistanceEnParallele = (r1 * r2 * r3) / (r1*r2 + r2*r3 + r1*r3);

        //Affichage
        System.out.println("La resistance en serie est egale: " + resistanceEnSerie);
        System.out.println("La resistance en parallele est egale: " + resistanceEnParallele);

        scanner.close();

    }
}
