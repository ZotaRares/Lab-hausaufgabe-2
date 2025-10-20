
public class Main {
    public static void main(String[] args) {
        int[] numbers = {4, 8, 3, 10, 17};

        PozitivNumbers pn = new PozitivNumbers();

        int max = pn.Maximal(numbers);
        System.out.println("Highest Number: ");
        System.out.println(max);

        int min = pn.Minimal(numbers);
        System.out.println("Smallest Number: ");
        System.out.println(min);

        int maxSum = pn.maxSum(numbers);
        System.out.println("Maximum Sum: ");
        System.out.println(maxSum);

        int minSum = pn.minSum(numbers);
        System.out.println("Minimum Sum: ");
        System.out.println(minSum);

    }


}
