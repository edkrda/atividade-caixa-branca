public class DemonstracaoOriginal {

    public static void main(String[] args) {

        executar("01 - Pedido normal",
                new double[]{100, 50}, "PIX", false, 1);

        executar("02 - Cliente VIP",
                new double[]{100, 50}, "PIX", true, 1);

        executar("03 - Credito a vista",
                new double[]{100}, "CREDITO", false, 1);

        executar("04 - Credito parcelado",
                new double[]{100}, "CREDITO", false, 3);

        executar("05 - Pagamento invalido",
                new double[]{100}, "INVALIDO", false, 1);

        executar("06 - Preco negativo",
                new double[]{100, -50}, "PIX", false, 1);

        executar("07 - Pedido vazio",
                new double[]{}, "PIX", false, 1);

        executar("08 - Parcelas invalidas",
                new double[]{100}, "CREDITO", false, 0);

        executar("09 - Vetor nulo",
                null, "PIX", false, 1);

        executar("10 - Pagamento nulo",
                new double[]{100}, null, false, 1);

        executar("11 - Valor infinito",
                new double[]{Double.POSITIVE_INFINITY},
                "CREDITO", false, 1);

        executar("12 - Valor NaN",
                new double[]{Double.NaN}, "PIX", false, 1);

        System.out.println("=== 13 - Estado anterior ===");

        ProcessadorPedidos processador = new ProcessadorPedidos();

        boolean primeiro = processador.processar(
                new double[]{200}, "PIX", false, 1);

        System.out.println("Primeiro pedido: " + primeiro);
        System.out.println("Total: " + processador.getUltimoTotal());

        boolean segundo = processador.processar(
                null, "PIX", false, 1);

        System.out.println("Segundo pedido: " + segundo);
        System.out.println("Total: " + processador.getUltimoTotal());
    }

    private static void executar(String descricao,
                                 double[] precos,
                                 String pagamento,
                                 boolean vip,
                                 int parcelas) {

        ProcessadorPedidos processador = new ProcessadorPedidos();

        boolean resultado = processador.processar(
                precos, pagamento, vip, parcelas);

        System.out.println("=== " + descricao + " ===");
        System.out.println("Aprovado: " + resultado);
        System.out.println("Total: " + processador.getUltimoTotal());
        System.out.println();
    }
}