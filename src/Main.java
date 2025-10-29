import spotify.Audio;
import spotify.Musica;
import spotify.Podcast;

public class Main {
    public static void main(String[] args) {
        Podcast flow = new Podcast();

        flow.setTitulo("EDUARDO CORRÊA + GANLEY - Flow #511");
        flow.setDescricao("Não muito altos, porém muito musculosos.");
        flow.setDuracao(180);
        flow.curtir();
        flow.reproduz();
        flow.setHost("Igor3k");

        //flow.exibirpodcast();


        Musica postmalone = new Musica();

        postmalone.setTitulo("Rockstar");
        postmalone.setAlbum("Stoney");
        postmalone.setArtista("Post Malone");
        postmalone.setGenero("Rap");
        postmalone.curtir();
        postmalone.reproduz();
        postmalone.reproduz();

        postmalone.exibirmusica();
    }
}
