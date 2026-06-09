import java.util.*;
public class binaryString {
    public static List<String> generateBinary(int n){
        List<String> result = new ArrayList<>();
        gen2(n, "", 0, result);
        return result;
    }
    public static void gen2(int n, String str, int lastDigit, List<String> result){
        if(n==0){
            result.add(str);
            return;
        }
        gen2(n-1, str+"0", 0, result);
        gen2(n-1, str+"1", 1, result);
    }
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    System.out.println(generateBinary(n));
    
   }
}
