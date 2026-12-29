// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.KafkaHfClientSecretResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_clients.secret} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaClientsSecretAsync {
    private final KafkaClientsSecret sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaClientsSecretAsync(KafkaClientsSecret sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * {@code POST /api/v1/kafka-clients/{client_id}/secret/reveal}.
     *
     * @param clientId the {@code client_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfClientSecretResponse> reveal(final UUID clientId) {
        return reveal(clientId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-clients/{client_id}/secret/reveal}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfClientSecretResponse> reveal(
            final UUID clientId, final RequestOptions requestOptions) {
        return sync.exchangeReveal(clientId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/kafka-clients/{client_id}/secret/rotate}.
     *
     * @param clientId the {@code client_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> rotate(final UUID clientId) {
        return rotate(clientId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-clients/{client_id}/secret/rotate}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> rotate(
            final UUID clientId, final RequestOptions requestOptions) {
        return sync.exchangeRotate(clientId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/kafka-clients/{client_id}/secret/reveal}.
         *
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfClientSecretResponse>> reveal(
                final UUID clientId) {
            return reveal(clientId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-clients/{client_id}/secret/reveal}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfClientSecretResponse>> reveal(
                final UUID clientId, final RequestOptions requestOptions) {
            return sync.exchangeReveal(clientId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/kafka-clients/{client_id}/secret/rotate}.
         *
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> rotate(final UUID clientId) {
            return rotate(clientId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-clients/{client_id}/secret/rotate}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> rotate(
                final UUID clientId, final RequestOptions requestOptions) {
            return sync.exchangeRotate(clientId, requestOptions).sendRawAsync();
        }
    }
}
