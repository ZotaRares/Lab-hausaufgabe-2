public class PozitivNumbers {

    public int Maximal(int[] numbers){
        int max = 0;
        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] > max){
                max = numbers[i];
            }
        }
        return max;
    }
    public int Minimal(int[] numbers){
        int min = numbers[0];
        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] < min){
                min = numbers[i];
            }
        }
        return min;
    }
    public int maxSum(int[] numbers){
        int sum = 0;
        for(int i = 0; i < numbers.length; i++){
            if (numbers[i] != Minimal(numbers)){
                sum += numbers[i];
            }
        }
        return sum;
    }
    public int minSum(int[] numbers){
        int sum = 0;
        for(int i = 0; i < numbers.length; i++){
            if (numbers[i] != Maximal(numbers)){
                sum += numbers[i];
            }
        }
        return sum;
    }
}
