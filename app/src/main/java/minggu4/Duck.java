package main.java.minggu4;

public class Duck extends Animal {
    public Duck(String name, int age, String food, Gender gender, Alive alive) {
        super(name, age, food, gender, alive);
    }

    @Override
    boolean isAlive() {
        return super.isAlive();
    }

    @Override
    public String move() {
        return "swimming";
    }

    @Override
    public String printData() {
        return super.printData();
    }

    @Override
    public String printSound() {
        return "Kwek kwek";
    }
    
}
