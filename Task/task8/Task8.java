package Task.task8;

public class Task8 {    

    public static void main(String[] args) {
    
    Task8 t8 = new Task8();
    System.out.println("Total is : " + t8.cummulativeSum(5, 4, 6));

    }

    public int cummulativeSum(int... numbers){
        int sum = 0;
        for(int num:numbers){
            System.out.println("parameter " + num);
            for(int i = 0; i <= num ; i++){
                System.out.println(i);
                sum += i;
            }
            System.out.println("===end=== \n");
        }
        return sum;
    }
}
