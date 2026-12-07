class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            int count = 0;
            int currentIndex = i;
            for (int j = i + 1; j < temperatures.length; j++) {
                int warmerIndex = j;
                if (temperatures[currentIndex] < temperatures[warmerIndex]) {
                    count = warmerIndex - currentIndex;
                    break;
                }
            }
            result[i] = count;
        }
        return result;
    }
}
