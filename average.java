import java.util.Scanner;
public class average {
    public static int averagenumber(int a ,int b,int c){
        int avrage1;
        avrage1 = (a+b+c)/3;
        
        return avrage1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a =sc.nextInt();
        int b =sc.nextInt();
        int c =sc.nextInt();
      int avrage1=averagenumber(a,b,c);
      System.out.println(avrage1+ " "+ "is a avrage of give three numbers");
      sc.close();

    }
    
}
