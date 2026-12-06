#include<stdio.h>

void merge(int arr[], int left, int mid, int right){
    int temp[100];
    int i = left;
    int j = mid + 1;
    int k = 0;
    while(i<=mid && j<=right){
        if(arr[i] <= arr[j]){
            temp[k] = arr[i];
            i++;
        }
        else {
            temp[k] = arr[j];
            j++;
        }
        k++;
    }
    while(i<=mid){                      // leftover from left half
        temp[k] = arr[i];
        i++;
        k++;
    }
    while(j<=right){                    // leftover from right half
        temp[k] = arr[j];
        j++;
        k++;
    }
    for(i=left, k=0; i<=right; i++, k++){
        arr[i] = temp[k];               // copy back into the original array
    }
}

void mergeSort(int arr[], int left, int right){
    int mid;
    if(left < right){
        mid = (left + right) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }
}

int main(){
    int arr[] = {38, 27, 43, 3, 9, 82, 10};
    int n = sizeof(arr) / sizeof(arr[0]);
    int i;

    printf("before sorting: ");
    for(i=0;i<n;i++){
        printf("%d ", arr[i]);
    }
    printf("\n");

    mergeSort(arr, 0, n - 1);

    printf("after sorting: ");
    for(i=0;i<n;i++){
        printf("%d ", arr[i]);
    }
    printf("\n");
    return 0;
}
