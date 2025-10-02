public class Luxo extends Classificacao {

    @Override
    int getCodigoDoPreco(){
        return 2;
    }

    @Override
    double getValorDaLocacao(int diasAlugada){
        double valor = diasAlugada * 200.00;
        if (diasAlugada > 4){
            valor *= 0.9; 
        }
        return valor;
    }

    @Override
    int getPontosDeAlugadorFrequente(int diasAlugada){
        int pontos = super.getPontosDeAlugadorFrequente(diasAlugada);
        if (diasAlugada > 2){
            pontos += 2;
        }
        return pontos;
    }

}
