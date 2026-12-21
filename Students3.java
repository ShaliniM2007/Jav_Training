class Students3 {
    String name;
    int age;
    Students3(String name,int age){
        this.name=name;
        this.age=age;

    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }

public static void main(String[] args){
    Students3 s1=new Students3("Anu",19);
    s1.display();
}
}


    

