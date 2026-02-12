class eualt {
    public static void main(String[] args) {
        int i, j, space;
        int rows = 5;   
        for (i = 1; i <= rows; i++) {
            for (space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }
            for (j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
