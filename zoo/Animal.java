package zoo;

public abstract class Animal implements Movable{
    int x;
    int y;
    public Animal(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public String getName(){
        return "Animal";
    }
}
