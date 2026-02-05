// Exceção para notas inválidas (fora do intervalo de 0 a 10)
public class NotaInvalidaException extends Exception {
    public NotaInvalidaException(String mensagem) {
        super(mensagem); // Passa a mensagem para a classe Exception
    }
}
