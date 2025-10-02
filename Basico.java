public class Basico extends Classificacao {
    
    @Override
    int getCodigoDoPreco() {
        return 0;
    }
    @Override
    double getValorDaLocacao(int diasAlugada) {
        return diasAlugada * 90.00;
    }
}