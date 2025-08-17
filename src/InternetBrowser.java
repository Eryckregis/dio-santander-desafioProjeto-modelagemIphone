public class InternetBrowser {

    private String browser;

    public InternetBrowser(String browser) {
        this.browser = browser;
    }

    public String getBrowser() {
        return browser;
    }

    public void setBrowser(String browser) {
        this.browser = browser;
    }

    public void exibirPagina(String url) {
        System.out.println("Exibindo página URL: " + url);
    }

    public void adicionarNovaAba() {
        System.out.println("Adicionando nova aba de navegação");
    }

    public void atualizarPagina() {
        System.out.println("Atualizando a página");
    }
}









