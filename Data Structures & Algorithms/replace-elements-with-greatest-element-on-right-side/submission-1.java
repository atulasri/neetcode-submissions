class Solution {
    public int[] replaceElements(int[] arr) 
    {
        int length = arr.length;
        int max = arr[length - 1];
        arr[length - 1] = -1;

        int i = arr.length - 2;

        while (i >= 0)
        {
            int tmp = arr[i];
            arr[i] = max;
            
            if (tmp > max)
            {
                max = tmp;
            }

            i--;
        }
        
        return arr;
    }
}