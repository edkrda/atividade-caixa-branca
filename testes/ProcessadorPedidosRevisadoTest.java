import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProcessadorPedidosRevisadoTest {

    private static final double DELTA = 0.000001;

    @Test
    void CT01_pagamentoPix() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertEquals(0.0,
                pedido.calcularAcrescimo("PIX", 100, 1), DELTA);
    }

    @Test
    void CT02_creditoParcelado() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertEquals(8.0,
                pedido.calcularAcrescimo("CREDITO", 100, 2), DELTA);
    }

    @Test
    void CT03_creditoUmaParcela() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertEquals(3.0,
                pedido.calcularAcrescimo("CREDITO", 100, 1), DELTA);
    }

    @Test
    void CT04_pagamentoNaoReconhecido() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertThrows(IllegalArgumentException.class,
                () -> pedido.calcularAcrescimo("DEBITO", 100, 1));
    }

    @Test
    void CT05_pagamentoNulo() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertThrows(IllegalArgumentException.class,
                () -> pedido.calcularAcrescimo(null, 100, 1));
    }

    @Test
    void CT06_vetorVazio() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertFalse(pedido.processar(new double[]{}, "PIX", false, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT07_precoValido() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertTrue(pedido.processar(new double[]{150}, "PIX", false, 1));
        assertEquals(150.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT08_precoNegativo() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertFalse(pedido.processar(new double[]{-50}, "PIX", false, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT09_clienteVipComVetorVazio() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertFalse(pedido.processar(new double[]{}, "PIX", true, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT10_clienteVipComDesconto() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertTrue(pedido.processar(new double[]{150}, "PIX", true, 1));
        assertEquals(135.0, pedido.getUltimoTotal(), DELTA);
    }

    // CT11 não se aplica à estrutura revisada.
    // A condição original de aprovação foi substituída
    // pela validação prévia das entradas.

    @Test
    void CT12_vetorNulo() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertFalse(pedido.processar(null, "PIX", false, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT13_pagamentoNuloNoProcessamento() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertFalse(pedido.processar(new double[]{}, null, false, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT14_limiteDescontoVip() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertTrue(pedido.processar(new double[]{100}, "PIX", true, 1));
        assertEquals(100.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT15_pagamentoInvalido() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertFalse(pedido.processar(new double[]{100}, "DEBITO", false, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT16_parcelasInvalidas() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertFalse(pedido.processar(new double[]{100}, "CREDITO", false, 0));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT17_precosPositivosENegativos() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertFalse(pedido.processar(
                new double[]{100, -50}, "PIX", false, 1));

        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT18_estadoAnteriorComVetorNulo() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertTrue(pedido.processar(new double[]{200}, "PIX", false, 1));
        assertEquals(200.0, pedido.getUltimoTotal(), DELTA);

        assertFalse(pedido.processar(null, "PIX", false, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT19_estadoAnteriorComPagamentoNulo() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertTrue(pedido.processar(new double[]{200}, "PIX", false, 1));
        assertEquals(200.0, pedido.getUltimoTotal(), DELTA);

        assertFalse(pedido.processar(new double[]{}, null, false, 1));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    // Testes adicionais da versão revisada

    @Test
    void CT20_precoNaN() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertFalse(pedido.processar(
                new double[]{Double.NaN}, "PIX", false, 1));

        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT21_precoInfinito() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertFalse(pedido.processar(
                new double[]{Double.POSITIVE_INFINITY}, "PIX", false, 1));

        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT22_pixParcelado() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertFalse(pedido.processar(new double[]{100}, "PIX", false, 2));
        assertEquals(0.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT23_precisaoMonetaria() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertTrue(pedido.processar(
                new double[]{0.1, 0.2}, "PIX", false, 1));

        assertEquals(0.3, pedido.getUltimoTotal());
    }

    @Test
    void CT24_arredondamentoMonetario() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertTrue(pedido.processar(
                new double[]{10.555}, "PIX", false, 1));

        assertEquals(10.56, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT25_subtotalNegativo() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertThrows(IllegalArgumentException.class,
                () -> pedido.calcularAcrescimo("PIX", -100, 1));
    }

    @Test
    void CT26_creditoParceladoNoProcessamento() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertTrue(pedido.processar(
                new double[]{100}, "CREDITO", false, 2));

        assertEquals(108.0, pedido.getUltimoTotal(), DELTA);
    }

    @Test
    void CT27_creditoAvistaNoProcessamento() {
        ProcessadorPedidosRevisado pedido =
                new ProcessadorPedidosRevisado();

        assertTrue(pedido.processar(
                new double[]{100}, "CREDITO", false, 1));

        assertEquals(103.0, pedido.getUltimoTotal(), DELTA);
    }
}
