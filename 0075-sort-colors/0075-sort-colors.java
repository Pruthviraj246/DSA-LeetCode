class Solution {
    // public void sortColors(int[] arr) {
    //     boolean swapped;
    //     for (int i = 0; i < arr.length; i++) {
    //         swapped = false;
    //         for (int j = 1; j < arr.length - i; j++) {
    //             if (arr[j] < arr[j - 1]) {
    //                 int temp = arr[j];
    //                 arr[j] = arr[j - 1];
    //                 arr[j - 1] = temp;
    //                 swapped = true;
    //             }
    //         }
    //         if (!swapped) {
    //             break;
    //         }
    //     }
    // }O(n2)

    public void sortColors(int[] arr) {
        int low=0;
        int mid=0;
        int high=arr.length-1;
        while(mid<=high){
            if(arr[mid]==0){
                swap(arr,low,mid);
                low++;
                mid++;
            }else if(arr[mid]==1){
                mid++;
            }else{  
                swap(arr,mid,high);
                high--;
            }
        }
    }

    static void swap(int[] arr, int first, int second) {
    int temp = arr[first];
    arr[first] = arr[second];
    arr[second] = temp;
}

     
}