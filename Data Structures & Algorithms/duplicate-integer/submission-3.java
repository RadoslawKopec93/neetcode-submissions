class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> n = new HashSet<>();
        for(int i : nums) {
            n.add(i);
        }

        return n.size() < nums.length;
    }
}