import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Bnode {
	private final int x;
	private Bnode esq, dir;
	
	public Bnode(int x){
		this.x = x;
		esq = dir = null;
	}

	public int getX() {
		return x;
	}

	public Bnode getDir() {
		return dir;
	}

	public Bnode getEsq() {
		return esq;
	}

	public void add(int valor){
		if(valor > x){
			if(dir == null) dir = new Bnode(valor);
			else dir.add(valor);
		}
		else{
			if(esq == null) esq = new Bnode(valor);
			else esq.add(valor);
		}
	}
	
	public void show(){
		if(esq!=null){
			esq.show();
		}
		System.out.println(x);
		if(dir!=null){
			dir.show();
		}
	}
	
	public int size(){
		int se=0, sd=0;
		if(esq!=null) se = esq.size();
		if(dir!=null) sd = dir.size();
		return 1 + se + sd;
		
	}
	
	public int soma(){
		int se=0, sd=0;
		if(esq!=null) se = esq.soma();
		if(dir!=null) sd = dir.soma();
		return x + se + sd;
		
	}
	
	public boolean contains(int valor) {
		if (x == valor) return true;
		
		if (valor > x) {
			if (dir != null) return dir.contains(valor);
			else return false;
		}
		else {
			if (esq != null) return esq.contains(valor);
			else return false;
		}
	}
	
	public int min() {
		if (esq != null) return esq.min();
		else return x;
	}
	
	public int max() {
		if (dir != null) return dir.max();
		else return x;
	}
	
	public int altura() {
		if (esq != null && dir != null) return Math.max(dir.altura(), esq.altura()) + 1;
		if (dir != null) return dir.altura() + 1;
		if (esq != null) return esq.altura() + 1;
		else return 1;
	}
	
	public int folhas() {
		if (esq != null && dir != null) return esq.folhas() + dir.folhas();
		if (esq != null) return esq.folhas();
		if (dir != null) return dir.folhas();
		else return 1;
	}
	
	public int nosInternos() {
		if (esq != null && dir != null) return esq.nosInternos() + dir.nosInternos() + 1;
		if (esq != null) return esq.nosInternos() + 1;
		if (dir != null) return dir.nosInternos() + 1;
		else return 0;
	}
	
	public int getProfundidade(int valor) {
		if (valor == x) return 1;
		if (valor > x) return dir.getProfundidade(valor) + 1;
		else return esq.getProfundidade(valor) + 1;
	}
	
	public boolean validar(int limiteInferior, int limiteSuperior) {
		if (x >= limiteInferior && x <= limiteSuperior) {
			if (esq != null && dir != null) return esq.validar(limiteInferior, x) && dir.validar(x, limiteSuperior);
			if (esq != null) return esq.validar(limiteInferior, x);
			if (dir != null) return dir.validar(x, limiteSuperior);
			else return true;
		} else return false;
	}
	
	public boolean saoIguais(Bnode other) {
		if (esq != null && dir != null) return x == other.x && esq.saoIguais(other.esq) && dir.saoIguais(other.dir);
		if (esq != null) return x == other.x && other.esq != null && other.dir == null && esq.saoIguais(other.esq);
		if (dir != null) return x  == other.x && other.dir != null && other.esq == null && dir.saoIguais(other.dir);
		else return x == other.x && other.esq == null && other.dir == null;
	}
	
	public boolean saoSimilares(Bnode other) {
		if (esq != null && dir != null) return esq.saoSimilares(other.esq) && dir.saoSimilares(other.dir);
		if (esq != null) return other.esq != null && other.dir == null && esq.saoSimilares(other.esq);
		if (dir != null) return other.dir != null && other.esq == null && dir.saoSimilares(other.dir);
		else return other.esq == null && other.dir == null;
	}
	
	public void inverter() {
		Bnode aux = dir;
		dir = esq;
		esq = aux;
		if (dir != null) dir.inverter();
		if (esq != null) esq.inverter();
	}
	
	public List<Integer> findPath(int valor) {
		if (x == valor) return List.of(valor);

		Bnode nextNode;

		if (valor > x) nextNode = dir;
		else nextNode = esq;

		if (nextNode == null) throw new NoSuchElementException("Not found");
		List<Integer> path = new ArrayList<>(List.of(x));
		path.addAll(nextNode.findPath(valor));
		return path;
	}

	private Integer utilMin(Integer a, Integer b) {
		if (a != null && b != null) return Math.min(a, b);
		if (a == null) return b;
		return a;
	}

	public Integer inOrderSuccessor(int valor) {
		if (valor == x) {
			if (dir != null) return dir.min();
			else return null;
		}

		if (valor > x) {
			if (dir == null) return null;
			else return dir.inOrderSuccessor(valor);
		}

//		valor < x
		else {
			if (esq == null) return x;
			else return utilMin(x, esq.inOrderSuccessor(valor));
		}
	}
	
	public Integer findLowestCommonAncestor(int valorP, int valorQ) {
		Bnode nextNode;

		if (valorP > x && valorQ > x) nextNode = dir;
		else if (valorP < x && valorQ < x) nextNode = esq;
		else return x;

		if (nextNode == null) return null;
		if (nextNode.x == valorP || nextNode.x == valorQ) return x;
		return nextNode.findLowestCommonAncestor(valorP, valorQ);

	}

	public void printLevelK(int k) {
		if (k == 0)  System.out.print(x + " ");

		else {
			if (esq != null) esq.printLevelK(k - 1);
			if (dir != null) dir.printLevelK(k - 1);
		}
	}

	public int sumLevelK(int k) {
		if (k == 0) return x;

		else {
			int soma = 0;
			if (dir != null) soma += dir.sumLevelK(k - 1);
			if (esq != null) soma += esq.sumLevelK(k - 1);
			return soma;
		}
	}
	
}