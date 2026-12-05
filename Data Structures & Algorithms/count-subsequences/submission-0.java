class Solution {
    HashMap<String, Integer> hm = new HashMap<>();

    int help(int i, int j, String s, String t) {
        if (j >= t.length()) return 1;
        if (i >= s.length()) return 0;

        String key = i + "," + j;

        if (hm.containsKey(key)) return hm.get(key);

        int take = 0;

        if (s.charAt(i) == t.charAt(j)) {
            take = help(i + 1, j + 1, s, t);
        }

        int ntake = help(i + 1, j, s, t);

        hm.put(key, take + ntake);

        return take + ntake;
    }

    public int numDistinct(String s, String t) {
        hm.clear();
        return help(0, 0, s, t);
    }
}
