public class Task05 {
    void main() {
        int row = 5;
        int col;
        int a;

        for (col = 0; col <= row; col++ )
        {
            for (a = 1; a <= col; a++)
            {
                System.out.printf("*");
            }
            System.out.println();
        }

    }
}
