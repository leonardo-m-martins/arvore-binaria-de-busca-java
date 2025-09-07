public class BNode {
    private final int x;
    private BNode esq, dir;

    public BNode(int x) {
        this.x = x;
        esq = dir = null;
    }

    public void add(int valor){
        if (valor > x) {
            if (dir == null) dir = new BNode(valor);
            else dir.add(valor);
        }
        else {
            if (esq == null) esq = new BNode(valor);
            else esq.add(valor);
        }
    }
    public void show() {
//        System.out.println(x);
        if (esq != null) esq.show();
        System.out.println(x);
        if (dir != null) dir.show();
    }

    public int size() {
        int sizeEsq=0, sizeDir=0;
        if (esq != null) sizeEsq = esq.size();
        if (dir != null) sizeDir = dir.size();
        return 1 + sizeEsq + sizeDir;
    }

    public int soma() {
        int somaEsq=0, somaDir=0;
        if (esq != null) somaEsq = esq.soma();
        if (dir != null) somaDir = dir.soma();
        return x + somaEsq + somaDir;
    }
}