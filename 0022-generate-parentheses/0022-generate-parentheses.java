class Solution {
    public List<String> generateParenthesis(int n) {

        ArrayList<String> res=new ArrayList<>();
        gp(n,0,0,"",res);
        return res;
        
    }
    void gp(int n, int open,int close,String str,ArrayList<String> res)
    {
        if(str.length()==n*2)
        {
            res.add(str);
            return;

        }
        if(open<n)
        gp(n,open+1,close,str+"(",res);
        if(close<open)
        gp(n,open,close+1,str+")",res);
    }
}