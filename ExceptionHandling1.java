public class ExceptionHandling1 {
    public static void main(String[] args){
        int a=10;
        int b=2;
        try{
            int result=a/b;
            System.out.println(result);
        }catch(ArithmeticException e){
            System.out.println("Cannot dive by zero");
        }
    }
}

        


        
    

    

