import java.util.Arrays;
public class selection {
    public static void selectionSort(int arr[]){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int smallest = i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[smallest]){
                    smallest=j;
                }
            }
            int temp=arr[smallest];
            arr[smallest]=arr[i];
            arr[i]=temp;
        }
        System.out.print("sorted array(selection): "+Arrays.toString(arr));
    }
    public static void main(String[] args) {
        int[] a ={7,8,3,1,2}; 
        selectionSort(a);
        for(int i=0; i < a.length;i++){
            System.out.print(a[i]);
        }
    }
}
