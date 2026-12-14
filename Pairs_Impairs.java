import java.util.Scanner;
public class Pairs_Impairs {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int[] nombres = new int[10];
  
    System.out.println("Entrez les nombres ");
    for (int i = 0; i < 10; i++){
      System.out.print("Nombres "+ (i+1) + ": ");
      nombres[i] = sc.nextInt();
    }
    System.out.println();
    System.out.print("Tous les nombres : [ ");
    for (int i = 0; i < 10; i++) {
      System.out.print(nombres[i]);
      if(i<10-1){
        System.out.print(";");
      }
    }
    System.out.println(" ]");
    System.out.println();
    int nbrP = 0, nbrI = 0, sommeP = 0;
    System.out.print("Les nombres pairs: [ ");
    for (int i = 0; i < 10; i++) {
      if (nombres[i] % 2 == 0){
        if(0<nbrP){
          System.out.print(";");
        }
        System.out.print(nombres[i]);
        nbrP ++;
        sommeP += nombres[i];
      }
      
    }
    System.out.println(" ]");
    System.out.println("Leurs totals = " + nbrP);
    System.out.println("Et leurs sommes = " + sommeP);
    System.out.println();
    System.out.print("Les nombres pairs: [ ");
    for (int i = 0; i < 10; i++) {
      if (nombres[i] % 2 != 0){
        if(0<nbrI){
          System.out.print(";");
        }
        System.out.print(nombres[i]);
        nbrI ++;
      }
      
    }
    System.out.println(" ]");
    System.out.println("Leurs totals = " + nbrI);
    sc.close();
  }
}
    