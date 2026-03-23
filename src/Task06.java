public class Task06 {
    void main() {
        int row = 4;
        int col;

        for (col = row; col >= 0; col-- )
        {
            for (row = col; row >= 0; row-- )
            {
                System.out.printf("*");
            }
            System.out.println();
        }
    }
}
