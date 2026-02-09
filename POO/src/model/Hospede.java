package model; // Este arquivo pertence à pastinha 'model'

    // Ele define o que é um hóspede no seu sistema, mas não faz nada "inteligente" (não calcula contas, não reserva quartos).

//classe hospede 
public class Hospede {
    
    //Ninguém de fora (nem o Main, nem o HotelService) pode vir aqui e mudar o nome do hóspede diretamente. Eles não podem fazer hospede.nome = "Outro Nome". Isso é proibido para segurança dos dados.
    private String nome;
    private String cpf;
    private String telefone;

    // Construtor
    // Ele dita as regras para um hóspede "nascer".
    // Se você tentar criar um hóspede vazio, o Java vai dar erro. Isso garante que não existam hóspedes "fantasmas" sem dados no seu hotel.
    public Hospede(String nome, String cpf, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    // Getters: Ele permite que outras partes do sistema vejam (leiam) o nome.
    // Mas note que não existem "Setters" (métodos para alterar). Ou seja, você pode ver o nome, mas não pode mudá-lo. Uma vez criado, o hóspede é imutável nesse sistema.
    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    // Override: permite que uma subclasse forneça uma implementação específica para um método já definido na sua superclasse, mantendo a mesma assinatura (nome, parâmetros e retorno)
    // O toString ensina o Java a falar humano. Quando o Main pedir para imprimir a lista de hóspedes, vai aparecer bonitinho: "Fernando (CPF: 123.456)".
    @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
    }
    
    // Esse não é padrão do Java, foi criado para esse projeto.
    // Ele pega os dados e transforma numa linha de texto separada por ponto e vírgula (;).
    // Para salvar no bloco de notas depois.
    public String toCSV() {
        return nome + ";" + cpf + ";" + telefone;
    }
}