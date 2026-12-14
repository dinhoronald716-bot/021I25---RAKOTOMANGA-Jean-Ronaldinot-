
import java.util.Scanner;

public class Jeu_Devinette {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] tab = {2, 3, 7, 9, 8};
        int n;
        boolean trouve = false;
        int j = 0;
        while (j < 3 && !trouve) {
            System.out.print("Devinez un nombre : ");
            n = sc.nextInt();
            for (int i = 0; i < tab.length; i++) {
                if (tab[i] == n) {
                    trouve = true;
                    break;
                }
            }
            if (trouve) {
                System.out.println("Félicitations, nombre trouvé !!");
            } else {
                j++;
                if (j < 3) {
                    System.out.println("Mauvaise réponse ! Réessayez.");
                } else {
                    System.out.println("Vous avez perdu !!");
                }
            }
        }
        sc.close();
    }
}
