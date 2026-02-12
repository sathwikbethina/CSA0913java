class MaximumTest {

    public static <T extends Comparable<T>> T largest(T a, T b, T c) {

        T max = a;

        if (b.compareTo(max) > 0)
            max = b;

        if (c.compareTo(max) > 0)
            max = c;

        return max;
    }

    public static void main(String[] args) {

        System.out.println(largest(10, 20, 15));          
        System.out.println(largest(3.5, 2.1, 4.8));       
        System.out.println(largest("Apple", "Banana", "Mango")); 
    }
}
