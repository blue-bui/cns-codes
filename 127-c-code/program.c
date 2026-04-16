#include <stdio.h>
#include <string.h>

int main() {
    char a[100], b[100];
    printf("Enter text: ");
    scanf("%[^\n]", a);

    int len = strlen(a);

    printf("\nAND Operation: ");
    for(int i=0;i<len;i++) {
        printf("%c", a[i] & 127);
    }

    printf("\nOR Operation: ");
    for(int i=0;i<len;i++) {
        printf("%c", a[i] | 127);
    }

    printf("\nXOR Operation: ");
    for(int i=0;i<len;i++) {
        printf("%c", a[i] ^ 127);
    }

    return 0;
}