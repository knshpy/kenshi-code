# include <stdio.h>

int main() {
    int x = 3;
    int y = -5;
    int sum = x * y;

    printf("Hello\n");
    printf("%d\n", sum);

    int array[10] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
    printf("%d\n", array);
    printf("%d\n", array[5]);

    int average;
    
    int grades[5] = {81, 76, 90, 87, 92};  

    grades[0] = 80;
    grades[2] = 90;

    average = (grades[0] + grades[1] + grades[2]) / 3;
    printf("The average of the 3 grades is: %d\n", average);

    int cube[3][3] = {
        {1, 2, 3},
        {4, 5, 6},
        {7, 8, 9}
    };

    return 0;
}