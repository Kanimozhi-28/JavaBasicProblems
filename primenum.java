import java.util.Scanner;
public class primenum {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter a number to check if it is a prime number:");
        int num=scanner.nextInt();
        int count = 0;
        for(int i=1;i<=num;i++){
            if(num%i==0){
                count++;
            }
            scanner.close();
        }
        if(count==2){
            System.out.println(num+" is a prime number");
        } else {
            System.out.println(num+" is not a prime number");
        }



    }
    
}
