public class Carro extends Veiculo {
    public int numeroPortas;

    @Override
    public String informacoesVeiculo() {
        return "Marca: " + marca + "\n" +
               "Modelo: " + modelo + "\n" +
               "Ano: " + getAno() + "\n" +
               "Numero de Portas: " + numeroPortas;
    }
}