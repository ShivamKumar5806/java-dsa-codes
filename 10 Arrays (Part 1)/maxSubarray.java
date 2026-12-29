

public class maxSubarray {
    public static void subarray(int numbers[]) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){ //for start
            for(int j=i;j<numbers.length;j++){// for end
                currSum = 0;
                for(int k=i;k<=j;k++){ // for print
                    currSum = currSum + numbers[k];
                }
                System.out.println(currSum);
            }
            if(currSum > maxSum){
                maxSum=currSum;
            }
        }
        System.out.println("max sub array sum :"+maxSum);
    }
    
    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10};
        subarray(numbers);

    }
}

