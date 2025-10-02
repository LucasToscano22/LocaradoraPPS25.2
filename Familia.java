public class Familia extends Classificacao  {
    
    @Override
    int getCodigoDoPreco(){
        return 1;
    }

    @Override
    double getValorDaLocacao(int diasAlugada){
        return diasAlugada * 130.00;
    }
}
