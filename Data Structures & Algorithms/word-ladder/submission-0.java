class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> hs = new HashSet<>();
        for( String e : wordList) hs.add(e);
       // if( !hs.contains(endWord)) return 0;
        Queue<String> q = new LinkedList<>();
          HashSet<String> vis = new HashSet<>();
         q.add(beginWord);
         hs.add(beginWord);
         int count=1;
         while(!q.isEmpty()){
            int size = q.size();
            for( int j =0; j<size; j++){
              String curr = q.remove();
              if(curr.equals(endWord)) return count;
              char[] arr = curr.toCharArray();
               for( int i =0; i<curr.length(); i++){
                char c = arr[i];
                for( char  x='a'; x<='z'; x++){
                    arr[i] = x;
                    String s = new String(arr);
                    if( hs.contains(s) && !vis.contains(s) ){
                        q.add(s);
                        vis.add(s);
                    }      

                }
                 arr[i]=c;
                
               }
            }
            count++;
         }
         return 0;
    }
}
