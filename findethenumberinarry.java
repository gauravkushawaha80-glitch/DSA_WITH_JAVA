import java.util.Scanner;
class findethenumberinarry {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int size = sc.nextInt();
    int number []= new int[size];
    
    for(int i=0;i<size;i++){
       number[i]=sc.nextInt();
    }
    int fnumber = sc.nextInt();
        for(int i=0;i<size;i++)
    {
        if(number[i]==fnumber){
            System.out.println(number[i]+" "+ "it's me :");
        }
    }

sc.close();

}
}