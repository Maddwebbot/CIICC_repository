public class Palindrum{
    public static void main(String[] args) {
        
        String str = "level";
        String reverseStr = "";  

        for (int i = str.length()-1; i >= 0 ;i--)
            reverseStr += str.charAt(i);
        System.out.println(str.equals(reverseStr)?"Palin":" Not Palin");
        
    }
}