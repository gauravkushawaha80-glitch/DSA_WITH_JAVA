import java.util.Scanner;
public class forloop {
   public static void  main(String[]args){
    Scanner inuser= new Scanner(System.in);
    System.out.println("enter a Name:");
    String user= inuser.nextLine();
    System.out.println("how may time print name:");
    int number = inuser.nextInt();
    for(int i=1;i<=number;i++){
        System.out.println(user);

    }
    inuser.close();

  }
}
