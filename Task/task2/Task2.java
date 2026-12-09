public class Task2 {
    public static void main(String[] a) {

        byte zero = 0;          
        short one = 1;          
        int three = 3;          
        
        float f = 2.0f;         

        char h = 'H';
        char w = 'w';
        char r = 'r';           
        char d = 'd';
        char space = ' ';       

        boolean t = true;
        
        String output = "" + h + three + one + one + zero + space + w + zero + r + one + d + space + f + space + t;
        
        System.out.println(output);
        // H3110 w0r1d 2.0 true
    }
}
