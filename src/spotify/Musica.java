package spotify;

public class Musica extends Audio {
    private String album;
    private String artista;
    private String genero;

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void exibirmusica(){
        System.out.println("artista: " + artista);
        System.out.println("Musica: " + getTitulo());
        System.out.println("album: " + album);
        System.out.println("genero: " + genero);
        System.out.println("Nota: "+ getClassificacao());
    }

    @Override
    public double getClassificacao() {
        if (this.getTotareproducao() > 1) {
            setClassificacao(5.0);
        }else {
            setClassificacao(2.5);
        }
        return super.getClassificacao();
    }
}


