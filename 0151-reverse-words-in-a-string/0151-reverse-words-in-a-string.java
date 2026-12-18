class Solution {
    public String reverseWords(String s) {
        StringBuilder word=new StringBuilder();
        List<String> list=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=' '){
                word.append(s.charAt(i));
            }
            else if(s.charAt(i)==' ' && !word.isEmpty()){
                list.add(word.toString());
                word.setLength(0);
            }
        }
        if (!word.isEmpty()) {
    list.add(word.toString());
}
        StringBuilder ans=new StringBuilder();
        for(int i=list.size()-1;i>=0;i--){
            ans.append(list.get(i));
            if(i!=0){
                ans.append(" ");
            }
        }
        return ans.toString();
        
    }
}