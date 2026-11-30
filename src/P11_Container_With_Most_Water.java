public class P11_Container_With_Most_Water {
    public int maxArea(int[] height) {
        int maxArea = 0;
        int i = 0;
        int j = height.length - 1;
        while (i < j) {
            int area = (j - i) * Math.min(height[i], height[j]);
            if (area > maxArea)
                maxArea = area;
            if (height[i] <= height[j])
                i++;
            else
                j--;
        }
        return maxArea;
    }
}
