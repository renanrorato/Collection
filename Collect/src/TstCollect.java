import java.util.ArrayList;
import java.util.List;

public class TstCollect {

    private static Pessoa pes;
    private static List<Pessoa> bdPes = new ArrayList<Pessoa>();
    private static Leitura l = new Leitura();

    public static void main(String[] args) {
        boolean vai = true;
        int op = 0;

        while (vai){
            System.out.println("\n1) Cadastrar pessoa");
            System.out.println("2) listar pessoas");
            System.out.println("3) Consultar pessoa pelo código");
            System.out.println("4) Remover pessoa pelo código");
            System.out.println("5) Atualizar dados de pessoa pelo codigo");
            System.out.println("6) Sair do sistema");
            try{
                op = Integer.parseInt(l.entDados("\nEscolha uma opção: "));
            }catch (NumberFormatException nfe){
                l.entDados("\nO valor de escolha deve ser um inteiro");
                continue;
            }

            switch (op){
                case 1:
                    System.out.println("\n1) Cadastrar pessoa");
                    pes = new Pessoa();
                    pes = cadPes(pes);
                    if (pes != null){
                        l.entDados("Pessoa cadastrada com sucesso! - Press <Enter>...");
                    }else {
                        l.entDados("Já existe uma pessoa cadastrada com este código! - Press <Enter>...");
                    }
                    break;

                case 2:
                    System.out.println("2) listar pessoas");
                    impAllBdPes();
                    break;

                case 3:
                    System.out.println("3) Consultar pessoa pelo código");
                    pes = new Pessoa();
                    pes.setCod(Integer.parseInt(l.entDados("\n Informe o codigo da pessoa a ser consultada: ")));
                    pes = consPesCod(pes);

                    if (pes!= null){
                        impOnePes(pes);
                    }else{
                        l.entDados("Não existe pessoa com este código! Press <Enter>...");
                    }
                    break;

                case 4:
                    System.out.println("4) Remover pessoa pelo código");
                    pes = new Pessoa();
                    pes.setCod(Integer.parseInt(l.entDados("\n Informe o codigo da pessoa a ser removida: ")));
                    pes = consPesCod(pes);

                    if (pes!= null){
                        removePesCod(pes);
                    }else{
                        l.entDados("Não existe pessoa com este código! Press <Enter>...");
                    }
                    break;

                case 5:
                    System.out.println("5) Atualizar dados de pessoa pelo codigo");
                    pes = new Pessoa();
                    pes.setCod(Integer.parseInt(l.entDados("\n Informe o codigo da pessoa a ser atualizada: ")));
                    pes = consPesCod(pes);

                    if (pes!= null){
                        atualizaPesCod(pes);
                    }else{
                        l.entDados("Não existe pessoa com este código! Press <Enter>...");
                    }
                    break;

                case 6:
                    String resp = l.entDados("Deseja sair do sistema? <s/n>");
                    if (resp.equalsIgnoreCase("s")){
                        System.exit(0);
                    }
                    break;

                default:
                    l.entDados("\nA opção deve estar entre 1 e 6!");
                    break;
            }
        }

    }//NOVO FIM DO MAIN

    public static Pessoa cadPes(Pessoa pes){
        pes.setCod(Integer.parseInt(l.entDados("\nCodigo..: ")));
        pes.setNome(l.entDados("Nome...: "));

        if (consPesCod(pes)==null ){
            bdPes.add(pes);
            return pes;
        }else{
            return null;
        }

    }//fim cadPes

    public static void impAllBdPes(){
        for (int i = 0; i < bdPes.size(); i++){
            System.out.println("CODIGO: "+bdPes.get(i).getCod()+" - NOME: "+bdPes.get(i).getNome() + " - INDICE: "+ i);

        }
    }//fim impAllBdPes

    public static Pessoa consPesCod(Pessoa pes){
        for (int i = 0; i < bdPes.size(); i++) {
            if (pes.getCod() == bdPes.get(i).getCod()){
                return bdPes.get(i);
            }
        }
        return null;
    }//fim consPesCod

    public static void impOnePes(Pessoa pes){
        System.out.println("CODIGO: "+pes.getCod()+" - NOME: "+pes.getNome());
    }// fim impOnePes

    public static void removePesCod(Pessoa pes){
        bdPes.remove(pes);
    }// fim removePesCod

    public static void atualizaPesCod(Pessoa pes){
        pes.setNome(l.entDados("Informe um novo nome: "));
        for (int i = 0; i < bdPes.size(); i++) {
            if (pes.getCod() == bdPes.get(i).getCod()){
                bdPes.set(i, pes);
            }
        }
    }//fim atualizaPesCod

    /*
            System.out.println("\nTamanho do array: "+bdPes.size());
            String resp = l.entDados("\n Deseja cadastrar mais uma pessoa? <s/n>");
            if (resp.equalsIgnoreCase("n")){
                vai = false;


        System.out.println("======================== FOR CONVENCIONAL ================================");

        for (int i = 0; i < bdPes.size(); i++){
            System.out.println("\nCODIGO: "+bdPes.get(i).getCod()+" - NOME: "+bdPes.get(i).getNome());
        }

        System.out.println("======================== FOR EACH ================================");

        for (Pessoa pes2 : bdPes){
            System.out.println("\nCODIGO: "+pes2.getCod()+" - NOME: "+pes2.getNome());
        }

        System.out.println("======================== REMOVE POR OBJ ================================");
        Pessoa pes3 = new Pessoa();
        pes3.setCod(Integer.parseInt(l.entDados("\nREMOVE-OBJ-> Codigo que deseja excluir: ")));


        for (int i = 0; i < bdPes.size(); i++) {
            System.out.println("\nCODIGO: "+ bdPes.get(i).getCod()+" - NOME "+ bdPes.get(i).getNome()+" - INDICE: "+i);
        }

        System.out.println("======================== REMOVE POR INDICE ================================");
        int indice;
        try{
            indice = Integer.parseInt(l.entDados("\nREMOVE - INDICE-> INFORME O INDICE DO LIST QUE DESEJA EXCLUIR: "));
            bdPes.remove(indice);

            for (int i = 0; i < bdPes.size(); i++) {
                System.out.println("\nCODIGO: "+ bdPes.get(i).getCod()+" - NOME "+ bdPes.get(i).getNome()+" - INDICE: "+i);
            }
         }catch (IndexOutOfBoundsException iob){
           System.out.println("Erro muitcho lokooo dw out of bondes");
        }catch (NumberFormatException e) {
            System.out.println("NUmero fomat exceçãooo");
        }

        System.out.println("======================== ATUALIZAÇÃO DO LIST ================================");
        Pessoa pes4 = new Pessoa();
        pes4.setCod(Integer.parseInt(l.entDados("\nCodigo: ")));
        pes4.setNome(l.entDados("Nome..:"));
        indice = Integer.parseInt(l.entDados("\nATUALIZAÇÃO - INDICE+NOVO OBJ -> INFORME O INDICE DO LIST QUE DESEJA EXCLUIR: "));
        bdPes.set(indice,pes4);
        for (int i = 0; i < bdPes.size(); i++) {
            System.out.println("\nCODIGO: " + bdPes.get(i).getCod() + " - NOME " + bdPes.get(i).getNome() + " - INDICE: " + i);
        }
    }//fim do main


     */

}//fim da classe

