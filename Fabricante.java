public class Fabricante {
    private String nome;
    private String cnpj;
    private double faturamento;
    private int percentualLucro;

    public Fabricante(String nome, String cnpj, double faturamento, int percentualLucro) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.faturamento = faturamento;
        this.percentualLucro = percentualLucro;
    }

    public double calcularLucro() {
        return faturamento * (percentualLucro / 100.0);
    }

    public String getNome() {
        return nome;
    }

    public void apresentarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("CNPJ: " + cnpj);
        System.out.println("Faturamento: R$ " + faturamento);
        System.out.println("Percentual de lucro: " + percentualLucro + "%");
        System.out.println("Lucro: R$ " + calcularLucro());
        System.out.println();
    }
}
