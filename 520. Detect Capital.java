class Solution {
    public boolean detectCapitalUse(String word) {
        int upper=0;
        int lower=0;
        for(char g:word.toCharArray()){
            if(Character.isUpperCase(g)){
                upper++;
            }
            else{
                lower++;
            }}
            if(upper==word.length()||lower==word.length()||upper==1&&Character.isUpperCase(word.charAt(0))){
              return true;
            }
       
        
        return false;
    }
}
