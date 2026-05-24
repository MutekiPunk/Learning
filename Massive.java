import zoo.Animal;
import zoo.Fox;
import zoo.Movable;

public class Massive {
    public static void main(String[] args) {
        int[] arr = {3, 7, 2, 9, 1};
        
        int max = arr[0];
        int min = arr[0];
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        Animal animal = new Fox(10,10);

        Movable movable = animal;
        animal.getName();
        movable.move();
        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);
    }
}














