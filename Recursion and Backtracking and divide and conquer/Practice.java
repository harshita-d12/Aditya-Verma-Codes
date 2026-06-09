import java.util.*;
public class Practice {
    public static void printn21(int n ){
        if(n == 1){
            System.out.print(1+" ");
            return;
        }
        System.out.print(n+" ");
        printn21(n-1);

    }
    public static void printoneToN(int n){
        if(n==1){
            System.out.print(n+" ");
            return;
        }
        printoneToN(n-1);
        System.out.print(n+" ");
    }
    public static int factCalculate(int n){
        if(n == 0){
            return 1;
        }
        return n * factCalculate(n-1);
    }
    public static int sum(int n ){
        if(n==0){
            return  0;
        }
        return  n + sum(n-1);
    }
    public static int fibo(int n ){
        if(n==0 || n==1){
            return n ;
        }
        return fibo(n-1) + fibo(n-2);
    }
    public static boolean isSorted(int arr[] , int n)
    {
        if(n==0 || n == 1){
            return true ;
        }
        return arr[n-1] >= arr[n-2] && isSorted(arr, n-1);
    }
    public static int firstOccurrence(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == key){
            return i ;
        }
        return firstOccurrence(arr, key, i+1);
    }
    public static int lastOccurence(int arr[], int key, int i){
        if(i == -1){
            return - 1;
        }
        else if(arr[i] == key){
            return i ;
        }
        return lastOccurence(arr, key, i-1);
    }
    public static int power(int x, int n ){
        if(n == 0){
            return 1;
        }
        return x * power(x, n-1);
    }
    public static int powerOP(int x, int n){
        if(n==0){
            return 1;
        }
        int halfSq = power(x, n/2) * power(x, n/2);
        if( n % 2 != 0){
            return x * halfSq ;
        }
        return halfSq ;
    }
    // Tiliing porblem 
    public static int ways(int n){
        if(n == 0 || n == 1){
            return 1 ;
        }
        // vertical choice
        int vertical = ways(n - 1);

        // horizontal choice 
        int horizontal =  ways(n - 2);

        return vertical + horizontal ;
    }
    //Remove duplicate
    public static void duplicate(String str, StringBuilder ans , boolean map[], int index){
        if(index == str.length()){
            System.out.println(ans);
            return ;
        }
        char ch = str.charAt(index);
        if(map[ch - 'a'] == true){
            duplicate(str, ans, map, index + 1);
        }else{
            map[ch-'a'] = true ;
            duplicate(str, ans.append(ch), map, index+1);
        }

    }
    // Friends pairing problem 
    public static int pairingWays(int n){
        if(n == 1 || n ==2 ){
            return 1 ;
        }
        int single = pairingWays(n -1);
        int pair = pairingWays(n- 2);
        return single + pair ;
    }

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // printn21(n);
        // System.out.println("-------------x");
        // printoneToN(n);
        // System.out.println();
        // System.out.println(factCalculate(n));
        // System.out.println();
        // System.out.println(sum(n));
        // System.out.println(fibo(n));

        // int arr[] = {1,2,3,4,5};
        // int n = arr.length;
        // int arr2[] = {1,2,5,6,4,2};
        // int m = arr2.length;
        // int arr3[] = {};
        // int o = arr3.length;
        // int arr4[] = {5};
        // int p = arr4.length;

        // System.out.println(isSorted(arr, n));
        // System.out.println(isSorted(arr2, m));
        // System.out.println(isSorted(arr3, o));
        // System.out.println(isSorted(arr4, p));


        // int arr[] = {8, 6, 9, 5, 10, 4, 5, 13};
        // int key = 5 ;
        // int i = 0 ;
        // System.out.println(firstOccurrence(arr, key , i));
        // int arr[] = {8, 6, 9, 5, 10, 4, 5, 13};
        // int key = 5 ;
        // int i = arr.length-1 ;
        // System.out.println(lastOccurence(arr, key, i));

        // System.out.println(power(7, 3));
        // System.out.println(powerOP( 5, 4));

        // System.out.println(ways(4));
        // String str = "aapnacollege";
        // boolean map[] = new boolean[27];
        // int index = 0;
        // StringBuilder ans = new StringBuilder();
        // duplicate(str, ans, map, index);

        System.out.println(pairingWays(1));
        System.out.println(pairingWays(2));
        System.out.println(pairingWays(5));
        
    }
    
}
