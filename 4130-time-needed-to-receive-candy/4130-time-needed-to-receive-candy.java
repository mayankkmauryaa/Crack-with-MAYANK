class Solution {
    public int candyDistribution(int adults, int children) {
        children++;
        int time = 0;

        while (true) {
            int cShare = Math.min(children, 8);
            int aShare = Math.min(adults, 4);

            int cUnused = 8 - cShare;
            int aUnused = 4 - aShare;

            children -= cShare;
            adults -= aShare;

            int cExtra = Math.min(children, aUnused);
            int aExtra = Math.min(adults, cUnused);

            children -= cExtra;
            adults -= aExtra;

            if (children == 0) return time;
            time += 5;
        }
    }
}