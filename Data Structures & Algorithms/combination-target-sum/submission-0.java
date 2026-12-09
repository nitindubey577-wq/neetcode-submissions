class Solution {
       List<List<Integer>> al = new ArrayList<>();
void help( int  i , int[] nums  , ArrayList<Integer> cs ,int  target){
    if( i == nums.length){
    if( target == 0)al.add(new ArrayList<>(cs));
        return;
    }
    if( target < 0) return;
     cs.add( nums[i]); // add
     help( i , nums , cs , target-nums[i]); // explore
     cs.remove(cs.size()-1); // remove
     help( i+1 , nums , cs , target); // backtrack
}
    public List<List<Integer>> combinationSum(int[] nums, int target) {
       Arrays.sort( nums);
     ArrayList<Integer> cs = new ArrayList<>();
     help( 0 , nums  ,  cs , target);
     return al;
    }
}
