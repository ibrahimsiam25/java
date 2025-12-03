public class Calc {

    public static void main(String[] args) {

        if (args.length == 0)
            System.out.println("not found operand 1");
        else if (args.length == 1)
            System.out.println("not found operator");
        else if (args.length == 2)
            System.out.println("not found operand 2");
        else {

            double num1 = Double.parseDouble(args[0]);
            double num2 = Double.parseDouble(args[2]);
            double result = 0;

            switch (args[1]) {
                case "+":
                    result = num1 + num2;
                    break;

                case "-":
                    result = num1 - num2;
                    break;

                case "x":
                case "X":
                    result = num1 * num2;
                    break;

                case "/":
                    if (num2 == 0) {
                        System.out.println("cannot divide by zero");
                        return;
                    }
                    result = num1 / num2;
                    break;

                default:
                    System.out.println("unknown operator");
                    return;
            }  

            System.out.println("result = " + result);
        }
    }
}
