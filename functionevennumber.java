import java.util.Scanner;
public class functionevennumber {
    public static int Evennumber(int a){
        if(a%2==0){
            System.out.println(a+" "+" ia a even number");
            return 0;
        }
        else{
            System.out.println(a+"ia a odd number");
        }
        
        return 0;
    }
    public static void main(String[] args) {
        Scanner number =new Scanner(System.in);
        int a =number.nextInt();
        Evennumber(a);
        number.close();
    }
}
