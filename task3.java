import java.util.Arrays;
public class task3 {
    public static void bubblesort(int[] arr){
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            for(int j = 0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    //swap elements
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static int maxToys(int[] arr, int n, int k){
        bubblesort(arr);
        int count=0;
        int total=0;
        for(int i=0;i<n;i++){
            if(total+arr[i]<=k){
                total += arr[i];
                count++;
            }
            else{
                break;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[] arr={1,12,5,111,200,1000,10};
        int N = arr.length;
        int K = 50;
        int result=maxToys(arr, N, K);
        System.out.println("max num of toys u can buy: "+result);
    }
}
