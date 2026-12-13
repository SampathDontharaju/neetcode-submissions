class Solution {
    public int[] dailyTemperatures(int[] temperatures) {


        Stack<Integer> st = new Stack<>();

        int[] res = new int[temperatures.length];

        for (int i=0; i<temperatures.length; i++){
            if(st.isEmpty()){
                st.push(i);
            }
            else{
                while(!st.isEmpty() && temperatures[i] > temperatures[st.peek()]){
                    res[st.peek()] = i - st.peek();
                    st.pop();
                }
                st.push(i);
            }
        }

        while(!st.isEmpty()){
            res[st.peek()] = 0;
            st.pop();
        }
        return res;
    }
}
