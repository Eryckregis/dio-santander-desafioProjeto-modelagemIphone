public class MusicPlayer {

    private String music;

    public MusicPlayer(String music) {
        this.music = music;
    }

    public String getMusic() {
        return music;
    }

    public void setMusic(String music) {
        this.music = music;
    }

    public void tocarMusica(String music) {
        System.out.println("tocando " + music);
    }

    public void pausarMusica(String music) {
        System.out.println("" + music);
    }

    public void selecionarMusica(String music) {
        this.music = music;
        System.out.println("musica selecionada : " + music);
    }

}
