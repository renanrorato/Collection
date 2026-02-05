public class Aluno extends Pessoa implements Calculavel {
    private static final int codigo = 0;
    private String matricula;
    private String curso;
    private double[] notas; // Ex: 3 notas

    public Aluno(String nome, int idade, String rua, String cidade, String estado,
                 String matricula, String curso, double[] notas) {
        super(nome, idade, codigo, rua, cidade, estado);
        this.matricula = matricula;
        this.curso = curso;
        this.notas = notas;
    }

    //sobreescrevendo o metodo calcular
    @Override
    public double calcularMedia() {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return notas.length > 0 ? soma / notas.length : 0;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nDados do Aluno:\n" +
                "  Matrícula: " + matricula + "\n" +
                "  Curso: " + curso + "\n" +
                "  Média: " + String.format("%.2f", calcularMedia());
    }
}