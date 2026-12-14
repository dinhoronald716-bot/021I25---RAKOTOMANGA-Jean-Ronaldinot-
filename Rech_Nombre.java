import java.util.Scanner;
public class Rech_Nombre {
  public static void main (String[] args) {
    Scanner sc = new Scanner(System.in);
    int[] nombres = {12, 5, 8, 20, 15, 3, 10, 7, 25, 18};
    boolean trouve = false;
    int i;

    System.out.print("Devinez un nombre entre entier 0 et 30 : ");
    int n = sc.nextInt();

    for (i = 0; i < nombres.length; i++){
      if (nombres[i] == n){
        trouve = true;
        break;
      }
    }
    if (trouve) {
      System.out.println(" Bravo! vous avez choisi le bon nombre, "+n+" est bien sur la liste au position "+i +".");
    }else{
      System.out.println("Oupss! désolé, "+n+" n'est pas sur la liste .");
    }
    System.out.print("Les listes : ");
    System.out.print("[ ");
    for (i = 0; i < nombres.length; i++) {
      System.out.print(nombres[i]);
      if(i<nombres.length-1){
        System.out.print(";");
      }
    }
    System.out.println(" ]");
    sc.close();
  }
}