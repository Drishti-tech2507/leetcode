class Solution {
    public String predictPartyVictory(String senate) {

        Queue<Integer> rQueue = new LinkedList<>();
        Queue<Integer> dQueue = new LinkedList<>();

        int n = senate.length();

        // Store indices of Radiant and Dire senators
        for (int i = 0; i < n; i++) {

            if (senate.charAt(i) == 'R') {
                rQueue.offer(i);
            } 
            else {
                dQueue.offer(i);
            }
        }

        // Continue until one party becomes empty
        while (!rQueue.isEmpty() && !dQueue.isEmpty()) {

            int r = rQueue.poll();
            int d = dQueue.poll();

            if (r < d) {

                // Radiant bans Dire
                rQueue.offer(r + n);

            } 
            else {

                // Dire bans Radiant
                dQueue.offer(d + n);
            }
        }

        // Return the winning party
        if (!rQueue.isEmpty()) {
            return "Radiant";
        }

        return "Dire";
    }
}