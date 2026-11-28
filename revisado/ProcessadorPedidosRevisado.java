import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Responsável pelo processamento e cálculo dos valores dos pedidos.
 */
public class ProcessadorPedidosRevisado {

    private double ultimoTotal = 0;
    private boolean aprovado = false;

    private static final BigDecimal LIMITE_VIP =
            new BigDecimal("100.00");

    private static final BigDecimal FATOR_DESCONTO_VIP =
            new BigDecimal("0.90");

    private static final BigDecimal TAXA_CREDITO_AVISTA =
            new BigDecimal("0.03");

    private static final BigDecimal TAXA_CREDITO_PARCELADO =
            new BigDecimal("0.08");

    /**
     * Calcula o acréscimo conforme a forma de pagamento.
     */
    public double calcularAcrescimo(
            String pagamento, double subtotal, int parcelas) {

        validarPagamento(pagamento, parcelas);

        if (!Double.isFinite(subtotal) || subtotal < 0) {
            throw new IllegalArgumentException("Subtotal inválido.");
        }

        return calcularAcrescimoMonetario(
                pagamento, BigDecimal.valueOf(subtotal), parcelas)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    /**
     * Processa o pedido após validar os parâmetros recebidos.
     */
    public boolean processar(
            double[] precos, String pagamento,
            boolean vip, int parcelas) {

        // Reinicia o estado para evitar resultados de pedidos anteriores.
        ultimoTotal = 0;
        aprovado = false;

        try {
            validarPagamento(pagamento, parcelas);
            validarPrecos(precos);

            BigDecimal subtotal = BigDecimal.ZERO;

            // Soma os preços utilizando precisão decimal.
            for (double preco : precos) {
                subtotal = subtotal.add(BigDecimal.valueOf(preco));
            }

            // Preserva a regra original de desconto VIP.
            if (vip && subtotal.compareTo(LIMITE_VIP) > 0) {
                subtotal = subtotal.multiply(FATOR_DESCONTO_VIP);
            }

            BigDecimal acrescimo = calcularAcrescimoMonetario(
                    pagamento, subtotal, parcelas);

            BigDecimal total = subtotal.add(acrescimo)
                    .setScale(2, RoundingMode.HALF_UP);

            double valorFinal = total.doubleValue();

            if (!Double.isFinite(valorFinal)) {
                throw new IllegalArgumentException("Total inválido.");
            }

            ultimoTotal = valorFinal;
            aprovado = true;

        } catch (IllegalArgumentException e) {

            // Registra a falha e mantém o pedido reprovado.
            System.err.println("Pedido rejeitado: " + e.getMessage());

            ultimoTotal = 0;
            aprovado = false;
        }

        return aprovado;
    }

    /**
     * Realiza o cálculo monetário sem operações intermediárias
     * com ponto flutuante.
     */
    private BigDecimal calcularAcrescimoMonetario(
            String pagamento, BigDecimal subtotal, int parcelas) {

        if ("PIX".equals(pagamento)) {
            return BigDecimal.ZERO;
        }

        if (parcelas > 1) {
            return subtotal.multiply(TAXA_CREDITO_PARCELADO);
        }

        return subtotal.multiply(TAXA_CREDITO_AVISTA);
    }

    /**
     * Valida a forma de pagamento e a quantidade de parcelas.
     */
    private void validarPagamento(String pagamento, int parcelas) {

        if (pagamento == null) {
            throw new IllegalArgumentException(
                    "Forma de pagamento não informada.");
        }

        if (!"PIX".equals(pagamento)
                && !"CREDITO".equals(pagamento)) {
            throw new IllegalArgumentException(
                    "Forma de pagamento inválida.");
        }

        if (parcelas < 1) {
            throw new IllegalArgumentException(
                    "Quantidade de parcelas inválida.");
        }

        if ("PIX".equals(pagamento) && parcelas != 1) {
            throw new IllegalArgumentException(
                    "Pagamento PIX não permite parcelamento.");
        }
    }

    /**
     * Valida os preços antes de realizar os cálculos.
     */
    private void validarPrecos(double[] precos) {

        if (precos == null || precos.length == 0) {
            throw new IllegalArgumentException(
                    "O pedido deve possuir produtos.");
        }

        for (double preco : precos) {

            if (!Double.isFinite(preco) || preco < 0) {
                throw new IllegalArgumentException(
                        "O pedido possui preço inválido.");
            }
        }
    }

    /**
     * Retorna o total do último processamento.
     */
    public double getUltimoTotal() {
        return ultimoTotal;
    }
}
