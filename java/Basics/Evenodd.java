import java.util.Scanner;
public class Evenodd{
    public static void main(String[] ags){

        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        if(n%2==0) {
System.out.println("Even number");
        }
else{
    System.out.println("Odd number");
}
sc.close();

}
}

