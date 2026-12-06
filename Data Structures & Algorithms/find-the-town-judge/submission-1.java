class Solution {
    public int findJudge(int n, int[][] trust) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        HashSet<Integer> hs= new HashSet<>();
         for  ( int i=0; i<trust.length; i++){
            hm.put( trust[i][1] ,hm.getOrDefault(trust[i][1] , 0) +1);
            hs.add( trust[i][0]);
            }
            for( int e : hm.keySet() ){
                if( hm.getOrDefault(e, 0) == n-1 && !hs.contains( e)) return  e;
            
      
            }
return -1;
         }
    }
