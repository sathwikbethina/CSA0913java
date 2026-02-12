class Data<T>
 {
    T v;

    void read(T v) {
        this.v = v;
    }

    void display() {
        System.out.println(v);
    }
}

public class GenericReadDemo {
    public static void main(String[] args)
     {

        Data<Integer> A = new Data<>();
        A.read(100);
        A.display();

        Data<String> A1 = new Data<>();
        A1.read("Hello Java");
        A1.display();
    }
}
