public class Main{
	public static void main(String[] args){
		Btree a = new Btree();
		Btree b = new Btree();
		Btree c = new Btree();
		
		int[] v = {50, 80, 40, 25, 70, 65, 15, 45};
		
		for(int i=0; i<v.length; i++){
			a.add(v[i]);
			b.add(v[i]);
			c.add(v[i] - 1);
		}

		System.out.println("a.show():");
		a.show();
		
		System.out.println("\nEXERCICIO 1:\n contem 70?: " + a.contains(70));
		System.out.println("\nEXERCICIO 2:\n Menor valor: " + a.min());
		System.out.println("\nEXERCICIO 3:\n Maior valor: " + a.max());
		System.out.println("\nEXERCICIO 4:\n Altura: " + a.altura());
		System.out.println("\nEXERCICIO 5:\n Folhas: " + a.folhas());
		System.out.println("\nEXERCICIO 6:\n Nos Internos: " + a.nosInternos());
		System.out.println("\nEXERCICIO 7:\n Profundidade de 70: " + a.getProfundidade(70));
		System.out.println("\nEXERCICIO 8:\n ABB eh valida: " + a.validar());
		System.out.println("\nEXERCICIO 9:\n ABB_A eh igual à ABB_B: " + a.saoIguais(b));
		System.out.println("\nEXERCICIO 10:\n ABB_A eh similar à ABB_C: " + a.saoSimilares(c));

		System.out.println("\nEXERCICIO 11:\n inverter A:");
		System.out.println("a.show():");
		a.inverter();
		a.show();
		
		System.out.println("\nEXERCICIO 12:\n Caminho para 45 em B: ");
		b.findPath(45).forEach(num -> System.out.print(" - " + num));
		System.out.println();

		System.out.println("\nEXERCICIO 13:\n Menor número maior que 45 em B: " + b.inOrderSuccessor(45) );
		System.out.println("\nEXERCICIO 14:\n LCA de 45 e 25 em B: " + b.findLowestCommonAncestor(45, 25));

		System.out.println("\nEXERCICIO 15:\n Nível 2 (considerando a raíz como nível 0) de B:");
		b.printLevelK(2);
		
		System.out.println("\nEXERCICIO 16:\n Soma do nível 2 (considerando a raíz como nível 0) de B: " + b.sumLevelK(2));

		System.out.println("\nEXERCICIO 17:\n Percurso em Largura de B:");
		b.breadthFirstSearch().forEach(num -> System.out.print(" - " + num));
		System.out.println();

	}
}