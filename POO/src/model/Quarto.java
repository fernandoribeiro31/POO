package model; // Este arquivo pertence à pastinha 'model'

// Significa que não existe um "Quarto" genérico no mundo real.
// Você proíbe o Java de fazer isso: new Quarto().
// Porque no seu hotel, ou o quarto é Simples, ou é Luxo. Não existe "apenas Quarto". Essa classe serve apenas para ser Pai das outras.
public abstract class Quarto {
    
    // 'protected': O Main não consegue mexer no preço (segurança).
    // mas o QuartoLuxo (que é filho) precisa ver o precoBase para poder aumentar em 50%. Se fosse private, nem o filho veria.
    protected int numero;
    protected double precoBase;
    protected boolean isOcupado;

    public Quarto(int numero, double precoBase) {
        this.numero = numero;
        this.precoBase = precoBase;
        this.isOcupado = false; // Todo quarto começa livre por padrão
    }

    // O Pai (Quarto) está dizendo: "Eu não sei calcular o preço, porque não sei se sou luxo ou simples. MAS, eu obrigo qualquer filho meu a ter um método com esse nome exato."
    public abstract double calcularDiaria();

    // --- Encapsulamento (Getters e Setters) ---
    
    public int getNumero() {
        return numero;
    }

    public boolean isOcupado() {
        return isOcupado;
    }

    public void setOcupado(boolean ocupado) {
        this.isOcupado = ocupado;
    }

    @Override
    public String toString() {
        // Formata o preço para ter sempre 2 casas decimais (ex: 100.00)
        return "Quarto " + numero + " [R$ " + String.format("%.2f", calcularDiaria()) + "]";
    }

    // Método novo para salvar no arquivo
    public String toCSV() {
        // Verifica qual é o tipo da classe usando 'instanceof'
        String tipo = (this instanceof QuartoLuxo) ? "LUXO" : "SIMPLES";
        
        // Retorna: TIPO;NUMERO;PRECO;OCUPADO
        return tipo + ";" + numero + ";" + precoBase + ";" + isOcupado;
    }
}