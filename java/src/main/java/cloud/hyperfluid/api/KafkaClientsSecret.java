// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.KafkaHfClientSecretResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_clients.secret} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class KafkaClientsSecret {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaClientsSecret(HyperfluidHttpClient client) {
        this.client = client;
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
     * @return the response body
     */
    public KafkaHfClientSecretResponse reveal(final UUID clientId) {
        return reveal(clientId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-clients/{client_id}/secret/reveal}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfClientSecretResponse reveal(
            final UUID clientId, final RequestOptions requestOptions) {
        return exchangeReveal(clientId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfClientSecretResponse> exchangeReveal(
            final UUID clientId, final RequestOptions requestOptions) {
        Objects.requireNonNull(clientId, "client_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-clients")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "client_id",
                                        Utils.encodePathParam(
                                                "client_id", clientId, "simple", false)))
                        .addPathSegments("secret/reveal")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "410")
                .options(requestOptions)
                .returning(KafkaHfClientSecretResponse.class);
    }

    /**
     * {@code POST /api/v1/kafka-clients/{client_id}/secret/rotate}.
     *
     * @param clientId the {@code client_id} path parameter
     */
    public void rotate(final UUID clientId) {
        rotate(clientId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-clients/{client_id}/secret/rotate}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void rotate(final UUID clientId, final RequestOptions requestOptions) {
        exchangeRotate(clientId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRotate(
            final UUID clientId, final RequestOptions requestOptions) {
        Objects.requireNonNull(clientId, "client_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-clients")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "client_id",
                                        Utils.encodePathParam(
                                                "client_id", clientId, "simple", false)))
                        .addPathSegments("secret/rotate")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/kafka-clients/{client_id}/secret/reveal}.
         *
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfClientSecretResponse> reveal(final UUID clientId) {
            return reveal(clientId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-clients/{client_id}/secret/reveal}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfClientSecretResponse> reveal(
                final UUID clientId, final RequestOptions requestOptions) {
            return KafkaClientsSecret.this.exchangeReveal(clientId, requestOptions).sendRaw();
        }

        /**
         * {@code POST /api/v1/kafka-clients/{client_id}/secret/rotate}.
         *
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> rotate(final UUID clientId) {
            return rotate(clientId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-clients/{client_id}/secret/rotate}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> rotate(final UUID clientId, final RequestOptions requestOptions) {
            return KafkaClientsSecret.this.exchangeRotate(clientId, requestOptions).sendRaw();
        }
    }
}
