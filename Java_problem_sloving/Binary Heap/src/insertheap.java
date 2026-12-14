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
    public static void main(String[] args) {
        int[] a={10,15,20,30,5,25,40};
//        insertheap1(a,a.length);
       for(int i=1;i<a.length;i++)
           inserth(a,i);
        for(int i:a)
           System.out.println(i+" ");
    }
}
