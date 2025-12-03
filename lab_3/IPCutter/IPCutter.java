import java.util.StringTokenizer;

public class IPCutter {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("no ip");
            return;
        }

        String ip = args[0];

        // 1 - split
        String[] myArray = ip.split("\\.");
        for (String s : myArray) {
            System.out.println(s);
        }

        System.out.println("-----------------------------------------");

        // 2 - StringTokenizer
        StringTokenizer st = new StringTokenizer(ip, "\\."); 
        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }
		
		System.out.println("-----------------------------------------");
		
	  //3. substring & indexOf
         while (ip.length() != 0) {
    int x = ip.indexOf('.');
    if (x != -1) {
        String temp = ip.substring(0, x);
        System.out.println(temp);
        ip = ip.substring(x + 1,ip.length());
    } else {
        System.out.println(ip); 
        ip = "";
    }
}

	}
}
