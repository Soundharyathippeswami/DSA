public class Regx {
    public static void main(String[]args)
    {
        //regular expression-->dot everything except new line only single chars
    //dot-->letters,chars,special charecter,numbers,except newline

    
        String str="a";
        //String ss="ab";
        
        System.out.println(str.matches("."));
        System.out.println(str.matches("."));
        System.out.println(str.matches("[abc]"));
        System.out.println(str.matches("[abc][vz]"));
        System.out.println(str.matches("[^abc]"));
        System.out.println(str.matches("[a-z1-7]"));
        System.out.println(str.matches("A|B"));
        System.out.println(str.matches("XZ"));
        String sb="10100110";
        System.out.println(sb.matches("[01]+"));
        //String ss="01/12/2000";
        //System.out.println(ss.matches([0-3][0-9][0-1][0-9][0-9][4]));

        
    

    
       
    }
    
    
}
