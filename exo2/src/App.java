import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        // Declaration des valeurs
        Scanner scanner = new Scanner(System.in);
    
        //Conversion de dm en m, mm, cm, hm
        System.out.print("Donnez une valeur en decimetre (dm): ");
        double dm = scanner.nextDouble();
        double m = dm / 10;
        double  mm = dm * 100;
        double cm = dm * 10;
        double hm = dm / 1000;

        //Affichage des resultats
        System.out.println(dm + " decimetre est egal a " + m + " metre");
        System.out.println(dm + " decimetre est egal a " + mm + " millimetre");
        System.out.println(dm + " decimetre est egal a " + cm + " centimetre");
        System.out.println(dm + " decimetre est egal a " + hm + " hectometre");
        scanner.close();

    
        
    
    }
}
