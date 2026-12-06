#include <stdio.h>

int binarySearch(int arr[], int left, int right, int key)
{
    if (left > right)
        return -1;

    int mid = left + (right - left) / 2;

    if (arr[mid] == key)
        return mid;

    if (key < arr[mid])
        return binarySearch(arr, left, mid - 1, key);

    return binarySearch(arr, mid + 1, right, key);
}

int main()
{
    int arr[] = {1, 2, 3, 4, 5};
    int n = sizeof(arr) / sizeof(arr[0]);
    int key;

    scanf("%d", &key);

    int index = binarySearch(arr, 0, n - 1, key);

    if (index == -1)
        printf("Not found\n");
    else
        printf("Found at index %d\n", index);

    return 0;
}