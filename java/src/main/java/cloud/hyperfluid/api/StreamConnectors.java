// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CreateStreamConnectorRequest;
import cloud.hyperfluid.models.StreamConnectorActionRequest;
import cloud.hyperfluid.models.StreamConnectorKindResponse;
import cloud.hyperfluid.models.StreamConnectorResponse;
import cloud.hyperfluid.models.StreamConnectorsPage;
import cloud.hyperfluid.models.UpdateStreamConnectorRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code stream_connectors} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class StreamConnectors {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public StreamConnectors(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page: the response body, its items and the way to the next pages
     */
    public StreamConnectorsListPage list(final UUID orgId, final UUID harborId) {
        return list(orgId, harborId, StreamConnectorsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public StreamConnectorsListPage list(
            final UUID orgId, final UUID harborId, final StreamConnectorsListOptions options) {
        return list(orgId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public StreamConnectorsListPage list(
            final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
        return list(orgId, harborId, StreamConnectorsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public StreamConnectorsListPage list(
            final UUID orgId,
            final UUID harborId,
            final StreamConnectorsListOptions options,
            final RequestOptions requestOptions) {
        return pageOfList(
                exchangeList(orgId, harborId, options, requestOptions).send(),
                orgId,
                harborId,
                options,
                requestOptions);
    }

    HyperfluidHttpClient.Exchange<StreamConnectorsPage> exchangeList(
            final UUID orgId,
            final UUID harborId,
            final StreamConnectorsListOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "org_id",
                                        Utils.encodePathParam("org_id", orgId, "simple", false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("stream-connectors");
        Long value1 = options.page().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("page", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.limit().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value2));
        }
        UUID value3 = options.kafkaServiceId().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("kafka_service_id", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(StreamConnectorsPage.class);
    }

    private StreamConnectorsListPage pageOfList(
            StreamConnectorsPage response,
            final UUID orgId,
            final UUID harborId,
            final StreamConnectorsListOptions options,
            final RequestOptions requestOptions) {
        List<StreamConnectorResponse> items = itemsOfList(response);
        Long next = nextOfList(response, items, options.page().orElse(0L));
        return new StreamConnectorsListPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        orgId,
                                        harborId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    static List<StreamConnectorResponse> itemsOfList(StreamConnectorsPage response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static Long nextOfList(
            StreamConnectorsPage response, List<StreamConnectorResponse> items, Long current) {
        if (items.isEmpty()) {
            return null;
        }
        return current + 1;
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createStreamConnectorRequest the request body
     * @return the response body
     */
    public StreamConnectorResponse create(
            final UUID orgId,
            final UUID harborId,
            final CreateStreamConnectorRequest createStreamConnectorRequest) {
        return create(orgId, harborId, createStreamConnectorRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createStreamConnectorRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public StreamConnectorResponse create(
            final UUID orgId,
            final UUID harborId,
            final CreateStreamConnectorRequest createStreamConnectorRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(orgId, harborId, createStreamConnectorRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<StreamConnectorResponse> exchangeCreate(
            final UUID orgId,
            final UUID harborId,
            final CreateStreamConnectorRequest createStreamConnectorRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(orgId, "org_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(createStreamConnectorRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "org_id",
                                        Utils.encodePathParam("org_id", orgId, "simple", false)))
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("stream-connectors")
                        .build();
        return client.call("POST", url)
                .json(createStreamConnectorRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(StreamConnectorResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/stream-connectors/catalog}.
     *
     * @param orgId the {@code org_id} path parameter
     * @return the response body
     */
    public List<StreamConnectorKindResponse> listCatalog(final UUID orgId) {
        return listCatalog(orgId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/stream-connectors/catalog}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<StreamConnectorKindResponse> listCatalog(
            final UUID orgId, final RequestOptions requestOptions) {
        return exchangeListCatalog(orgId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<StreamConnectorKindResponse>> exchangeListCatalog(
            final UUID orgId, final RequestOptions requestOptions) {
        Objects.requireNonNull(orgId, "org_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "org_id",
                                        Utils.encodePathParam("org_id", orgId, "simple", false)))
                        .addPathSegments("stream-connectors/catalog")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<StreamConnectorKindResponse>>() {});
    }

    /**
     * {@code GET /api/v1/stream-connectors/{connector_id}}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @return the response body
     */
    public StreamConnectorResponse retrieve(final UUID connectorId) {
        return retrieve(connectorId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/stream-connectors/{connector_id}}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public StreamConnectorResponse retrieve(
            final UUID connectorId, final RequestOptions requestOptions) {
        return exchangeRetrieve(connectorId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<StreamConnectorResponse> exchangeRetrieve(
            final UUID connectorId, final RequestOptions requestOptions) {
        Objects.requireNonNull(connectorId, "connector_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/stream-connectors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "connector_id",
                                        Utils.encodePathParam(
                                                "connector_id", connectorId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(StreamConnectorResponse.class);
    }

    /**
     * {@code DELETE /api/v1/stream-connectors/{connector_id}}.
     *
     * @param connectorId the {@code connector_id} path parameter
     */
    public void delete(final UUID connectorId) {
        delete(connectorId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/stream-connectors/{connector_id}}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(final UUID connectorId, final RequestOptions requestOptions) {
        exchangeDelete(connectorId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID connectorId, final RequestOptions requestOptions) {
        Objects.requireNonNull(connectorId, "connector_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/stream-connectors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "connector_id",
                                        Utils.encodePathParam(
                                                "connector_id", connectorId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/stream-connectors/{connector_id}}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @param updateStreamConnectorRequest the request body
     * @return the response body
     */
    public StreamConnectorResponse update(
            final UUID connectorId,
            final UpdateStreamConnectorRequest updateStreamConnectorRequest) {
        return update(connectorId, updateStreamConnectorRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/stream-connectors/{connector_id}}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @param updateStreamConnectorRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public StreamConnectorResponse update(
            final UUID connectorId,
            final UpdateStreamConnectorRequest updateStreamConnectorRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(connectorId, updateStreamConnectorRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<StreamConnectorResponse> exchangeUpdate(
            final UUID connectorId,
            final UpdateStreamConnectorRequest updateStreamConnectorRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(connectorId, "connector_id");
        Objects.requireNonNull(updateStreamConnectorRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/stream-connectors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "connector_id",
                                        Utils.encodePathParam(
                                                "connector_id", connectorId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateStreamConnectorRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(StreamConnectorResponse.class);
    }

    /**
     * {@code POST /api/v1/stream-connectors/{connector_id}/actions}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @param streamConnectorActionRequest the request body
     * @return the response body
     */
    public StreamConnectorResponse createAction(
            final UUID connectorId,
            final StreamConnectorActionRequest streamConnectorActionRequest) {
        return createAction(connectorId, streamConnectorActionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/stream-connectors/{connector_id}/actions}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @param streamConnectorActionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public StreamConnectorResponse createAction(
            final UUID connectorId,
            final StreamConnectorActionRequest streamConnectorActionRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateAction(connectorId, streamConnectorActionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<StreamConnectorResponse> exchangeCreateAction(
            final UUID connectorId,
            final StreamConnectorActionRequest streamConnectorActionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(connectorId, "connector_id");
        Objects.requireNonNull(streamConnectorActionRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/stream-connectors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "connector_id",
                                        Utils.encodePathParam(
                                                "connector_id", connectorId, "simple", false)))
                        .addPathSegments("actions")
                        .build();
        return client.call("POST", url)
                .json(streamConnectorActionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(StreamConnectorResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page
         */
        public ApiResponse<StreamConnectorsListPage> list(final UUID orgId, final UUID harborId) {
            return list(orgId, harborId, StreamConnectorsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<StreamConnectorsListPage> list(
                final UUID orgId, final UUID harborId, final StreamConnectorsListOptions options) {
            return list(orgId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<StreamConnectorsListPage> list(
                final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
            return list(orgId, harborId, StreamConnectorsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<StreamConnectorsListPage> list(
                final UUID orgId,
                final UUID harborId,
                final StreamConnectorsListOptions options,
                final RequestOptions requestOptions) {
            ApiResponse<StreamConnectorsPage> response =
                    exchangeList(orgId, harborId, options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), orgId, harborId, options, requestOptions));
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createStreamConnectorRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<StreamConnectorResponse> create(
                final UUID orgId,
                final UUID harborId,
                final CreateStreamConnectorRequest createStreamConnectorRequest) {
            return create(orgId, harborId, createStreamConnectorRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createStreamConnectorRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<StreamConnectorResponse> create(
                final UUID orgId,
                final UUID harborId,
                final CreateStreamConnectorRequest createStreamConnectorRequest,
                final RequestOptions requestOptions) {
            return StreamConnectors.this
                    .exchangeCreate(orgId, harborId, createStreamConnectorRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/stream-connectors/catalog}.
         *
         * @param orgId the {@code org_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<StreamConnectorKindResponse>> listCatalog(final UUID orgId) {
            return listCatalog(orgId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/stream-connectors/catalog}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<StreamConnectorKindResponse>> listCatalog(
                final UUID orgId, final RequestOptions requestOptions) {
            return StreamConnectors.this.exchangeListCatalog(orgId, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/stream-connectors/{connector_id}}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<StreamConnectorResponse> retrieve(final UUID connectorId) {
            return retrieve(connectorId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/stream-connectors/{connector_id}}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<StreamConnectorResponse> retrieve(
                final UUID connectorId, final RequestOptions requestOptions) {
            return StreamConnectors.this.exchangeRetrieve(connectorId, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/v1/stream-connectors/{connector_id}}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID connectorId) {
            return delete(connectorId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/stream-connectors/{connector_id}}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID connectorId, final RequestOptions requestOptions) {
            return StreamConnectors.this.exchangeDelete(connectorId, requestOptions).sendRaw();
        }

        /**
         * {@code PATCH /api/v1/stream-connectors/{connector_id}}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @param updateStreamConnectorRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<StreamConnectorResponse> update(
                final UUID connectorId,
                final UpdateStreamConnectorRequest updateStreamConnectorRequest) {
            return update(connectorId, updateStreamConnectorRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/stream-connectors/{connector_id}}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @param updateStreamConnectorRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<StreamConnectorResponse> update(
                final UUID connectorId,
                final UpdateStreamConnectorRequest updateStreamConnectorRequest,
                final RequestOptions requestOptions) {
            return StreamConnectors.this
                    .exchangeUpdate(connectorId, updateStreamConnectorRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/stream-connectors/{connector_id}/actions}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @param streamConnectorActionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<StreamConnectorResponse> createAction(
                final UUID connectorId,
                final StreamConnectorActionRequest streamConnectorActionRequest) {
            return createAction(connectorId, streamConnectorActionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/stream-connectors/{connector_id}/actions}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @param streamConnectorActionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<StreamConnectorResponse> createAction(
                final UUID connectorId,
                final StreamConnectorActionRequest streamConnectorActionRequest,
                final RequestOptions requestOptions) {
            return StreamConnectors.this
                    .exchangeCreateAction(connectorId, streamConnectorActionRequest, requestOptions)
                    .sendRaw();
        }
    }
}
