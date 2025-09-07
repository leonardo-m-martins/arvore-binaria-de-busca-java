public class BTree {
    private BNode raiz;

    public BTree() {
        raiz = null;
    }

    public void add(int valor){
        if (raiz == null) raiz = new BNode(valor);
        else {
            raiz.add(valor);
        }
    }

    public void show() {
        if (raiz != null) raiz.show();
        else System.out.println("Árvore vazia");
    }

    public int size() {
        if (raiz != null) return raiz.size();
        else return 0;

    }

    public int soma() {
        if (raiz != null) return raiz.soma();
        else return 0;
    }
}