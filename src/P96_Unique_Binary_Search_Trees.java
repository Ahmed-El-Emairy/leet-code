public class P96_Unique_Binary_Search_Trees {
    public int numTrees(int n) {
        long c = 1;
        for (int i = 1; i <= n; i++) {
            c = c * 2 * (2L * i - 1) / (i + 1);
        }
        return (int) c;
    }
}
