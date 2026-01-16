import java.util.Scanner;
public class functonprimenumber {
    public static int Primenumber1(int a){
        int b=0;
        for(int i=1;i<=a;i++){
            if(a%i==0){
                b++;
            }
        }
        if(b==2){
            System.out.println(a + "is a prime number");
            return 0;
        }
        else{
            System.out.println(a + "is not a prime number");
        }
         return 0;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter a number:");
        int a=sc.nextInt();
        Primenumber1(a);
        sc.close();
        
    }
}
