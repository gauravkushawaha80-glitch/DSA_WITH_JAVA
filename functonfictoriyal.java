import java.util.Scanner;
public class functonfictoriyal {
    public static void fictoriyal(int a){
        if(a<0){
            System.out.println("Invaild number:");
            return;
        }
        int fictoliyal1 =1;
        for(int i=a;i>=1;i--){
            fictoliyal1 = fictoliyal1*i;
        }
        System.out.println(fictoliyal1);
        return;
    }
    public static void main(String[] args) {
       Scanner sc =new Scanner(System.in);
       int a = sc.nextInt();
       fictoriyal(a); 
       sc.close();
    }
}
