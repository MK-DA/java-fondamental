import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Donnez la longueur (L): ");
        double L = scanner.nextDouble();
        System.out.print("Donnez la largeur (l): ");
        double l = scanner.nextDouble();

        //calculs
        double perimetre = (L + l) * 2 ;
        double surface = L * l ;
        double longueurDiagonal = Math.sqrt((L * L) + (l * l));

        // Affichage
        System.out.println("Le perimetre est egal: " + perimetre);
        System.out.println("La surface est egale: " + surface);
        System.out.println("La longueur d'un diagonal est egale: " + longueurDiagonal);

        scanner.close();





    }
}
