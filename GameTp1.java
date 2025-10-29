import java.util.Scanner;

public class GameTp1 {
	
	// Méthode principale
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		boolean replay = true;
				
		while (replay) {
			
			
			System.out.print("Souhaitez-vous jouer au jeu ? (oui/non)");
			String response = scan.nextLine();
			
			if (response.equals("non")) {
				System.out.print("Dommage, à bientôt !");
				break;
			}
			
			// Lance une partie complète
            playGame(scan);

			System.out.print("Voulez-vous rejouer ? (oui/non) : ");
			String again = scan.nextLine();
			
			if (!again.equals("oui")) {
				System.out.println("Merci d'avoir joué !");
				replay = false; //Arrêter la boucle
			}
		
		}
		scan.close();
	}
	
	
	public static void playGame(Scanner scan) {
		//Math.random()==>renvoie un nombre décimal aléatoire (double) entre 0.0 inclus et 1.0 exclus
		//(int)==>convertit ce nombre décimal (double) en entier (int).
		//Cela supprime les chiffres après la virgule, sans arrondir.
		int mysteryNumber = (int)(Math.random() * 100) + 1;
		int trial = 0;
		int proposition = 0; // pour le numéro saisi
		
		while (proposition != mysteryNumber) {
			System.out.print("Entrez un nombre entre 1 et 100 : ");
			if (scan.hasNextInt()) {
				proposition = scan.nextInt();
				trial++;
				
				if (proposition < mysteryNumber) {
			        System.out.println("C'est plus !");
			    } else if (proposition > mysteryNumber) {
			        System.out.println("C'est moins !");
			    } else {
			        System.out.println("Bravo ! Vous avez trouvé en " + trial + " coups !");
			    }
			} else {
                System.out.println("Veuillez entrer un nombre valide !");
                scan.next(); //pour consommé(ou supprimer) la mauvaise saisie que l'utilisateur a tapée.
			}
		}
		scan.nextLine();  // Vider le retour à la ligne
	}

}
