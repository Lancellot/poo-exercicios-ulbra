public class Moto extends Veiculo {
    private int cilindrada;

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public String informacoesVeiculo() {
        return "Marca: " + marca + "\n" +
               "Modelo: " + modelo + "\n" +
               "Ano: " + getAno() + "\n" +
               "Cilindrada: " + cilindrada + "cc";
    }
}