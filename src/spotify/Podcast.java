package spotify;

public class Podcast extends Audio {

        private String host;
        private String descricao;

        public String getDescricao() {
            return descricao;
        }

        public String getHost() {
            return host;
        }

        public void setHost(String host) {
            this.host = host;
        }

        public void setDescricao(String descricao) {
            this.descricao = descricao;

        }

        public void exibirpodcast(){
            exibiraudio();
            System.out.println("descrição: " + descricao);
            System.out.println("Host: " + host);
            System.out.println("Duração: "+ getDuracao());
            System.out.println("Nota: "+ getClassificacao());
        }

    @Override
    public double getClassificacao() {
        if (this.getCurtidas() > 1) {
            setClassificacao(5.0);
        }else {
            setClassificacao(2.5);
        }
        return super.getClassificacao();
    }
}

