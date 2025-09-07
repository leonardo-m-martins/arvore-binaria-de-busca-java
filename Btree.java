
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;

public class Btree{
	private Bnode raiz;
	
	public Btree(){
		raiz = null;
	}
	
	public void add(int valor){
		if(raiz==null){
			raiz = new Bnode(valor);
		}
		else{
			raiz.add(valor);
		}
	}
	
	public void show(){
		if(raiz!=null){
			raiz.show();
		}
		else{
			System.out.println("Arvore Vazia");
		}
	}
	
	public int size(){
		if(raiz!=null){
			return raiz.size();
		}
		else{
			return 0;
		}
	}
	
	public int soma(){
		if(raiz!=null){
			return raiz.soma();
		}
		else{
			return 0;
		}
	}
	
	public boolean contains(int valor) {
		if (raiz == null) return false;
		else return raiz.contains(valor);
	}
	
	public Integer min() {
		if (raiz == null) return null;
		else return raiz.min();
	}
	
	public Integer max() {
		if (raiz == null) return null;
		else return raiz.max();
	}
	
	public int altura() {
		if (raiz == null) return 0;
		else return raiz.altura();
	}
	
	public int folhas() {
		if (raiz == null) return 0;
		else return raiz.folhas();
	}
	
	public int nosInternos() {
		if (raiz == null) return 0;
		else return raiz.nosInternos();
	}
	
	public int getProfundidade(int valor) {
		if (!raiz.contains(valor)) return -1;
		else return raiz.getProfundidade(valor);
	}
	
	public boolean validar() {
		if (raiz == null) return true;
		else return raiz.validar(Integer.MIN_VALUE, Integer.MAX_VALUE);
	}
	
	public boolean saoIguais(Btree other) {
		if (raiz == null && other.raiz == null) return true;
		if (!(raiz != null && other.raiz != null)) return false;
		return raiz.saoIguais(other.raiz);
		
	}
	
	public boolean saoSimilares(Btree other) {
		if (raiz == null && other.raiz == null) return true;
		if (!(raiz != null && other.raiz != null)) return false;
		return raiz.saoSimilares(other.raiz);
		
	}
	
	public void inverter() {
		if (raiz != null) raiz.inverter();
	}
	
	public List<Integer> findPath(int valor) {
		if (raiz == null) return List.of();

		try {
			return raiz.findPath(valor);
		} catch (NoSuchElementException e) {
			return List.of();
		}
	}
	
	public Integer inOrderSuccessor(int valor) {
		if (raiz == null) return null;
		return raiz.inOrderSuccessor(valor);
	}

	public Integer findLowestCommonAncestor(int valorP, int valorQ) {
		if (raiz == null) return null;
		return raiz.findLowestCommonAncestor(valorP, valorQ);
	}

 	public void printLevelK(int k){
		if (raiz == null) return;
		if (k < 0) return;
		raiz.printLevelK(k);
	}

	public int sumLevelK(int k) {
		if (raiz == null) return 0;
		if (k < 0) return 0;
		return raiz.sumLevelK(k);
	}

	public List<Integer> breadthFirstSearch() {
		List<Bnode> queue = new LinkedList<>();
		List<Integer> bfsList = new LinkedList<>();

		if (raiz == null) return List.of();
		queue.add(raiz);

		while (!queue.isEmpty()){
			Bnode bnode = queue.getFirst();
			if (bnode.getEsq() != null) queue.add(bnode.getEsq());
			if (bnode.getDir() != null) queue.add(bnode.getDir());
			bfsList.add(bnode.getX());
			queue.removeFirst();
		}

		return bfsList;

	}
	
}