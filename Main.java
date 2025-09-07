public class Main {
    public static void main(String[] args){
        BTree a = new BTree();

        int[] v = {50, 80, 40, 25, 15, 70, 65, 45};

        for (int j : v) {
            a.add(j);
        }

        a.show();

        System.out.println("qtd de nós: " + a.size());
        System.out.println("soma de nós: " + a.soma());

    }
}