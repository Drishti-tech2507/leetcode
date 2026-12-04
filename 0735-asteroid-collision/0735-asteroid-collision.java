class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for (int a : asteroids)
        {
            boolean destroy = false;
            while (!st.isEmpty() && st.peek()  > 0 && a < 0)
            {
                if(st.peek() < -a)
                {
                    st.pop();
                }
                else if (st.peek() == -a)
                {
                    st.pop();
                    destroy = true;
                    break;
                }
                else {
                    destroy = true;
                    break;
                }
            }
                if (!destroy)
                {
                    st.push(a);
                }
            }
            int[] result = new int[st.size()];
            for(int i = 0; i < st.size(); i++)
            {
                result[i] = st.get(i);
            }
        return result;
    }
}