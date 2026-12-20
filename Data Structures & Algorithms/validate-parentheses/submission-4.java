

class Solution {
    public boolean isValid(String s) {
       Stack<Character> res = new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('||s.charAt(i)=='['||s.charAt(i)=='{'){
                res.push(s.charAt(i));

            }
            else { if(res.isEmpty()){
                return false;
            } else{
                char ch = res.pop();
                switch(s.charAt(i)){
                    case '}': if(ch!='{') return false;
                    break;
                    case ')': if(ch!='(') return false;
                    break;
                    case ']': if(ch!='[') return false;
                    break;
                }
            }
            }
        }
        return res.isEmpty();
    }
}