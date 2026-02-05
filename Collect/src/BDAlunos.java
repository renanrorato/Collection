import java.util.ArrayList;
import java.util.List;

public class BDAlunos {
    // Usamos List como tipo e inicializamos com ArrayList
    private List<Aluno> alunos = new ArrayList<>();

    // Getter da lista de alunos
    public List<Aluno> getAlunos() {
        return alunos;
    }

    // Setter da lista de alunos
    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }
}
