package Arrayproblems;
/*public class Secondlargestelement{    brute force approach
public static void main(String[]args){
    int array[]={7,3,9,28,64,32,64};
    Arrays.sort(array);
    System.out.println("Sorted array: " + Arrays.toString(array));
    int firstlargest=array[array.length-1];
    int secondlargest=-1;
    for(int i=array.length-2;i>=0;i--){
        if(array[i]!=firstlargest){
            secondlargest=array[i];
            break;
        }
    }
    System.out.println("First largest: " + firstlargest);
    System.out.println("Second largest element in the array is: " + secondlargest);
}
}*/
public class Secondlargestelement{    //optimal approach
    public static void main(String[]args){
        int arr[]={7,344,9,28,64,32,664};
        int fl=arr[0];
        int sl=-1;
        for(int i=1;i<arr.length;i++){
            int num=arr[i];
            if(num>fl){
                sl=fl;
                fl=num;
            } else if(num>sl && num!=fl){
                sl=num;

            }

            }
        System.out.println("First largest: " + fl);
        System.out.println("Second largest element in the array is: " + sl);
            
        }
    }


