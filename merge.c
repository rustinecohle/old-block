#include<stdio.h>
#include<stdlib.h>

// merge two sorted halves: arr[left..mid] and arr[mid+1..right]
void merge(int arr[], int left, int mid, int right){
    int i, j, k;
    int n1 = mid - left + 1;
    int n2 = right - mid;
    int *L = malloc(n1 * sizeof(int));
    int *R = malloc(n2 * sizeof(int));
    if(L==NULL || R==NULL){
        printf("memory allocation failed\n");
        free(L);
        free(R);
        return ;
    }
    for(i=0;i<n1;i++){
        L[i] = arr[left + i];           // copy left half
    }
    for(j=0;j<n2;j++){
        R[j] = arr[mid + 1 + j];        // copy right half
    }
    i=0; j=0; k=left;
    while(i<n1 && j<n2){
        if(L[i] <= R[j]){               // <= keeps the sort stable
            arr[k] = L[i];
            i++;
        }
        else {
            arr[k] = R[j];
            j++;
        }
        k++;
    }
    while(i<n1){                        // leftover from left half
        arr[k] = L[i];
        i++;
        k++;
    }
    while(j<n2){                        // leftover from right half
        arr[k] = R[j];
        j++;
        k++;
    }
    free(L);
    free(R);
}

void mergeSort(int arr[], int left, int right){
    int mid;
    if(left >= right){                  // base case: 0 or 1 element
        return ;
    }
    mid = left + (right - left) / 2;
    mergeSort(arr, left, mid);          // sort left half
    mergeSort(arr, mid + 1, right);     // sort right half
    merge(arr, left, mid, right);       // merge the two sorted halves
}

void printArray(int arr[], int n){
    int i;
    for(i=0;i<n;i++){
        printf("%d ", arr[i]);
    }
    printf("\n");
}

int main(){
    int n, i;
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
    printf("enter %d elements\n", n);
    for(i=0;i<n;i++){
        scanf("%d", &arr[i]);
    }
    printf("before sorting: ");
    printArray(arr, n);
    mergeSort(arr, 0, n - 1);
    printf("after sorting: ");
    printArray(arr, n);
    free(arr);
    return 0;
}
