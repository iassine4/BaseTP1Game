import java.util.Scanner;

public class GameTp1 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Souhaitez-vous jouer au jeu ? (oui/non)");
		String response = scan.nextLine();
		
		if (response.equals("non")) {
			System.out.print("\"Dommage, à bientôt !\"");
			return; // quitte le programme
		}
		
		
		//Math.random()==>renvoie un nombre décimal aléatoire (double) entre 0.0 inclus et 1.0 exclus
		//(int)==>convertit ce nombre décimal (double) en entier (int).
		//Cela supprime les chiffres après la virgule, sans arrondir.
		int mysteryNumber = (int)(Math.random() * 100) + 1;
		int trial = 0;
		int proposition = 0; // pour le numéro saisi
		
		while (proposition != mysteryNumber) {
			System.out.print("Entrez un nombre entre 1 et 100 : ");
			proposition = scan.nextInt();
			trial++;
			
			if (proposition < mysteryNumber) {
		        System.out.println("C'est plus !");
		    } else if (proposition > mysteryNumber) {
		        System.out.println("C'est moins !");
		    } else {
		        System.out.println("Bravo ! Vous avez trouvé en " + trial + " coups !");
		    }
		}
		
	}

}