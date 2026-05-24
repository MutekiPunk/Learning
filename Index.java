public class Index {
    public static void main(String[] args) {
        int[] arr = {5, 3, 7, 1};
        int target = 7;
        
        int index = -1;
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                break;
            }
        }
        
        if (index != -1) {
            System.out.println("Index of " + target + " is: " + index);
        } else {
            System.out.println(target + " not found in the array");
        }
    }
}