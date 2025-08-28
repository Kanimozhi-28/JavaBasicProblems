package Arrayproblems;

public class Maxelement {
    public static void main(String[]args){
        int array1[]={45,77,1,2,3,56,89};
        int max=array1[0];
        for(int i=1;i<array1.length;i++){
            if(array1[i]>max){
                max=array1[i];
            }
        }
        System.out.println("Maximum element in the array is: " + max);

    }
    
}
