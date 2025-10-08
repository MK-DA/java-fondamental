import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        // Declaration des valeurs
        final double PI = 3.14;
        Scanner scanner = new Scanner(System.in);

        //calcul du perimetre et de la surface d'un cercle
        System.out.print("Donnez le rayon du cercle: ");
        double rayon = scanner.nextDouble();
        double perimetre = 2 * PI * rayon;
        double surface = PI * Math.pow(rayon, 2);
        System.out.println("Le perimetre du cercle est: " + perimetre);
        System.out.println("La surface du cercle est: " + surface);
        scanner.close();


    }
}
