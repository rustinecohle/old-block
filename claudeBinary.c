#include<stdio.h>
#include<stdlib.h>

// iterative binary search: returns index of key, or -1 if not found
int binarySearch(int arr[], int n, int key){
    int low = 0;
    int high = n - 1;
    int mid;
    while(low <= high){
        mid = low + (high - low) / 2;   // avoids overflow of (low+high)/2
        if(arr[mid] == key){
            return mid;
        }
        else if(arr[mid] < key){
            low = mid + 1;              // key is in the right half
        }
        else {
            high = mid - 1;             // key is in the left half
        }
    }
    return -1;
}

// recursive binary search: same idea, the range shrinks by recursion
int binarySearchRecursive(int arr[], int low, int high, int key){
    int mid;
    if(low > high){                     // base case: range is empty
        return -1;
    }
    mid = low + (high - low) / 2;
    if(arr[mid] == key){
        return mid;
    }
    else if(arr[mid] < key){
        return binarySearchRecursive(arr, mid + 1, high, key);
    }
    else {
        return binarySearchRecursive(arr, low, mid - 1, key);
    }
}

int main(){
    int n, i, key, result;
    int *arr;
    printf("enter number of elements\n");
    scanf("%d", &n);
    if(n<=0){
        printf("invalid size\n");
        return 1;
    }
    arr = malloc(n * sizeof(int));
    if(arr==NULL){
        printf("memory allocation failed\n");
        return 1;
    }
    printf("enter %d elements in SORTED (ascending) order\n", n);
    for(i=0;i<n;i++){
        scanf("%d", &arr[i]);
    }
    printf("enter element to search\n");
    scanf("%d", &key);

    result = binarySearch(arr, n, key);
    if(result == -1){
        printf("iterative: %d not found\n", key);
    }
    else {
        printf("iterative: %d found at index %d (position %d)\n", key, result, result + 1);
    }

    result = binarySearchRecursive(arr, 0, n - 1, key);
    if(result == -1){
        printf("recursive: %d not found\n", key);
    }
    else {
        printf("recursive: %d found at index %d (position %d)\n", key, result, result + 1);
    }
    free(arr);
    return 0;
}
