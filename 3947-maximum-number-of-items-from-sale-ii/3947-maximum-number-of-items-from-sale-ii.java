
class Solution {
    public int maximumSaleItems(int[][] items, long budget) {
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;
        for (int[] item : items) {
            if (item[0] > maxFactor) {
                maxFactor = item[0];
            }
            if (item[1] < minPrice) {
                minPrice = item[1];
            }
        }

        long[] mult = new long[maxFactor + 1];
        for (int[] item : items) {
            mult[item[0]]++;
        }

        for (int f = 1; f <= maxFactor; f++) {
            if (mult[f] > 0) {
                for (int multiple = 2 * f; multiple <= maxFactor; multiple += f) {
                    mult[f] += mult[multiple];
                }
            }
        }

        List<long[]> boosted = new ArrayList<>();
        for (int[] item : items) {
            long gain = mult[item[0]] - 1;
            long price = item[1];
            if (gain > 0 && price < 2 * minPrice) {
                boosted.add(new long[]{price, gain});
            }
        }

        boosted.sort(Comparator.comparingLong(a -> a[0]));

        long totalItems = 0;
        long remBudget = budget;

        for (long[] pair : boosted) {
            long price = pair[0];
            long gain = pair[1];
            if (remBudget < price) {
                break;
            }
            long buy = Math.min(gain, remBudget / price);
            totalItems += 2 * buy;
            remBudget -= buy * price;
        }

        totalItems += remBudget / minPrice;
        return (int) totalItems;
    }
}