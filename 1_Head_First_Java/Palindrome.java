import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter your desired number: ");
        int n= scanner.nextInt();
        if(n>0){
            int b=0;
            int num=n;
            while(n!=0){
                int x=n%10;
                b=b*10+x;
                n=n/10;
            }
            if(num==b){
                System.out.println("This is palindrome");
            }
            else{
                System.out.println("This is not palindrome");
            }
        }
        else
        System.out.println("Negative number is not palindrome");
        scanner.close();


    }
}
