
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // Declaration des valeurs
        Scanner scanner = new Scanner(System.in);

        //Recuperation des valeurs saisies par l'utilisateur
        System.out.print("Donnez la valeur de a: ");
        int a = scanner.nextInt();
        System.out.print("Donnez la valeur de b: ");
        int b = scanner.nextInt();
        
        //Calculs
        int quotientEntier = a / b;
        int resteDeLaDivision = a % b;
        double quotientReel = (double) a / b;

        //Affichage des resultats
        
        System.out.println("Le quotient entier de " + a + " et " + b + " est: " + quotientEntier);
        System.err.println("Le quotient reel de " + a + " et " + b + " est: " + quotientReel);
        System.out.println("Le reste de la division de " + a + " par " + b + " est: " + resteDeLaDivision);
        scanner.close();
    }
}
