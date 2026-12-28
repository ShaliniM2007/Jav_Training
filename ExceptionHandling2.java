public class ExceptionHandling2 {
    public static void main(String[] args){
        int[] numbers={10,20,30};
        try{
            int result=10/2;
            System.out.println(result);
            System.out.println(numbers[5]);
            
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid Array Index");


        }
        System.out.println("Program Completed");

    }
    
}
