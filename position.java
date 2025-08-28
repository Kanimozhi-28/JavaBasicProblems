    public class position {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int key = 30, pos = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                pos = i;
                break;
            }
        }

        if (pos != -1)
            System.out.println("Position of " + key + ": " + pos);
        else
            System.out.println(key + " not found");
    }
}

    

