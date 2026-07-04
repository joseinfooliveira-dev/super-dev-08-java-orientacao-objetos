public class FabricanteExecutar {
    public static void executar() {
        Fabricante fabricanteSC = new Fabricante(
                "Fábrica do Vale Ltda",
                "12345678000199",
                1500000.0,
                20
        );

        Fabricante fabricanteRS = new Fabricante(
                "Metal Sul Indústria",
                "98765432000188",
                2200000.0,
                15
        );

        System.out.println("=== Fabricante de Santa Catarina ===");
        fabricanteSC.apresentarDados();

        System.out.println("=== Fabricante do Rio Grande do Sul ===");
        fabricanteRS.apresentarDados();

        System.out.println("=== Valor do lucro ===");
        System.out.println("Lucro de " + fabricanteSC.getNome() + ": R$ " + fabricanteSC.calcularLucro());
        System.out.println("Lucro de " + fabricanteRS.getNome() + ": R$ " + fabricanteRS.calcularLucro());
    }

    public static void main(String[] args) {
        executar();
    }
}
