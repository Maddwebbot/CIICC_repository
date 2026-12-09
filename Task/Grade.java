import java.util.Scanner;

public class Grade{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a students score : ");
        
        if(scan.hasNextInt()){
            int score = scan.nextInt();
            scan.close();
            if (score >= 90){
                System.out.println("A");
            }else if (score >= 89 | score == 80){
                System.out.println("B");
            }else if (score >= 79 | score == 70 ){
                System.out.println("C");
            }else if (score >= 69 | score == 60 ){
                System.out.println("D");
            }else{
                System.out.println("F");
            }
        }else{
            System.out.println("Invalid input!");
        }
            
    }
}