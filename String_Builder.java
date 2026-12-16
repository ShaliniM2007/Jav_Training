public class String_Builder {
    public static void main(String[] args){
        StringBuilder sb=new StringBuilder("Hello World");
        sb.append("World");
        System.out.println(sb);
        sb.insert(3,"YY");
        System.out.println(sb);
        sb.delete(2,5);
        System.out.println(sb);
        sb.deleteCharAt(0);
        System.out.println(sb);
        sb.replace(6,10,"world");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
       int sb1= sb.length();
        System.out.println(sb1);
        char sb2=sb.charAt(0);
        System.out.println(sb2);
        


    }
    
}
