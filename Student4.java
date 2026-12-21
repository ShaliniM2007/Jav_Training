public class Student4 {
    String name="ABC";
    void display(){
        System.out.println(name);
    }
    void show(Student4 s){
        s.display();
    }
    void callDisplay(){
        show(this);
    }


    public static void main(String[] args){
        Student4 s1=new Student4();
        s1.callDisplay();
    }

    
}
