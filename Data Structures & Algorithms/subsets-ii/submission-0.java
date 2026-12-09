
     class Solution {
    List<List<Integer>> al = new ArrayList<>();
void help( int  i , int[] nums  , ArrayList<Integer> cs){
    if( i == nums.length){
        al.add(new ArrayList<>(cs));
        return;
    }
     cs.add( nums[i]); // add
     help( i+1 , nums , cs); // explore
     while( i < nums.length-1 && nums[i] ==  nums[i+1]) i++;
     cs.remove(cs.size()-1); // remove
     help( i+1 , nums , cs); // backtrack
}
 public List<List<Integer>> subsetsWithDup(int[] nums) {
    Arrays.sort(nums);
        ArrayList<Integer>  curr = new ArrayList<>();
          help( 0 , nums , curr );
          return al;
    }
}
