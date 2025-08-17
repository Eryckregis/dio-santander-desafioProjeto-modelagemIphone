import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    MusicPlayer music = new MusicPlayer("borboletas - victor & leo");
    Telephonehandset phone = new Telephonehandset("ligação inicial");
    InternetBrowser browser = new InternetBrowser("Opera gx");

        System.out.println("Digite o numero da qual voce quer executar a ação do seu iphone:");

        System.out.println("\n=== Menu do Navegador ===");
        System.out.println("1 - tocar musica");
        System.out.println("2 - pausar a musica");
        System.out.println("3 - selecionar a musica");
        System.out.println("4 - ligar");
        System.out.println("5 - atender a uma ligação");
        System.out.println("6 - iniciar correio de voz");
        System.out.println("7 - exibirPagina");
        System.out.println("8 -adicionar uma Nova aba");
        System.out.println("9 - atualizar a pagina ");
        System.out.println("Escolha uma opção: ");

        int option = scanner.nextInt();

        switch (option){
            case 1:
                music.tocarMusica("Tocando borboletas - victor & leo");
                break;
            case 2:
                music.pausarMusica("pausando musica");
                break;
            case 3:
                System.out.print("Digite o nome da música: ");
                String nomeMusica = scanner.next();
                music.selecionarMusica(nomeMusica);
                break;
            case 4:
                phone.ligar("619936247781");
                break;
            case 5:
                phone.atender();
                break;
            case 6:
                phone.iniciarCorreioVoz();
                break;
            case 7:
                browser.exibirPagina("https://github.com/Eryckregis");
                break;
            case 8:
                browser.adicionarNovaAba();
                break;
            case 9:
                browser.atualizarPagina();
                break;
            default:
                    System.out.println("escolha as opções de 1 a 9");
                }


        }

}
