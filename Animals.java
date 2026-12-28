class Animal {
    void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog is barking");
    }

}
class cat extends Animal{
    void meow(){
        System.out.println("cat is meowing");
    }
}
public class Animals{
    public static void main(String[] args){
        Dog d=new Dog();
        cat c=new cat();
        d.eat();
        d.bark();
        c.eat();
        c.meow();


    }
}


    

