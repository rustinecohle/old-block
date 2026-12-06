#include <stdio.h>

int fibo(int n)
{
    if (n == 0)
        return 0;
    if (n == 1)
        return 1;

    return fibo(n - 1) + fibo(n - 2);
}

int main()
{
    int n;
    scanf("%d", &n);

    if (n < 0)
    {
        printf("error for negative numbers\n");
        return 0;
    }
    for(int i=1; i<=n; i++){
        printf("%lld ", fibo(n));
    }
    return 0;
}