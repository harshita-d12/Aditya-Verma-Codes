import java.util.*;
public class Index {
    public static ArrayList<Integer>indexReturn(int arr[], int k){
        ArrayList<Integer> ans = new ArrayList<>();
        int i =0 , j = 0;
        int sum = 0;
        while(j < arr.length){
            //calculation
            sum += arr[j];
            if(sum<k){
                j++;
            }else if(sum >k){
                while(sum>k){
                    sum-=arr[i];
                    i++;
                }
                if(sum == k){
                    ans.add(i);
                    ans.add(j);
                }
                j++;
            }else if(sum==k){
                ans.add(i);
                ans.add(j);
                i++;
                j++;
            }
            
        }
        return ans;

    }
    public static void main(String args[]){
        int arr[] = {1, 2, 3, 7, 5};
        int k = 12 ;
        System.out.println(indexReturn(arr, k));

    }

}
