import java.util.Arrays;
import java.util.Random;
public class randomInsertion {
    public static void insertionSort(int arr[]){
        // int[] arr={7,8,3,1,2};
        for(int i=0;i< arr.length;i++){
            int cur = arr[i];
            int prev = i-1;
            while(prev>=0 && arr[prev]>cur){
                arr[prev+1]=arr[prev];
                prev--;
            }
            arr[prev+1]=cur;
        }
        System.out.println("sorted array: "+Arrays.toString(arr));
    }
    public static void selectionSort(int arr[]){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int smallest = i;
            for(int j=i+1;j<n;j++){
                if(arr[smallest]>arr[j]){
                    smallest=j;
                }
            }
            int temp=arr[smallest];
            arr[smallest]=arr[i];
            arr[i]=temp;
        }
        System.out.println("sorted array(selection): "+Arrays.toString(arr));
    }
    public static void main(String[] args) {
        Random rndm = new Random();
        int size = rndm.nextInt(301) + 200; // size between 200–500
        int[] arr = new int[size];
        // int[] a ={7,8,3,1,2}; 
        // insertionSort(a);
        // selectionSort(a);
        for (int i = 0; i < size; i++) {
            arr[i] = rndm.nextInt(301)+200; // range 0–500
        }
        insertionSort(arr);
    }
}
