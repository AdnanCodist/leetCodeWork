class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        HashMap<Integer, Boolean> map = new HashMap<>();

        for (Integer num : bulbs) {
            if (!map.containsKey(num)) {

                //trunon
                map.put(num, true);

            } else {
                if (map.get(num) == true) {
                    map.put(num, false);
                } else {
                    map.put(num, true);
                }
            }

        }

        ArrayList<Integer> ans = new ArrayList<>();

        // transfer to array list
        for (Map.Entry<Integer, Boolean> entry : map.entrySet()) {

            Integer num = entry.getKey();
            Boolean state = entry.getValue();

            if (state) {
                ans.add(num);
            }

        }

        Collections.sort(ans);
        return ans;
        //end
    }
}