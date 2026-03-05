#include <stdio.h>

int main(){
    int d, i, temp;
    temp = 0;

    printf("digite um divisor: ");
    scanf("%d", &d);

    for(i = 1; i < d-1; i++){
        if(d % i == 0){
            temp += i;
        }
    }

    if(temp == d){
                printf("é numero perfeito, %d = %d\n", d, temp);
    } else printf("não é perfeito");
}