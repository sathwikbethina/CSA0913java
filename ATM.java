class ATM {
    public static void main(String[] args) {

        int[] denomination = {500, 2000, 200, 100}; 
        int[] notes = {10, 5, 8, 20};               

        int totalAmount = 0;

        for (int i = 0; i < denomination.length; i++) {
            totalAmount = totalAmount + (denomination[i] * notes[i]);
        }

        System.out.println("Total Amount Available in ATM: " + totalAmount);
    }
}