public class Task07 {
    void main() {
        int row = 5;
        int col;

        for (row = 1; row <= 5; row++)
        {
            for (col = 1; col <= 5; col++)
            {
                System.out.printf("*", row * col);
            }
            System.out.println();
        }
    }
}
