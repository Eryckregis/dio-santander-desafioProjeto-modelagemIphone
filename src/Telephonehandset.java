public class Telephonehandset {

    private String phoneCall;

    public Telephonehandset(String phoneCall) {
        this.phoneCall = phoneCall;
    }

    public String getPhoneCall() {
        return phoneCall;
    }

    public void setPhoneCall(String phoneCall) {
        this.phoneCall = phoneCall;
    }

    public void ligar(String numero) {
        System.out.println("ligando para o numero " + numero);
    }

    public void atender() {
        System.out.println("atendendo a ligação");
    }
    public void iniciarCorreioVoz(){
        System.out.println("iniciando o correio de voz");
    }

}
