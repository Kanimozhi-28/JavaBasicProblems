public class palindrome {
    public static void main(String[]args){
        int rev=0;
        int num=121;
        int original =num;
        while(num!=0){
            rev=rev*10+num%10;
            num/=10;

        }
        if(rev==original){
            System.out.println("it is palindrome");

        }
        else{
            System.out.println("it is not palindrome");

        }

    }
    
}
