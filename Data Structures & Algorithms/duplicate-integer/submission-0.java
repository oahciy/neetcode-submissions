class Solution {
    public boolean hasDuplicate(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            System.out.println("Now i =" + i);
            for (int j = i + 1; j < nums.length; j++) {
                System.out.println("Now j =" + j);
                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
    }
}