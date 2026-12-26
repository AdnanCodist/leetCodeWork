class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : bulbs) {
            if (!set.contains(num)) {
                set.add(num);
            } else {
                set.remove(num);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>(set);

        Collections.sort(ans);
        return ans;

        //reurn
    }
}