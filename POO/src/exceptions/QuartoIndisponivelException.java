package exceptions; // Este arquivo pertence à pastinha 'exceptions'


    // Exceção Personalizada
    // Imagine que o Java já vem com vários "Alarmes" de fábrica:
    // ArithmeticException: "Ei, você dividiu por zero!"
    // NullPointerException: "Ei, isso aqui está vazio!"

    // classe filha da classe exception
public class QuartoIndisponivelException extends Exception {
    
    // Construtor
    public QuartoIndisponivelException(int numeroQuarto) {
        // A sua classe QuartoIndisponivelException é novata, ela não sabe segurar um texto de erro sozinha.
        // Quem sabe segurar o texto é a "Classe Mãe" dela (a Exception).
        // O código usa o super para entregar essa frase para o sistema do Java guardar.
        // Depois, quando o erro aparecer na tela vermelha, é essa frase que o Java vai mostrar, porque a "Mãe" guardou ela.
        super("O quarto " + numeroQuarto + " já está ocupado ou não disponível para o período!");
    }
}