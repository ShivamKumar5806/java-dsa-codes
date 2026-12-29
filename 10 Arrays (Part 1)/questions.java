import java.util.Arrays;
public class questions {
    public static int containsDuplicate(int[] nums) {
        Arrays.sort(nums); 

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == nums[i + 1]) {
                return 1; 
            }
        }

        return 0; 
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1};
        int result = containsDuplicate(nums);

        if (result == 1) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
