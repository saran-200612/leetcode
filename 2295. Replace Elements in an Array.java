
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        java.util.HashMap<Integer,Integer> pos=new java.util.HashMap<>();
        for(int idx=0;idx<nums.length;idx++){
            pos.put(nums[idx],idx);
        }
        for(int i=0;i<operations.length;i++){
            int oldVal=operations[i][0];
            int newVal=operations[i][1];
            int idx=pos.get(oldVal);
            nums[idx]=newVal;
            pos.remove(oldVal);
            pos.put(newVal,idx);
        }
        return nums;
    }
}
