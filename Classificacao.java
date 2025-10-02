public abstract class Classificacao {
    
    abstract int getCodigoDoPreco();
    abstract double getValorDaLocacao(int diasAlugada);
    int getPontosDeAlugadorFrequente(int diasAlugada){
        return 1;
    }
}
