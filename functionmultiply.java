import java.util.Scanner;
public class functionmultiply {
    public static int Multiplaynumber(int a , int b){
        int multiplay = a*b;
        return multiplay;
    }
    public static void main(String[]args){
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int b = sc.nextInt();
      int multiplay = Multiplaynumber(a,b);
      System.out.println("multipication is :"+multiplay);
      sc.close();

    }
}
