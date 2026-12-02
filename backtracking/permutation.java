package backtracking;

import java.util.ArrayList;
import java.util.List;

public class permutation {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0, nums, ans);
        return ans;
    }
    private void solve(int idx, int[] nums, List<List<Integer>> ans) {
        if (idx == nums.length) {
            List<Integer> ds = new ArrayList<>();
            for (int num : nums) {
                ds.add(num);
            }
            ans.add(ds);
            return;
        }
        for (int i = idx; i < nums.length; i++) {
            swap(i, idx, nums);
            solve(idx + 1, nums, ans);
            swap(i, idx, nums);
        }
    }
    private void swap(int i, int j, int[] nums) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
