package Arrayproblems;

public class Minelement {
    public static void main(String[]args){
        int arr2[]={34,67,8,9,1};
        int min=arr2[0];
        for(int i=1;i<arr2.length;i++){
            if(arr2[i]<min){
                min=arr2[i];
            }
        }
        System.out.println("Minimum element in the array is: " + min);
    }
    
}
