import java.util.ArrayList;

public class MenuCompaniaAerea {
    ArrayList<CompaniaAerea> companiasAereas = new ArrayList<>();
    public void inicio(){
        int opcao = 0;

        do {
            System.out.println("MENU COMPANIA AÉREA");
            System.out.println("1-Adicionar");
            System.out.println("2-Editar");
            System.out.println("3-Listar");
            System.out.println("4-Remover");
            System.out.println("0-Sair");
            opcao = Integer.parseInt(IO.readln("Escolha a opção: "));
            switch (opcao){
                case 1:
                    adicionarCompaniaAerea();
                    break;
                case 2:
                    editarCompaniaAerea();
                    break;
                case 3:
                    listarCompaniaAerea();
                    break;
                case 4:
                    removerCompaniaAerea();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("invalido");
                    break;
            }
        }while (opcao != 0);
    }

    public void adicionarCompaniaAerea(){
        String nome = IO.readln("Digite o nome da Compania: ");
        String descricao = IO.readln("Descreva a Compania: ");
        ArrayList<Aviao> avioes = new ArrayList<>();
        CompaniaAerea companiaAerea = new CompaniaAerea(nome,descricao,avioes);
        MenuAvioes.inicioMenuAvioes(companiaAerea);
        companiasAereas.add(companiaAerea);
    }
    public void editarCompaniaAerea(){
        listarCompaniaAerea();
        int companiaEscolhida = Integer.parseInt(IO.readln("Digite o Id: "));
        String nome = IO.readln("Digite o nome da Compania: ");
        String descricao = IO.readln("Descreva a Compania: ");
        MenuAvioes.inicioMenuAvioes(companiasAereas.get(companiaEscolhida));
        companiasAereas.get(companiaEscolhida).setNome(nome);
        companiasAereas.get(companiaEscolhida).setDescricao(descricao);
    }
    public void listarCompaniaAerea(){
        if (companiasAereas.size()==0){
            System.out.println("Adicione alguma Compania");
        } else {
            for (int i = 0; i < companiasAereas.size(); i++) {
                System.out.println("Id compania: " + i);
                System.out.println(companiasAereas.get(i).toString());
            }
        }

    }
    public void removerCompaniaAerea(){
        listarCompaniaAerea();
        int companiaEscolhida = Integer.parseInt(IO.readln("Digite o Id: "));
        companiasAereas.remove(companiaEscolhida);
    }

}
