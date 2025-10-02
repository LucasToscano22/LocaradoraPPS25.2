public class Automovel implements Alugavel{

    public static final int BASICO = 0;
    public static final int FAMILIA = 1;
    public static final int LUXO = 2;
    
    private String descricao;
    private String placa;
    private int ano;
    private Classificacao classificacao;

    public Automovel(String descricao, String placa, int ano, int codigoDoPreco) {
        this.descricao = descricao;
        this.placa = placa;
        this.ano = ano;
        this.setCodigoDoPreco(codigoDoPreco);
    }
    public String getDescricao() {
        return descricao;
    }
    public String getPlaca() {
        return placa;
    }
    public int getAno() {
        return ano;
    }

    public int getCodigoDoPreco() {
    return classificacao.getCodigoDoPreco();
    }

    public void setCodigoDoPreco(int codigoDoPreco){
        switch (codigoDoPreco){
            case BASICO:
                this.classificacao = new Basico();
                break;
            case FAMILIA:
                this.classificacao = new Familia();
                break;
            case LUXO:
                this.classificacao = new Luxo();
                break;
        }
    }


    @Override
    public double getValorDaLocacao(int diasAlugada){
            double valorDaLocacao = 0.0;
            switch(this.getCodigoDoPreco()){
                case Automovel.BASICO:
                    valorDaLocacao += diasAlugada * 90.00;
                    break;
                case Automovel.FAMILIA:
                    valorDaLocacao += diasAlugada * 130.00;
                    break;
                case Automovel.LUXO:
                    valorDaLocacao += diasAlugada * 200.00;
                    if(diasAlugada > 4){
                        valorDaLocacao *= 0.9;
                    }
                    break;
            }
            return valorDaLocacao;
        }

    @Override
    public int getPontosDeAlugadorFrequente(int diasAlugada){
        int pontosDeAlugadorFrequente = 1;
        if(this.getCodigoDoPreco() == Automovel.LUXO && diasAlugada > 2){
            pontosDeAlugadorFrequente+=2;
        }
        return pontosDeAlugadorFrequente;
    }
}