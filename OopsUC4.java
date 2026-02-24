public class OopsUC4 {
    public static void main(String[] args) {

        int height = 7;
        int width = 5;

        for (int i = 0; i < height; i++) {

            // O
            for (int j = 0; j < width; j++) {
                if (i == 0 || i == height - 1 || j == 0 || j == width - 1)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.print("  ");

            // First O
            for (int j = 0; j < width; j++) {
                if (i == 0 || i == height - 1 || j == 0 || j == width - 1)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.print("  ");

            // P
            for (int j = 0; j < width; j++) {
                if (j == 0 || 
                    (i == 0 && j < width - 1) || 
                    (i == height / 2 && j < width - 1) || 
                    (j == width - 1 && i > 0 && i < height / 2))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.print("  ");

            // S
            for (int j = 0; j < width; j++) {
                if (i == 0 || 
                    i == height / 2 || 
                    i == height - 1 || 
                    (j == 0 && i < height / 2) || 
                    (j == width - 1 && i > height / 2))
                    System.out.print("*");
                else
                    System.out.print(" ");
            }

            System.out.println();
        }
    }
}