
// Merge sort


// public class practise {
    
//     public static void printArray(int arr []){

//         for (int i = 0; i < arr.length ;i++){
//             System.out.print(arr[i] +" ");
//         }
//         IO.println();
//     }

//     public static void mergeSort(int arr[] , int si , int ei){

//         // base case
//         if(si >= ei){
//             return ;
//         }

//         //kaam

//         int mid = si + (ei-si) / 2;

//         mergeSort(arr, si , mid);
//         mergeSort(arr,mid+1 , ei);

//         merge(arr , si , mid , ei);
//     }    

//     public static void merge(int arr[] , int si , int mid , int ei){

//         int temp[] = new int[ei-si+1];

//         int i = si;
//         int j = mid+1;
//         int k = 0;

//         while(i  <= mid && j <= ei){
//             if(arr[i] <= arr[j]){
//                 temp[k++] = arr[i++];
//             }else{
//                 temp[k++] = arr[j++];
//             }
//         }

//         while(i <= mid){
//             temp[k++] = arr[i++];
//         }

//         while(j <= ei){
//             temp[k++] = arr[j++];
//         }

//         for( int k1 = 0 , i1 = si ; k1 < temp.length ; k1++,i1++){
//             arr[i1] = temp[k1];
//         }

//     }

//     void main(){

//         int arr[] = {6,3,9,5,2,8};

//         mergeSort(arr , 0 , arr.length-1);

//         printArray(arr);

//     }

// }










// Quick Sort


// public class practise{

//     public static void printArray(int arr[]){
//         for(int i = 0; i< arr.length ; i++){
//             IO.print(arr[i] +" ");
//         }
//     }


//     public static void quickSort(int arr [] , int si , int ei){

//         if(si >= ei){
//             return ;
//         }

//         int pidx = partition(arr , si , ei);

//         quickSort(arr , si , pidx - 1);

//         quickSort(arr , pidx +1 , ei);

//     }


//     public static int partition(int arr [] , int si , int ei){

//         int pivot  = arr[ei];

//         int i = si -1;

//         for( int j = si ; j < ei ;j++){
//             if(arr[j] <= pivot){
//                 i++;

//                 int temp = arr[i];
//                 arr[i] = arr[j];
//                 arr[j] = temp;
//             }
//         }

//         i++;

//         int temp = arr[ei];
//         arr[ei] = arr[i];
//         arr[i] = temp;

//         return i;
//     }


//     void main(){

//         int arr[] = {6,3,9,5,2,8};

//         quickSort(arr,0,arr.length -1);

//         printArray(arr);



//     }
// }
















// search in roatated array


// public class practise{

//     public static int search(int arr [],int target , int si , int ei){


//         // base case 
//         if(si > ei){
//             return -1;
//         }

//         int mid = si + (ei - si)/2;

//         if(arr[mid] == target){
//             return mid;
//         }else if(arr[si] <= arr[mid]){

//             if(arr[mid] >= target && target >= arr[si]){
//                 return search(arr,target , si , mid);
//             }else{
//                 return search(arr,target , mid+1 , ei);
//             }
//         }else{
//             if(arr[mid] <= target && target <= arr[ei] ){
//                 return search(arr,target,mid+1,ei);
//             }else{
//                 return search(arr,target,si,ei);
//             }
//         }

//     }


//     public static void main(String args[]){


//         int arr [] = {4,5,6,7,0,1,2};
//         int target = 5;

//         int index = search(arr ,target , 0 , arr.length -1  );

//         IO.println(index);

//     }
// }











// Q1). of problem solving





