import java.util.Scanner;

public class io {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        double last,now;

        System.out.println("last:");
        last=sc.nextInt();
        System.out.println("now:");
        now=sc.nextInt();

        double ret=(now-last)/last;
        System.out.printf("%.2f%%",ret*100);

        sc.close();
    }
}
