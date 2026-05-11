import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Génère un nombre aléatoire entre 1 et 100
        int random = (int) (Math.random() * 100) + 1;

        // Variable pour savoir si le joueur a gagné
        boolean victoire = false;

        // Permet de lire ce que l'utilisateur écrit
        Scanner scanner = new Scanner(System.in);

        // Boucle de 10 essais
        for (int i = 1 ; i <= 10; i++){


            System.out.println("Déviner un nombre aléatoire entre 1 et 100.");

            // Récupère le nombre entré
            int number = scanner.nextInt();

            // Vérifie si le nombre est trop grand
            if(number > random){

                System.out.println("Nombre supérieur au nombre aléatoire ");

            }

            // Vérifie si le nombre est trop petit
            else if (number < random) {

                System.out.println("Nombre inférieur au nombre aléatoire ");
            }

            // Si le nombre est correct
            else{

                // Message de victoire
                System.out.println("Bravo vous avez gagné");

                victoire = true;

                break;
            }

        }

        // Si le joueur n'a pas gagné
        if(!victoire){

            System.out.println("Nombre d'essai atteint");

            System.out.println("Vous avez perdu");
        }

    }
}