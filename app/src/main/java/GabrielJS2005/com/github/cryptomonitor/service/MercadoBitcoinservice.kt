package GabrielJS2005.com.github.cryptomonitor.service

import GabrielJS2005.com.github.cryptomonitor.model.TickerResponse
import androidx.tracing.perfetto.handshake.protocol.Response

/**
 * Interface de comunicação com a API pública do **Mercado Bitcoin**.
 *
 * Utiliza as anotações do **Retrofit** para mapear os endpoints HTTP em
 * funções Kotlin suspensas (coroutines), permitindo chamadas assíncronas
 * sem bloquear a thread principal.
 *
 * URL base: `https://www.mercadobitcoin.net/`
 *
 * @see MercadoBitcoinServiceFactory
 */
interface MercadoBitcoinService {

    /**
     * Busca as informações atuais de cotação do Bitcoin (BTC) em reais (BRL).
     *
     * Endpoint: `GET api/BTC/ticker/`
     *
     * @return [Response] contendo um [TickerResponse] com os dados da cotação,
     *   ou um erro HTTP encapsulado no objeto [Response].
     */
    @GET("api/BTC/ticker/")
    suspend fun getTicker(): Response<TickerResponse>
}