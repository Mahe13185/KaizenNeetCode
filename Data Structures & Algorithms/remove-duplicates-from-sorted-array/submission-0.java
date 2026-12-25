class Solution {
    public int removeDuplicates(int[] arr) {
       int index = 0;
       if (arr.length == 0) {
            return 0;
        }
       for(int i=0;i<arr.length -1;i++){
        if(arr[i] != arr[i+1]){
            arr[index] = arr[i];
            index++;
        }
       } 
        arr[index] = arr[arr.length - 1];
        index++;

       return index;
    }
}