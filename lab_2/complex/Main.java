
public class Main {
    public static void main(String[] args) {

        Complex c1 = new Complex(5, 6);   
        Complex c2 = new Complex(3, 4);   

        Complex sum = c1.add(c2);
        Complex diff = c1.subtract(c2);


        c1.print();
        c2.print();
        sum.print();
        diff.print();

    }
}
