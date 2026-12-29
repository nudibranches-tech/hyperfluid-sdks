// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateKafkaHfClientRequest;
import cloud.hyperfluid.models.KafkaClientConnectionInfo;
import cloud.hyperfluid.models.KafkaHfClientResponse;
import cloud.hyperfluid.models.KafkaHfClientsPage;
import cloud.hyperfluid.models.UpdateKafkaHfClientRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_clients} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaClientsAsync {
    private final KafkaClients sync;
    private final WithRawResponse withRawResponse;

    private final KafkaClientsSecretAsync secret;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaClientsAsync(KafkaClients sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.secret = new KafkaClientsSecretAsync(sync.secret());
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
     * The {@code secret} operations.
     *
     * @return the operations
     */
    public KafkaClientsSecretAsync secret() {
        return secret;
    }

    /**
     * {@code GET /api/v1/kafka-clients/{client_id}}.
     *
     * @param clientId the {@code client_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfClientResponse> retrieve(final UUID clientId) {
        return retrieve(clientId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-clients/{client_id}}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfClientResponse> retrieve(
            final UUID clientId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(clientId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/kafka-clients/{client_id}}.
     *
     * @param clientId the {@code client_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID clientId) {
        return delete(clientId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-clients/{client_id}}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID clientId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(clientId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/kafka-clients/{client_id}}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param updateKafkaHfClientRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfClientResponse> update(
            final UUID clientId, final UpdateKafkaHfClientRequest updateKafkaHfClientRequest) {
        return update(clientId, updateKafkaHfClientRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/kafka-clients/{client_id}}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param updateKafkaHfClientRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfClientResponse> update(
            final UUID clientId,
            final UpdateKafkaHfClientRequest updateKafkaHfClientRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(clientId, updateKafkaHfClientRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/kafka-clients/{client_id}/connection-info}.
     *
     * @param clientId the {@code client_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaClientConnectionInfo> retrieveConnectionInfo(
            final UUID clientId) {
        return retrieveConnectionInfo(clientId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-clients/{client_id}/connection-info}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaClientConnectionInfo> retrieveConnectionInfo(
            final UUID clientId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveConnectionInfo(clientId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/clients}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<KafkaClientsListKafkaServiceClientsAsyncPage> listKafkaServiceClients(
            final UUID kafkaServiceId) {
        return listKafkaServiceClients(
                kafkaServiceId,
                KafkaClientsListKafkaServiceClientsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/clients}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<KafkaClientsListKafkaServiceClientsAsyncPage> listKafkaServiceClients(
            final UUID kafkaServiceId, final KafkaClientsListKafkaServiceClientsOptions options) {
        return listKafkaServiceClients(kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/clients}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<KafkaClientsListKafkaServiceClientsAsyncPage> listKafkaServiceClients(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return listKafkaServiceClients(
                kafkaServiceId, KafkaClientsListKafkaServiceClientsOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/clients}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<KafkaClientsListKafkaServiceClientsAsyncPage> listKafkaServiceClients(
            final UUID kafkaServiceId,
            final KafkaClientsListKafkaServiceClientsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListKafkaServiceClients(kafkaServiceId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListKafkaServiceClients(
                                        response, kafkaServiceId, options, requestOptions));
    }

    private KafkaClientsListKafkaServiceClientsAsyncPage pageOfListKafkaServiceClients(
            KafkaHfClientsPage response,
            final UUID kafkaServiceId,
            final KafkaClientsListKafkaServiceClientsOptions options,
            final RequestOptions requestOptions) {
        List<KafkaHfClientResponse> items = KafkaClients.itemsOfListKafkaServiceClients(response);
        Long next =
                KafkaClients.nextOfListKafkaServiceClients(
                        response, items, options.page().orElse(0L));
        return new KafkaClientsListKafkaServiceClientsAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listKafkaServiceClients(
                                        kafkaServiceId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/clients}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param createKafkaHfClientRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfClientResponse> createKafkaServiceClient(
            final UUID kafkaServiceId,
            final CreateKafkaHfClientRequest createKafkaHfClientRequest) {
        return createKafkaServiceClient(
                kafkaServiceId, createKafkaHfClientRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/clients}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param createKafkaHfClientRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfClientResponse> createKafkaServiceClient(
            final UUID kafkaServiceId,
            final CreateKafkaHfClientRequest createKafkaHfClientRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateKafkaServiceClient(
                        kafkaServiceId, createKafkaHfClientRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code secret} operations.
         *
         * @return the operations
         */
        public KafkaClientsSecretAsync.WithRawResponse secret() {
            return KafkaClientsAsync.this.secret.withRawResponse();
        }

        /**
         * {@code GET /api/v1/kafka-clients/{client_id}}.
         *
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfClientResponse>> retrieve(final UUID clientId) {
            return retrieve(clientId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-clients/{client_id}}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfClientResponse>> retrieve(
                final UUID clientId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(clientId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/kafka-clients/{client_id}}.
         *
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final UUID clientId) {
            return delete(clientId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-clients/{client_id}}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID clientId, final RequestOptions requestOptions) {
            return sync.exchangeDelete(clientId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/kafka-clients/{client_id}}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param updateKafkaHfClientRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfClientResponse>> update(
                final UUID clientId, final UpdateKafkaHfClientRequest updateKafkaHfClientRequest) {
            return update(clientId, updateKafkaHfClientRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/kafka-clients/{client_id}}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param updateKafkaHfClientRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfClientResponse>> update(
                final UUID clientId,
                final UpdateKafkaHfClientRequest updateKafkaHfClientRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(clientId, updateKafkaHfClientRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/kafka-clients/{client_id}/connection-info}.
         *
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaClientConnectionInfo>> retrieveConnectionInfo(
                final UUID clientId) {
            return retrieveConnectionInfo(clientId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-clients/{client_id}/connection-info}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaClientConnectionInfo>> retrieveConnectionInfo(
                final UUID clientId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveConnectionInfo(clientId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/clients}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaClientsListKafkaServiceClientsAsyncPage>>
                listKafkaServiceClients(final UUID kafkaServiceId) {
            return listKafkaServiceClients(
                    kafkaServiceId,
                    KafkaClientsListKafkaServiceClientsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/clients}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaClientsListKafkaServiceClientsAsyncPage>>
                listKafkaServiceClients(
                        final UUID kafkaServiceId,
                        final KafkaClientsListKafkaServiceClientsOptions options) {
            return listKafkaServiceClients(kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/clients}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaClientsListKafkaServiceClientsAsyncPage>>
                listKafkaServiceClients(
                        final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return listKafkaServiceClients(
                    kafkaServiceId,
                    KafkaClientsListKafkaServiceClientsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/clients}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaClientsListKafkaServiceClientsAsyncPage>>
                listKafkaServiceClients(
                        final UUID kafkaServiceId,
                        final KafkaClientsListKafkaServiceClientsOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListKafkaServiceClients(kafkaServiceId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListKafkaServiceClients(
                                                    response.body(),
                                                    kafkaServiceId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/clients}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param createKafkaHfClientRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfClientResponse>> createKafkaServiceClient(
                final UUID kafkaServiceId,
                final CreateKafkaHfClientRequest createKafkaHfClientRequest) {
            return createKafkaServiceClient(
                    kafkaServiceId, createKafkaHfClientRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/clients}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param createKafkaHfClientRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfClientResponse>> createKafkaServiceClient(
                final UUID kafkaServiceId,
                final CreateKafkaHfClientRequest createKafkaHfClientRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateKafkaServiceClient(
                            kafkaServiceId, createKafkaHfClientRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
