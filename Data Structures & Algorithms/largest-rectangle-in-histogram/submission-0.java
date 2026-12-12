class Solution {
    public int largestRectangleArea(int[] heights) {
        int maxArea = 0;
        Deque<int[]> stack = new ArrayDeque<>();
        // [startIndex, height]
        for (int i = 0; i < heights.length; i++) {
            int start = i;
            while (!stack.isEmpty() && stack.peek()[1] > heights[i]) {
                int[] top = stack.pop();
                int index = top[0];
                int height = top[1];
                int area = height * (i - index);
                maxArea = Math.max(maxArea, area);
                start = index;
            }
            stack.push(new int[] {start, heights[i]});
        }
        while (!stack.isEmpty()) {
            int[] top = stack.pop();
            int index = top[0];
            int height = top[1];
            int area = height * (heights.length - index);
            maxArea = Math.max(maxArea, area);
        }
        return maxArea;
    }
}
