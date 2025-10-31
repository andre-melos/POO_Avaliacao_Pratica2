public class Carro extends Veiculo{
    public int numeroPortas;

    @Override
    public String informacoesVeiculo(){
        return String.format("Carro marca %s, modelo %s, ano %d, %d portas", marca, modelo, getAno(), numeroPortas);
    }
}
