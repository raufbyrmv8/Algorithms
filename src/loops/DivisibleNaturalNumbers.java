package loops;

// Given a natural number N (N < 1000), find all natural numbers not exceeding N that are divisible by each of their digits.

public class DivisibleNaturalNumbers {
    public static void main(String[] args) {
        int number = 1000;
        for (int i = 1; i < number; i++) { // 11, 12
            int copy_number = i;
            boolean isFound = true;
            while (copy_number > 0){
                int tiny = copy_number % 10;
                if (tiny == 0){
                    isFound = false;
                    break;
                }
                if (i % tiny == 0){
                    isFound = true;
                }else {
                    isFound = false;
                    break;
                }
                copy_number /= 10;
            }
            if (isFound){
                System.out.println(i);
            }
        }
    }
}
