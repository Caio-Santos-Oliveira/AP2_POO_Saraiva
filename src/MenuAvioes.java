public class MenuAvioes {

    public static void inicioMenuAvioes(CompaniaAerea companiaAerea){
        int opcao = 0;

        do {
            System.out.println("MENU AVIÕES");
            System.out.println("1-Adicionar");
            System.out.println("2-Editar");
            System.out.println("3-Listar");
            System.out.println("4-Remover");
            System.out.println("0-Sair");
            opcao = Integer.parseInt(IO.readln("Escolha a opção: "));
            switch (opcao){
                case 1:
                    adicionarCompaniaAerea(companiaAerea);
                    break;
                case 2:
                    editarCompaniaAerea(companiaAerea);
                    break;
                case 3:
                    listarCompaniaAerea(companiaAerea);
                    break;
                case 4:
                    removerCompaniaAerea(companiaAerea);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("invalido");
                    break;
            }
        }while (opcao != 0);
    }

    public static void adicionarCompaniaAerea(CompaniaAerea companiaAerea){
        String modelo = IO.readln("Modelo do Avião: ");
        int tamanhoTanqueEmLitros = Integer.parseInt(IO.readln("Digite o tamanho do tanque em Litros: "));
        Aviao aviao = new Aviao(modelo,tamanhoTanqueEmLitros);
        companiaAerea.avioes.add(aviao);
    }
    public static void editarCompaniaAerea(CompaniaAerea companiaAerea){
        listarCompaniaAerea(companiaAerea);
        int aviaoEscolhio = Integer.parseInt(IO.readln("Selecione o Id: "));
        String modelo = IO.readln("Modelo do Avião: ");
        int tamanhoTanqueEmLitros = Integer.parseInt(IO.readln("Digite o tamanho do tanque em Litros: "));
        companiaAerea.avioes.get(aviaoEscolhio).setModelo(modelo);
        companiaAerea.avioes.get(aviaoEscolhio).setTamanhoTanqueEmLitros(tamanhoTanqueEmLitros);
    }
    public static void listarCompaniaAerea(CompaniaAerea companiaAerea){
        if (companiaAerea.avioes.size()==0){
            System.out.println("não tem aviões aqui");
        }else {
            for (int i = 0; i < companiaAerea.avioes.size(); i++) {
                System.out.println("Id Avião: " + i);
                System.out.println(companiaAerea.avioes.get(i).toString());
            }
        }

    }
    public static void removerCompaniaAerea(CompaniaAerea companiaAerea){
        listarCompaniaAerea(companiaAerea);
        int aviaoEscolhio = Integer.parseInt(IO.readln("Selecione o Id: "));
        companiaAerea.avioes.remove(aviaoEscolhio);
    }
}
