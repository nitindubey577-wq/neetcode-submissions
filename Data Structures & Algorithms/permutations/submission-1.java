
class Solution {
    List<List<Integer>> al = new ArrayList<>();
void help( int  i , int[] nums  , ArrayList<Integer> cs){
    if( cs.size() == nums.length){
        al.add(new ArrayList<>(cs));
        return;
    }
      if( i >= nums.length) return ;
    if( !cs.contains(nums[i])){
     cs.add( nums[i]); // add
     help( 0 , nums , cs); // explore
     cs.remove(cs.size()-1); // remove
    }
     help( i+1 , nums , cs); // backtrack
}
    public List<List<Integer>> permute(int[] nums) {
        
        ArrayList<Integer>  curr = new ArrayList<>();
          help( 0 , nums , curr );
          return al;
    }
}
