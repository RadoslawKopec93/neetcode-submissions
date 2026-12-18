class Solution {
    public int characterReplacement(String s, int k) {
        Set<Character> set = new HashSet<>();
        for(char ch : s.toCharArray()) {
            set.add(ch);
        }
        int count = 0;
        int maxf = 0;

        for(char c : set) {
            int l = 0;
            for(int r = 0; r < s.length(); r++) {
                if(s.charAt(r) == c) {
                    count++;
                }

                while((r - l + 1) - count > k) {
                    if(s.charAt(l) == c) {
                        count--;
                    }
                    l++;
                }
                maxf = Math.max((r - l + 1), maxf);
            } 
            count = 0;
        }
        return maxf;
    }
}
