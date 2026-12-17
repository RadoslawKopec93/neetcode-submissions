class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        // od najbliższego celu
        Arrays.sort(idx, (a, b) -> position[b] - position[a]);

        int fleets = 0;
        double lastTime = 0; // czas floty przed nami
        for (int i : idx) {
            double time = (double) (target - position[i]) / speed[i];
            if (time > lastTime) {   // nie dogoni, więc nowa flota
                fleets++;
                lastTime = time;
            }                        // w przeciwnym razie dołącza do floty
        }
        return fleets;
    }
}