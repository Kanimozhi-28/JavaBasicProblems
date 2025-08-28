public class fibonacci {
    public static void main(String[]args){
        int num=5;
        int a=0,b=1;
        System.out.print("Fibonacci series up to " + num + " terms: ");
        for(int i=1;i<=num;i++){
            System.out.print(a + " ");
            int next=a+b;
            a=b;
            b=next;

        }

    }
    
}
