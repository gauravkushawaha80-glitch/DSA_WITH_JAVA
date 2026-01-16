import java.util.Scanner;
public class printnamearry {
public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int size = sc.nextInt();
    String name[]= new String[size]; // arry difine 
    //input for loop
    for(int i=0;i<size;i++){
        name[i]= sc.next();
    }
    //output for loop
    for(int i =0;i<name.length;i++){
        System.out.println("output:"+name[i]);

    }
    sc.close();
}
    
}
