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
    public static void main(String[] args) {
        int[] a={50,40,20,15,30,10,5,60};
        insertheap1(a,a.length);
       for(int i:a)
           System.out.println(i+" ");
    }
}
