package spotify;

public class Audio {

    private String titulo;
    private int duracao;
    private double totareproducao;
    private int curtidas;
    private double classificacao;

    public String getTitulo() {
        return titulo;
    }

    public void setCurtidas(int curtidas) {
        this.curtidas = curtidas;
    }

    public double getTotareproducao() {
        return totareproducao;
    }

    public void setTotareproducao(double totareproducao) {
        this.totareproducao = totareproducao;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(double classificacao) {
        this.classificacao = classificacao;
    }

    public void curtir(){
        this.curtidas ++;
    }
    public void reproduz(){
        this.totareproducao ++;
    }
    public void exibiraudio(){
        System.out.println("titulo: " + titulo );
        System.out.println("curtidas: "+ curtidas);
        System.out.println("total de reproduçoes: " + totareproducao);
    }
}
