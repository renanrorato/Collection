// Exceção para matrícula já existente
public class MatriculaExistenteException extends Exception {
    public MatriculaExistenteException(String mensagem) {
        super(mensagem); // Passa a mensagem para a classe Exception
    }
}
