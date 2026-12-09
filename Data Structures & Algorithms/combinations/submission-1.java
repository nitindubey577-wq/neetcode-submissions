
     class Solution {
    List<List<Integer>> al = new ArrayList<>();
void help( int  i , int k   , int n, ArrayList<Integer> cs){
    if(  cs.size()==k){
        al.add(new ArrayList<>(cs));
        return;
    }
    if( i > n) return;
     cs.add( i); // add
     help( i+1 , k ,n , cs); // explore
     cs.remove(cs.size()-1); // remove
     
     help( i+1 , k , n , cs); // backtrack
}
    public List<List<Integer>> combine(int n, int k) {
        ArrayList<Integer>  curr = new ArrayList<>();
          help( 1 , k, n , curr );
          return al;
    }
}
