import java.util.Scanner;
public class ExceptionHandling4 {
    static void checkage(int age)throws Exception{
        if(age<18){
            throw new Exception("Not eligible");
        }
        System.out.println("Elligible for registration");
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter age:");
        int age=sc.nextInt();
        try{
            checkage(age);
        }
        catch(Exception e){
            System.out.println("error");
        }
        sc.close();
    }
    
}
