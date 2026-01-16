import java.util.Scanner;
public class functioncircumferenceofcircle {
public static int circumference12(int r){
    r=5;
    double resutl1;
    resutl1 = 2*3.14*r;
    System.out.println( resutl1);
     return 0;
  
}   
public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     System.out.println("enter a reduis of circle:");
     int r = sc.nextInt();
     circumference12(r);
     
     sc.close();
    } 
}
