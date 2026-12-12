class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> result=new ArrayList<>();

        generate(0,0,result,n,new StringBuilder());
        return result;
        
    }

    private void generate(int open ,int close,List<String> result,int n,StringBuilder sb){
        if(close==n){
            result.add(sb.toString());
        }

        if(open<n){
            sb.append("(");
            generate(open+1,close,result,n,sb);
             sb.deleteCharAt(sb.length()-1);
        }

        if(close<n&&close<open){
            sb.append(")");
            generate(open,close+1,result,n,sb);
            sb.deleteCharAt(sb.length()-1);
        }
       

    }
}
