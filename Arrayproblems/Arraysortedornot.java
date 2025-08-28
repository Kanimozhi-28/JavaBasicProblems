package Arrayproblems;

public class Arraysortedornot {
    public static void main(String[]args){
    int array[]={3,4,5,6,7,1};
    if(issorted(array)){
        System.out.println("Array is sorted");
    } else {
        System.out.println("Array is not sorted");
    }
}

    public static boolean issorted(int[]array){
        for(int i=1;i<array.length;i++){
            if(array[i]<array[i-1]){
                return false;
            }
        }
        return true;
    }
}


           
        
        

    
    

