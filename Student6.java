public class Student6 {
    private String name;
    private int marks;
    //setter method for name
    public void setName(String name){
        this.name=name;
    }
    
    //getter method  for name
        public String getname(){
            return name;
        }
        //setter method for marks
        public void setMarks(int marks){
            if (marks>0 && marks<=100){
                this.marks=marks;
            }else{
                System.out.println("Invalid Marks");
            }
        }
        //getter method for marks
        public int getmarks(){
            return marks;
        }
        public static void main(String[] args) {
            

            
        }

        
        
            
        }


        

        
    
    
    


        
    

    }
    
}
