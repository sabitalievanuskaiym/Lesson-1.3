import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Digit");

        int[]  numbers = {14, -1,9,8,31};
        System.out.println(numbers[2]);
        System.out.println(numbers);
        System.out.println(Arrays.toString(numbers));
        numbers[3] = 65;
        System.out.println(Arrays.toString(numbers));
        double[] digits = new double[3];
        System.out.println(Arrays.toString(digits));

        for (int i = 1; i <=3; i+=1){
            int a = 3; System.out.println(a*i);}

        for (int i = 1; i <=10 ; i++) {
            int a = 7; System.out.println(a +" * "+ i +" = "+i*a);}

        for (int i = 10; i >=1 ; i--) { System.out.println("5 x "+i+" = "+ 5*i);}

        for (int i = 2; i <=10 ; i+=2) {
            System.out.println("5 x "+i+" = "+ 5*i);
        }

        int a = 0;
        while (a < 5){
            System.out.println(a);
            a++;
            System.out.println(a*a);
        }

        String str = "#";
        while (str.length()<5){
            System.out.println(str);
            str = str + "#";
        }

        str = "Programming language";
//        System.out.println(str.replace("a";"&&&"));

        String[] robots = new String[7];
        for (int i = 0; i < robots.length; i++) {
            robots[i] = "DC00"+ (i+1);
        }
        System.out.println(Arrays.toString(robots));

        String[] students ={"Jim","Tom","Mary"};
        for (String element : students){
            System.out.println("Hi " +element);
        }

        int[] nums = {12,-7, 34,43,12};
        for (int i = 0; i <nums.length ; i++) {
            if (nums[i] < 0) {
                break;
            }
//            System.out.println(nums[i]);}
        }
        for (int i = 0; i <nums.length ; i++) {
            if(nums[i]< 0){
                continue;}
            System.out.println(nums[i]);}

        int value;
        System.out.println("Enter a number or ZERO to quit: ");
        while (true){
            Scanner scanner = new Scanner(System.in);
            value = scanner.nextInt();
            if (value == 0){
            break;}
            System.out.println(value /2.0);
        }

        for (int i = 1; i <= 3; i++) {
            System.out.println("Наружный цикл "+i);
            for (int j = 1; j <=5 ; j++) {
                System.out.println("Внутренний цикл "+j);}

            int counter = 10;
            while (counter > 100){
                System.out.println(counter);
                
            }

        }



    }
}