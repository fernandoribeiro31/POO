package model; // Este arquivo pertence à pastinha 'model'

    // São APIs que pertencem à Biblioteca Padrão do Java.
import java.time.LocalDate; 
import java.time.temporal.ChronoUnit;

// classe periodo
public class Periodo { 
    
    // final: Uma vez que você coloca um valor aqui, ele nunca mais muda dentro desse objeto.
    // Isso é crucial para evitar bugs onde a data da reserva muda "sem querer".
    private final LocalDate entrada;
    private final LocalDate saida;

    // Construtor
    public Periodo(LocalDate entrada, LocalDate saida) {
        // VALIDAÇÃO DE REGRA DE NEGÓCIO:
        // Antes de criar o objeto, verificamos se as datas fazem sentido.
        // Se a saída for antes da entrada, lançamos um erro e o objeto NEM é criado.
        if (saida.isBefore(entrada)) {
            throw new IllegalArgumentException("Data de saída não pode ser antes da entrada!");
        }
        this.entrada = entrada;
        this.saida = saida;
    }

    // getters
    public LocalDate getEntrada() {
        return entrada;
    }

    public LocalDate getSaida() {
        return saida;
    }

    /**
     * Lógica de Negócio:
     * Calcula a diferença de dias entre duas datas.
     * Usa a APIs que pertencem à Biblioteca Padrão do Java.
     */
    public long getQuantidadeDias() {
        // ChronoUnit.DAYS.between faz o cálculo difícil (anos bissextos, virada de mês) pra gente.
        return ChronoUnit.DAYS.between(entrada, saida);
    }
}