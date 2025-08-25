interface Eat {
    void eat(String food);
    void digest();
}

interface Walk {
    void walk();
}

interface Swim{
    void swim();
}

abstract class Animal implements Eat {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void Introduction() {
        System.out.println("Hello there, I'm an animal called... " + name + " .");
    }

    public void digest() {
        System.out.println(name + " also have the ability of digesting food.");
    }

    public abstract void eat(String food);
}

class Tiger extends Animal implements Walk {
    //constructor
    Tiger(String name) {
        super(name);
    }

    void Introduction() {
        System.out.println("Hey there, I'm a Tiger named " + name + ".");
    }

    public void eat(String food) {
        System.out.println("I'm capable of eating " + food + ".");
    }
    public void walk(){
        System.out.println("I mostly walk in the forest...");
    }

}


class Dolphin extends Animal  implements Swim{
    //constructor
    Dolphin(String name){
        super(name);
    }
    void Introduction(){
        System.out.println("Hello there, I'm Dolphin with the name " + name+ ".");
    }
    public void eat(String food){
        System.out.println("I can eat " + food + ".");
    }
    public void swim(){
        System.out.println("I can also swim in the ocean.");
    }

}

class Penguin extends Animal implements Walk, Swim{
    Penguin(String name){
        super(name);
    }
    void Introduction(){
        System.out.println("Hello there, I'm penguin named... " + name+ ".");
    }

    @Override
    public void eat(String food) {
        System.out.println("I can eat " + food+ ".");
    }

   public void walk(){
       System.out.println("I'm also have the capacity of walking.");
   }
   public void swim (){
       System.out.println("Well, I can also swim whenever I find myself in water. ");
   }
}



