package padroes.projetos.strategy;

public class FreteExpresso implements EstrategiaFrete{

    @Override
    public int calcularPrazoDiasUteis() {
        return 2;
    }

    @Override
    public double calcularCusto(double distanciaKm){
        return (15+(2.5)*distanciaKm);
    }

    @Override
    public String descricao(){
        return "Entrega Expressa";
    }
}
