class Animal {
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal1{
    @Override
    void sound(){
        System.out.println("Dog barks");
    }
}
class cat extends Animal1{
    @Override
    void sound(){
        System.out.println("cat meows");
    }
}
public class Animal1{
    public static void(String[] args){
        Dog d=new Dog();
        cat c=new cat();
        d.sound();
        c.sound();
    }
}

    
    


