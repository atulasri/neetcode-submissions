class Solution {
    public int removeElement(int[] nums, int val) 
    {
        int counter = 0;
        int minuscounter = 0;
        int k = 0;
        for (int i = 0; i < nums.length; i++)
        {
            if (nums[i] == val) 
            {
                minuscounter++;
            }
            if (nums[i] != val)
            {
                nums[counter] = nums[i];
                counter++;
            }
            k = nums.length - minuscounter;
        }
        return k;
    }
}