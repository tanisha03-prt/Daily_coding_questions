package Two_pointer;

public class sort_array_by_parity {
    public int[] sortArrayByParity(int[] nums) {
        int i=0; // odd integers
        for(int j=0; j<nums.length; j++){
            if(nums[j] %2 == 0){
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                i++;
            }
        }
        return nums;
    }
}
