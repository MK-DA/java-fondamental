import java.util.Scanner;
public class App {
    public static void main(String[] args) {

        // Declaration des valeurs
        Scanner scanner = new Scanner(System.in);
        
        //Conversion de CFA en dollar et livreSterling
        System.out.print("Donnez une valeur en CFA: ");
        double cfa = scanner.nextDouble();
        double dollar = cfa / 560;
        double livreSterling = cfa / 755;

        //Affichage des resultats
        System.out.println(cfa + " cfa est egal a " + dollar + " dollar");
        System.out.println(cfa + " cfa est egal a " + livreSterling + " livreSterling");
        scanner.close();
    }
}
