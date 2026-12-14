import java.util.Scanner;
public class Stock_Produits {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int[] quantites = new int[8];
  
    System.out.println("Entrez les quantités de chaque produit ");
    for (int i = 0; i < 8; i++){
      System.out.print("Quantités du produit "+ (i+1) + ": ");
    }
    System.out.println();
    System.out.print("Tous les quantités dans un tableau : [ ");
    for (int i = 0; i < 8; i++) {
      System.out.print(quantites[i]);
      if(i<8-1){
        System.out.print(";");
      }
    }
    System.out.println(" ]");
    System.out.println();
    System.out.println("Les produits qui ont des stocks inferieurs à 5 unités :");
    
    for (int i = 0; i < 10; i++) {
      if (quantites[i] < 5){
        System.out.println("   - Produit " + i);
      }
    }
    int nbrR = 0, quanTotal = 0;
    for (int i = 0; i < 10; i++) {
      if (quantites[i] == 0) {
        nbrR ++;
      }else{
        quanTotal += quantites[i];
      }
    }
    System.out.println();
    System.out.println("Le nombre des produits en rupture de stock est " + nbrR);
    System.out.println("La quantité total des produits disponibles est égal à " + quanTotal);
  }
}