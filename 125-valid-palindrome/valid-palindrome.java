class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        StringBuilder sir=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                sir.append(ch);
            }
        }
        String original =sir.toString();
        String rever=sir.reverse().toString();
        return original.equals(rever);
        
    }
}