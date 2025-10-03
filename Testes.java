package Classes;

public class Testes {

	public static void main(String[] args) {
		Jogo j = new Jogo();
		j.titulo = "Snake";
		j.genero = "Ação";
		j.preco  = 15;
		
		Jogo j2 = new Jogo();
		j2.titulo = "FF";
		j2.genero = "Guerra";
		j2.preco  = 180;
		
		Plataforma p = new Plataforma();
		p.sistemaOperacional = "Windows";
		p.versao = "11";
		p.pais = "Brasil";
		p.preco = 485.99;
		
		j.plataforma = p;
		j2.plataforma = p;
		
		exibirJogo(j);
		exibirJogo2(j2);
		//exibirPlataforma(p);

	}
	
	public static void exibirJogo(Jogo j) {
		System.out.println("Jogo");
		System.out.println("Título: " + j.titulo);
		System.out.println("Genêro: " + j.genero);
		System.out.println("Preço: R$" + String.format("%.2f", j.preco));//2 casa após a vírgula
		
		exibirPlataforma(j.plataforma);
		
	}
	
	public static void exibirJogo2(Jogo j2) {
		System.out.println("\nJogo 2");
		System.out.println("Título: " + j2.titulo);
		System.out.println("Genêro: " + j2.genero);
		System.out.println("Preço: R$" + String.format("%.2f", j2.preco));
		exibirPlataforma(j2.plataforma);
		
	}
	
	public static void exibirPlataforma (Plataforma p) {
		System.out.println("\nPlataforma");
		System.out.println("Sistema Operacional: " + p.sistemaOperacional);
		System.out.println("Versão: " + p.versao);
		System.out.println("Pais: " + p.pais);
		System.out.println("Preço: R$" + String.format("%.2f", p.preco));
	}

}


