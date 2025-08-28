import java.util.Scanner;
class perfectnum{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
    
        System.out.println("Enter a number to check if it is a perfect number:");
        int num=sc.nextInt();
        int sum=0;
        for(int i=1;i<num;i++){
            if (num %i==0){
                sum =sum+i;
            }
            sc.close();
        }
        if(sum==num){
            System.out.println(num+" is a perfect number");
        }    
        else{
            System.out.println(num+" is not a perfect number");
        }

        

    }

}