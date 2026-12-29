class Solution {
    public int getLeastFrequentDigit(int n) {
        HashMap<Integer, Integer> h = new HashMap<>();
        while(n!=0){
        int rem = n%10;
        h.put(rem, h.getOrDefault(rem,0)+1);
        n= n/10;
        }
        int res=Integer.MAX_VALUE;
        int digit = 0;
        for(int i: h.keySet()){
            int value = h.get(i);
            if(i< digit && value == res){
                res = value;
                digit = i;
            }else if(value<res){
                digit= i;
                res = value;
            }
        }
        return digit;
    }
}