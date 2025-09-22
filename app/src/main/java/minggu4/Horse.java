package main.java.minggu4;

public class Horse extends Animal {
    public Horse(String name, int age, String food, Gender gender, Alive alive) {
        super(name, age, food, gender, alive);
    }

    @Override
    boolean isAlive() {
        return super.isAlive();
    }

    @Override
    public String move() {
        return "Running and Walking";
    }

    @Override
    public String printData() {
        return super.printData();
    }

    @Override
    public String printSound() {
        return "Ngikk";
    }

}
