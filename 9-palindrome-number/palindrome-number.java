class Solution {
    public boolean isPalindrome(int x) {
        int num = x;
        int r;
        int newNum=0;
        if(x < 0){
    return false;
}
       
        while(x!=0){
            r= x%10;
            x = x/10;
            newNum = newNum*10;
            newNum = newNum + r;        
    }
    
    if(num == newNum){
        return true;

    }
        return false;
    
}
}