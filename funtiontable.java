import java.util.Scanner;
public class funtiontable {
    public static int table1(int a ){
        for(int i=1;i<=10;i++){
            int tablea = i*a;
         System.out.println(tablea);
        }
        return 0;

    }
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        int a = num.nextInt();
       table1(a);
   
        num.close();

        
    }
}
