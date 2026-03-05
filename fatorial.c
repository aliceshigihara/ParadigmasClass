#include <stdio.h>
#include <math.h>

int main() {
    int n, i;
    int f = 1;

    printf("numero inteiro: ");
    scanf("%d", &n);

    for (i = 1; i <= n; ++i) {
        f *= i;
    }
    printf("fatorial de %d = %llu\n", n, f);
}