public class sort {
    public static void main(String[] args)
    {
        int[] a={2,7,4,9,0,2,7};

        pop(a,7);

        for (int i=0;i<7;i++)
        {
            System.out.println(a[i]);
        }

        /*quick(a,0,6);
        for (int i=0;i<7;i++)
        {
            System.out.println(a[i]);
        }*/
    }

    private static void quick(int[] a, int s, int e)
    {
        if (s>e)
            return;
        int i=s,j=e,mid=a[(s+e)/2];
        while(i<=j)
        {
            while(a[i]<mid)
                i++;
            while(a[j]>mid)
                j--;
            if (i<=j)
            {
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;

                i++;
                j--;
            }
        }

        quick(a,s,j);
        quick(a,i,e);
    }

    private static void pop(int[] a, int n)
    {
        for (int i=0;i<n;i++)
        {
            for (int j=0;j<i;j++)
            {
                if (a[i]<a[j])
                {
                    int temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }
    }
}
