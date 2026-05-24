package zoo;

public class Fox extends Animal {
   public Fox(int x, int y) {
       super(x,y);
   }

    @Override
    public void move() {
        this.x = this.x+1;
    }

    @Override
    public void stop() {
        this.x = 0;
    }
}
