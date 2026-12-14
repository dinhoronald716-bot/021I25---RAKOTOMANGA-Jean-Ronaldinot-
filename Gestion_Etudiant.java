import java.util.Scanner;
public class Gestion_Etudiant {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    float[] notes = new float[10];
    float somme = 0;
  
    System.out.println("Entrez les notes ");
    for (int i = 0; i < 10; i++){
      System.out.print("Note "+ (i+1) + ": ");
      notes[i] = sc.nextFloat();
      somme += notes[i];
    }
    float moyenne = (float)somme/10;
    float max = notes[0];
    float min = notes[0];
    System.out.print("[ ");
    for (int i = 0; i < 10; i++) {
      System.out.print(notes[i]);
      if(i<10-1){
        System.out.print(";");
      }
    }
    System.out.println(" ]");
    System.out.println("Moyenne = " + moyenne);
    System.out.println("Notes supérieur à 10 :");
    for (int i = 0; i < 10; i++) {
      if (notes[i] >=10) {
        System.out.println(notes[i]);
      }
      max = Math.max(max, notes[i]);
      min = Math.min(min, notes[i]);
    }
    System.out.println("Maximum = " + max);
    System.out.println("Minimum = " + min);
    sc.close();
  }
}