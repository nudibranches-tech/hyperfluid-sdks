// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateKafkaHfClientRequest;
import cloud.hyperfluid.models.KafkaClientConnectionInfo;
import cloud.hyperfluid.models.KafkaHfClientResponse;
import cloud.hyperfluid.models.KafkaHfClientsPage;
import cloud.hyperfluid.models.UpdateKafkaHfClientRequest;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code kafka_clients} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class KafkaClients {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final KafkaClientsSecret secret;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public KafkaClients(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.secret = new KafkaClientsSecret(client);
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
    public KafkaClientsSecret secret() {
        return secret;
    }

    /**
     * {@code GET /api/v1/kafka-clients/{client_id}}.
     *
     * @param clientId the {@code client_id} path parameter
     * @return the response body
     */
    public KafkaHfClientResponse retrieve(final UUID clientId) {
        return retrieve(clientId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-clients/{client_id}}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfClientResponse retrieve(
            final UUID clientId, final RequestOptions requestOptions) {
        return exchangeRetrieve(clientId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfClientResponse> exchangeRetrieve(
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
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(KafkaHfClientResponse.class);
    }

    /**
     * {@code DELETE /api/v1/kafka-clients/{client_id}}.
     *
     * @param clientId the {@code client_id} path parameter
     */
    public void delete(final UUID clientId) {
        delete(clientId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-clients/{client_id}}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final UUID clientId, final RequestOptions requestOptions) {
        exchangeDelete(clientId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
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
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/kafka-clients/{client_id}}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param updateKafkaHfClientRequest the request body
     * @return the response body
     */
    public KafkaHfClientResponse update(
            final UUID clientId, final UpdateKafkaHfClientRequest updateKafkaHfClientRequest) {
        return update(clientId, updateKafkaHfClientRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/kafka-clients/{client_id}}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param updateKafkaHfClientRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaHfClientResponse update(
            final UUID clientId,
            final UpdateKafkaHfClientRequest updateKafkaHfClientRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(clientId, updateKafkaHfClientRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfClientResponse> exchangeUpdate(
            final UUID clientId,
            final UpdateKafkaHfClientRequest updateKafkaHfClientRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(clientId, "client_id");
        Objects.requireNonNull(updateKafkaHfClientRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-clients")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "client_id",
                                        Utils.encodePathParam(
                                                "client_id", clientId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateKafkaHfClientRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(KafkaHfClientResponse.class);
    }

    /**
     * {@code GET /api/v1/kafka-clients/{client_id}/connection-info}.
     *
     * @param clientId the {@code client_id} path parameter
     * @return the response body
     */
    public KafkaClientConnectionInfo retrieveConnectionInfo(final UUID clientId) {
        return retrieveConnectionInfo(clientId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-clients/{client_id}/connection-info}.
     *
     * @param clientId the {@code client_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public KafkaClientConnectionInfo retrieveConnectionInfo(
            final UUID clientId, final RequestOptions requestOptions) {
        return exchangeRetrieveConnectionInfo(clientId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<KafkaClientConnectionInfo> exchangeRetrieveConnectionInfo(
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
                        .addPathSegments("connection-info")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(KafkaClientConnectionInfo.class);
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/clients}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaClientsListKafkaServiceClientsPage listKafkaServiceClients(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaClientsListKafkaServiceClientsPage listKafkaServiceClients(
            final UUID kafkaServiceId, final KafkaClientsListKafkaServiceClientsOptions options) {
        return listKafkaServiceClients(kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/clients}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaClientsListKafkaServiceClientsPage listKafkaServiceClients(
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
     * @return the page: the response body, its items and the way to the next pages
     */
    public KafkaClientsListKafkaServiceClientsPage listKafkaServiceClients(
            final UUID kafkaServiceId,
            final KafkaClientsListKafkaServiceClientsOptions options,
            final RequestOptions requestOptions) {
        return pageOfListKafkaServiceClients(
                exchangeListKafkaServiceClients(kafkaServiceId, options, requestOptions).send(),
                kafkaServiceId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<KafkaHfClientsPage> exchangeListKafkaServiceClients(
            final UUID kafkaServiceId,
            final KafkaClientsListKafkaServiceClientsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-services")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kafka_service_id",
                                        Utils.encodePathParam(
                                                "kafka_service_id",
                                                kafkaServiceId,
                                                "simple",
                                                false)))
                        .addPathSegments("clients");
        Long value1 = options.page().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        String value3 = options.search().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("search", value3);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(KafkaHfClientsPage.class);
    }

    private KafkaClientsListKafkaServiceClientsPage pageOfListKafkaServiceClients(
            KafkaHfClientsPage response,
            final UUID kafkaServiceId,
            final KafkaClientsListKafkaServiceClientsOptions options,
            final RequestOptions requestOptions) {
        List<KafkaHfClientResponse> items = itemsOfListKafkaServiceClients(response);
        Long next = nextOfListKafkaServiceClients(response, items, options.page().orElse(0L));
        return new KafkaClientsListKafkaServiceClientsPage(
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

    static List<KafkaHfClientResponse> itemsOfListKafkaServiceClients(KafkaHfClientsPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfListKafkaServiceClients(
            KafkaHfClientsPage response, List<KafkaHfClientResponse> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/clients}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param createKafkaHfClientRequest the request body
     * @return the response body
     */
    public KafkaHfClientResponse createKafkaServiceClient(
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
     * @return the response body
     */
    public KafkaHfClientResponse createKafkaServiceClient(
            final UUID kafkaServiceId,
            final CreateKafkaHfClientRequest createKafkaHfClientRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateKafkaServiceClient(
                        kafkaServiceId, createKafkaHfClientRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<KafkaHfClientResponse> exchangeCreateKafkaServiceClient(
            final UUID kafkaServiceId,
            final CreateKafkaHfClientRequest createKafkaHfClientRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
        Objects.requireNonNull(createKafkaHfClientRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/kafka-services")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kafka_service_id",
                                        Utils.encodePathParam(
                                                "kafka_service_id",
                                                kafkaServiceId,
                                                "simple",
                                                false)))
                        .addPathSegments("clients")
                        .build();
        return client.call("POST", url)
                .json(createKafkaHfClientRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(KafkaHfClientResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code secret} operations.
         *
         * @return the operations
         */
        public KafkaClientsSecret.WithRawResponse secret() {
            return KafkaClients.this.secret.withRawResponse();
        }

        /**
         * {@code GET /api/v1/kafka-clients/{client_id}}.
         *
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfClientResponse> retrieve(final UUID clientId) {
            return retrieve(clientId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-clients/{client_id}}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfClientResponse> retrieve(
                final UUID clientId, final RequestOptions requestOptions) {
            return KafkaClients.this.exchangeRetrieve(clientId, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/v1/kafka-clients/{client_id}}.
         *
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID clientId) {
            return delete(clientId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-clients/{client_id}}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID clientId, final RequestOptions requestOptions) {
            return KafkaClients.this.exchangeDelete(clientId, requestOptions).sendRaw();
        }

        /**
         * {@code PATCH /api/v1/kafka-clients/{client_id}}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param updateKafkaHfClientRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfClientResponse> update(
                final UUID clientId, final UpdateKafkaHfClientRequest updateKafkaHfClientRequest) {
            return update(clientId, updateKafkaHfClientRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/kafka-clients/{client_id}}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param updateKafkaHfClientRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfClientResponse> update(
                final UUID clientId,
                final UpdateKafkaHfClientRequest updateKafkaHfClientRequest,
                final RequestOptions requestOptions) {
            return KafkaClients.this
                    .exchangeUpdate(clientId, updateKafkaHfClientRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/kafka-clients/{client_id}/connection-info}.
         *
         * @param clientId the {@code client_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<KafkaClientConnectionInfo> retrieveConnectionInfo(final UUID clientId) {
            return retrieveConnectionInfo(clientId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-clients/{client_id}/connection-info}.
         *
         * @param clientId the {@code client_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<KafkaClientConnectionInfo> retrieveConnectionInfo(
                final UUID clientId, final RequestOptions requestOptions) {
            return KafkaClients.this
                    .exchangeRetrieveConnectionInfo(clientId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/clients}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<KafkaClientsListKafkaServiceClientsPage> listKafkaServiceClients(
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
         * @return the status, headers and page
         */
        public ApiResponse<KafkaClientsListKafkaServiceClientsPage> listKafkaServiceClients(
                final UUID kafkaServiceId,
                final KafkaClientsListKafkaServiceClientsOptions options) {
            return listKafkaServiceClients(kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/clients}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<KafkaClientsListKafkaServiceClientsPage> listKafkaServiceClients(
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
         * @return the status, headers and page
         */
        public ApiResponse<KafkaClientsListKafkaServiceClientsPage> listKafkaServiceClients(
                final UUID kafkaServiceId,
                final KafkaClientsListKafkaServiceClientsOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<KafkaHfClientsPage> response =
                    exchangeListKafkaServiceClients(kafkaServiceId, options, requestOptions)
                            .sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfListKafkaServiceClients(
                            response.body(), kafkaServiceId, options, requestOptions));
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/clients}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param createKafkaHfClientRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfClientResponse> createKafkaServiceClient(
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
         * @return the status, headers and body
         */
        public ApiResponse<KafkaHfClientResponse> createKafkaServiceClient(
                final UUID kafkaServiceId,
                final CreateKafkaHfClientRequest createKafkaHfClientRequest,
                final RequestOptions requestOptions) {
            return KafkaClients.this
                    .exchangeCreateKafkaServiceClient(
                            kafkaServiceId, createKafkaHfClientRequest, requestOptions)
                    .sendRaw();
        }
    }
}
