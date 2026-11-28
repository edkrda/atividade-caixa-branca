import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProcessadorPedidosOriginalTest {

    private static final double DELTA = 0.000001;

    // Testes do método calcularAcrescimo()

    @Test
    void CT01_pagamentoPix() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertEquals(0.0,
                pedido.calcularAcrescimo("PIX", 100, 1), DELTA);
    }

    @Test
    void CT02_creditoParcelado() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertEquals(8.0,
                pedido.calcularAcrescimo("CREDITO", 100, 2), DELTA);
    }

    @Test
    void CT03_creditoUmaParcela() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertEquals(3.0,
                pedido.calcularAcrescimo("CREDITO", 100, 1), DELTA);
    }

    @Test
    void CT04_pagamentoNaoReconhecido() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertEquals(0.0,
                pedido.calcularAcrescimo("DEBITO", 100, 1), DELTA);
    }

    @Test
    void CT05_pagamentoNulo() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertThrows(NullPointerException.class,
                () -> pedido.calcularAcrescimo(null, 100, 1));
    }

    // Testes do método processar()

    @Test
    void CT06_vetorVazio() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertTrue(pedido.processar(new double[]{}, "PIX", false, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT07_precoValido() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertTrue(pedido.processar(new double[]{150}, "PIX", false, 1));
        assertEquals(150.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT08_precoNegativo() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertTrue(pedido.processar(new double[]{-50}, "PIX", false, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT09_clienteVipSemDesconto() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertTrue(pedido.processar(new double[]{}, "PIX", true, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT10_clienteVipComDesconto() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertTrue(pedido.processar(new double[]{150}, "PIX", true, 1));
        assertEquals(135.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT11_totalNegativoComObjetoDeTeste() {

        // Objeto de teste para exercitar o caminho PR06.
        // O código-fonte original permanece inalterado.

        ProcessadorPedidos pedido = new ProcessadorPedidos() {
            @Override
            public double calcularAcrescimo(
                    String pagamento, double subtotal, int parcelas) {
                return -1.0;
            }
        };

        assertFalse(pedido.processar(new double[]{}, "PIX", false, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT12_vetorNulo() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertFalse(pedido.processar(null, "PIX", false, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT13_pagamentoNuloNoProcessamento() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertFalse(pedido.processar(new double[]{}, null, false, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    // Testes complementares

    @Test
    void CT14_limiteDescontoVip() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertTrue(pedido.processar(new double[]{100}, "PIX", true, 1));
        assertEquals(100.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT15_pagamentoInvalido() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertTrue(pedido.processar(new double[]{100}, "DEBITO", false, 1));
        assertEquals(100.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT16_parcelasInvalidas() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertTrue(pedido.processar(new double[]{100}, "CREDITO", false, 0));
        assertEquals(103.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT17_precosPositivosENegativos() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertTrue(pedido.processar(
                new double[]{100, -50}, "PIX", false, 1));

        assertEquals(100.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT18_estadoAnteriorComVetorNulo() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertTrue(pedido.processar(new double[]{200}, "PIX", false, 1));
        assertEquals(200.0, pedido.getUltimoTotal(), DELTA);

        assertTrue(pedido.processar(null, "PIX", false, 1));
        assertEquals(200.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT19_estadoAnteriorComPagamentoNulo() {
        ProcessadorPedidos pedido = new ProcessadorPedidos();

        assertTrue(pedido.processar(new double[]{200}, "PIX", false, 1));
        assertEquals(200.0, pedido.getUltimoTotal(), DELTA);

        assertTrue(pedido.processar(new double[]{}, null, false, 1));
        assertEquals(200.0, pedido.getUltimoTotal(), DELTA);
    }
}
