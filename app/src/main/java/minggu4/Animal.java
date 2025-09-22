package main.java.minggu4;

public abstract class Animal {
     String name;
     int age;
     String food;
    Gender gender;
     Alive alive;

    

    public Animal(String name, int age, String food, Gender gender, Alive alive) {
        this.name = name;
        this.age = age;
        this.food = food;
        this.gender = gender;
        this.alive = alive;
    }
    
    
    public String printData() {
        return "Animal [name=" + name + ", age=" + age + ", food=" + food + ", gender=" + gender + ", alive=" + alive
                + "]";
    }
    boolean isAlive() {
        return alive == Alive.ALIVE;
    }
    public abstract String printSound();
    public abstract String move();
}


