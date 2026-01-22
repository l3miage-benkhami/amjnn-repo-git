public class Main {
    public static void main(String[] args) {
        int[] myTable = new int[]{50, 40, 45, 10, 20, 30, 60} ;
        int K=5;
        TasK t = new TasK(K, myTable) ;
        t.addElem(15);
        // t.printHeap();
        for (int i : t.trier()) {
            System.out.println(i);
        }
    }
}
