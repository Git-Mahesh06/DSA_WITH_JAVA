public class insertheap {
    static void insertheap1(int[] a,int n){
        int t=a[n-1];
        int i=n-1;
        while(i>=1 && a[i/2]<t){
            a[i]=a[i/2];
            i=i/2;
        }
      a[i]=t;
    }
    static void inserth(int[] a, int n){

        int t=a[n];
        int i=n;
        while(a[i/2]<t && i>0){
            a[i]=a[i/2];
            i=i/2;
        }
        a[i]=t;
    }
    static int delete(int[] a,int n){
        int val=a[0];
        a[0]=a[n-1];
        int i=0,j=1;
        while(j<n-1) {
            if (a[j + 1] > a[j] && j<n-1)
                j = j + 1;
            if (a[i] < a[j]) {
                int t = a[i];
                a[i] = a[j];
                a[j]=t;
                i=j;
                j=j*2;
            }
            else break;
        }
        return val;
    }
    public static void main(String[] args) {
        int[] a={10,15,20,30,5,25,40};
//        insertheap1(a,a.length);
       for(int i=1;i<a.length;i++)
           inserth(a,i);
        for(int i:a)
           System.out.print(i+" ");
        System.out.println();
      //  System.out.println(delete(a,a.length));

        System.out.println();
        for(int i=a.length-1;i>=1;i--){
            int v=delete(a,i);
            a[i]=v;
        }
        for(int i:a)
            System.out.print(i+" ");
    }
}
