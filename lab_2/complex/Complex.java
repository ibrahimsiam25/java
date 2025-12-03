 class Complex {

    private int real;
    private int imag;

    public Complex(int real, int imag) {
        this.real = real;
        this.imag = imag;
    }

   public Complex(int x) {
        this.real =  this.imag = x ;
    }
    public Complex() {
         this.real =  this.imag = 0;
    }

    public Complex add(Complex other) {
        return new Complex(this.real + other.real, this.imag + other.imag);
    }


    public Complex subtract(Complex other) {
        return new Complex(this.real - other.real, this.imag - other.imag);
    }

    public void print() {

        if (real == 0 && imag == 0) {
            System.out.println("0");
            return;
        }

        if (real == 0) {
            if (imag == 1) {
                System.out.println("i");
            } else if (imag == -1) {
                System.out.println("-i");
            } else {
                System.out.println(imag + "i");
            }
            return;
        }

        if (imag == 0) {
            System.out.println(real);
            return;
        }

        if (imag == 1) {
            System.out.println(real + " + i");
        } else if (imag == -1) {
            System.out.println(real + " - i");
        } else if (imag > 0) {
            System.out.println(real + " + " + imag + "i");
        } else {
            System.out.println(real + " - " + (-imag) + "i");
        }
    }
}

