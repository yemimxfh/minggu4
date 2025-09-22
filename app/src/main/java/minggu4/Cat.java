package main.java.minggu4;

public class Cat extends Animal {

    public Cat(String name, int age, String food, Gender gender, Alive alive) {
        super(name, age, food, gender, alive);
    }

    @Override
    boolean isAlive() {
        return super.isAlive();
    }

    @Override
    public String move() {
        return "Walking";
    }

    @Override
    public String printData() {
        return super.printData();
    }

    @Override
    public String printSound() {
        return "Meong Meong";
    }

    
}
