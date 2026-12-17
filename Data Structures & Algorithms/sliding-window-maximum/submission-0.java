class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int max[] = new int[nums.length-k+1];
        Queue<Integer> q = new LinkedList<>();
        int m = nums[0];
        for(int i = 0; i < k; i++){
            q.add(nums[i]);
            if(nums[i] > m){
                m = nums[i];
            }
        }
        max[0] = m;
        int count = 1;
        for(int i = k; i < nums.length; i++){
            if(nums[i] > m){
                m = nums[i];
            }
            if(q.peek() == m){
                m = nums[i];
                for(int j = i; j > i - k; j--){
                    if(nums[j] > m){
                        m = nums[j];
                    }
                }
            }
            max[count] = m;
            count++;
            q.add(nums[i]);
            q.remove();
        }
        return max;
    }
}