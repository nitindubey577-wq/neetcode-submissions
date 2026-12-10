class Solution {
    boolean isp(int j, int i, String s){
        while(i < j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    void backtrack(List<List<String>> al, List<String> curr, int j, String s){
        if( j ==s.length()) {
        al.add(new ArrayList<>(curr));
            return;
        }
        for( int i =j; i<s.length(); i++){
            if( isp( i , j , s)){
                 curr.add(s.substring(j, i+1));
                backtrack(al, curr, i+1, s);
                curr.remove(curr.size()-1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> al = new ArrayList<>();
        List<String> curr = new ArrayList<>();
        backtrack(al, curr, 0, s);
        return al;
    }
}