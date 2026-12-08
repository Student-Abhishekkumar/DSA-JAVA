package array;
import java.util.Arrays;

// public class leetcode977 {

//     public int[] square(int[] nums){
//         for(int i=0; i<nums.length; i++){
//             nums[i] = nums[i]*nums[i];
//         }
//         Arrays.sort(nums);
//         return nums;
//     }

//     public static void main(String[] args){
//         int[] arr = {-4,-1,0,3,10};
//         leetcode977 lt = new leetcode977();
//         int[] ans = lt.square(arr);
        
//         System.out.println(Arrays.toString(ans));
//     }
// }

public class leetcode977 {

    public int[] square(int[] nums){
        
        int n = nums.length;
        int l = 0;
        int r = n-1;
        int[] result = new int[n];

        for (int i = n-1; i >= 0 ; i--) {
            int val;
            if (Math.abs(nums[l]) > Math.abs(nums[r])) {
                val = nums[l];
                l++;
            }else{
                val = nums[r];
                r--;
            }
            result[i] = val*val;
        }
        return result;
    }

    public static void main(String[] args){
        int[] arr = {-4,-1,0,3,10};
        leetcode977 lt = new leetcode977();
        int[] ans = lt.square(arr);
        
        System.out.println(Arrays.toString(ans));
    }
}