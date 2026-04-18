import java.util.Scanner;

public class Program {
	public static void main(String[] args) {
//------exercício 1----------------------------------------------------------------------------------------------------
		Scanner scanner = new Scanner(System.in);
		int senhaInserida = 0, senhaCorreta = 2002;
		
		System.out.println("Digite a senha:");
		while (senhaInserida != senhaCorreta) {
			senhaInserida = scanner.nextInt();
			if (senhaInserida != senhaCorreta) System.out.println("Senha invalida.");
		}
		System.out.println("Acesso permitido.");
		
		scanner.close();
//------exercício 2----------------------------------------------------------------------------------------------------
		Scanner scanner = new Scanner(System.in);
		int coordenadaX = 1, coordenadaY = 1;
		String quadrante = "";
		
		System.out.println("Digite as coordenadas x e y:");
		while (coordenadaX != 0 && coordenadaY != 0) {
			coordenadaX = scanner.nextInt();
			coordenadaY = scanner.nextInt();
			if (coordenadaX > 0) {
				if (coordenadaY > 0) quadrante = "Primeiro";
				else quadrante = "Quarto";
			}
			else if (coordenadaX < 0) {
				if (coordenadaY > 0) quadrante = "Segundo";
				else quadrante = "Terceiro";
			}
			if (coordenadaX != 0 && coordenadaY != 0) System.out.println(quadrante + " quadrante.");
		}
		
		scanner.close();
//------exercício 3----------------------------------------------------------------------------------------------------
		Scanner scanner = new Scanner(System.in);
		int codigoInserido = 0, alcool = 0, gasolina = 0, diesel = 0;

		System.out.println("Digite os códigos:");
		while (codigoInserido !=  4) {
			codigoInserido = scanner.nextInt();
			if (codigoInserido == 1) alcool += 1;
			else if (codigoInserido == 2) gasolina += 1;
			else if (codigoInserido == 3) diesel += 1;
			else System.out.println("Código inválido.");
		}
		System.out.println("Muito obrigado.\nAlcool: " + alcool + "\nGasolina: " + gasolina + "\nDiesel: " + diesel);
		
		scanner.close();
	}
}
