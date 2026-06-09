public class backtrackingPractice{
    public static void printSubset(String str, StringBuilder ans, int i){
        //Base Case
        if(i == str.length()){
            if(ans.length() == 0){
                System.out.println("null");
                
            }else{
                System.out.println(ans);
            }
            return ;
        }
        //Recursion
        //yes choice 
        printSubset(str, ans.append(str.charAt(i)), i+1);
        //Backtracking strep
        ans.deleteCharAt(ans.length() - 1);
        //No choice 
        printSubset(str, ans, i+1);

    }
    public static void main(String[] args) {
        String str = "abc";
        StringBuilder ans = new StringBuilder();
        int i = 0 ;
        printSubset(str, ans,i);
        
    }
}