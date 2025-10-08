import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        //Declaration des variables
        System.out.print("saisi des coordonnes x1: ");
        int x1 = scanner.nextInt();
        System.out.print("saisi des coordonnes y1: ");
        int y1 = scanner.nextInt();
        System.out.print("saisi des coordonnes x2: ");
        int x2 = scanner.nextInt();
        System.out.print("saisi des coordonnes y2: ");
        int y2 = scanner.nextInt();

        //Calcul
        double distance = Math.sqrt((x1-x2)*2 + (y1-y2)*2);

        //Affichage
        System.out.println("La distance entre les 2 points est: " + distance);

        scanner.close();

    }
}
