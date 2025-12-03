public class Patterns {
    public static void main(String[] args) {
        int size = 5;    
        if(args.length == 1)
            size = Integer.parseInt(args[0]); 

        for(int x = 1; x <= size; x++){
            for(int y = 1; y <= x; y++){
                System.out.print("*");
            }
	     System.out.print("\t");
				 
       for(int s = x; s < size; s++) 
        System.out.print(" ");
      
      for(int m = 1; m <= x; m++)
        System.out.print("* ");
            System.out.println(); 
        }
	


    }
}
