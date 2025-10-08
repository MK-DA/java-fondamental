
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        // Declaration des valeurs
		Scanner scanner = new Scanner(System.in); 
		
		//Recuperation des valeurs saisies par l'utilisateur
		System.out.print("Donnez la temperature en degre Celsius: ");
		double temperatureEnCelsius = scanner.nextDouble();
		
		// conversion de la temperature en degre Fahrenheit
		double temperatureEnFahrenheit = 1.8 * temperatureEnCelsius + 32;
		
		//Affichage de la temperature en degre Fahrenheit
		System.out.println(" la temperature en degre Fahrenheit est: " + temperatureEnFahrenheit);
		
		scanner.close();		

    }
    
}
