import java.util.Arrays;
class Solution {
    public static void main(String []args){
        int [] nums = {2,7,11,15};
        int target = 9;

        Solution s1 = new Solution(); //created an object
        int [] result = s1.twoSum(nums, target);

        System.out.println(Arrays.toString(result));
    }

    public int[] twoSum(int[] nums, int target) {
        for(int i =0; i <nums.length; i++){  //x =targ-cur
            for(int j = i +1; j <nums.length; j++){
                if (nums[j] == target - nums[i]){
                    return new int[] {i,j};
                }
            }
        }

        //if theres no solution
        return new int[] {};
    }
}