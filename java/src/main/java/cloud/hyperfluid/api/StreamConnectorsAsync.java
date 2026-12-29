// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateStreamConnectorRequest;
import cloud.hyperfluid.models.StreamConnectorActionRequest;
import cloud.hyperfluid.models.StreamConnectorKindResponse;
import cloud.hyperfluid.models.StreamConnectorResponse;
import cloud.hyperfluid.models.StreamConnectorsPage;
import cloud.hyperfluid.models.UpdateStreamConnectorRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code stream_connectors} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class StreamConnectorsAsync {
    private final StreamConnectors sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public StreamConnectorsAsync(StreamConnectors sync) {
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
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<StreamConnectorsListAsyncPage> list(
            final UUID orgId, final UUID harborId) {
        return list(orgId, harborId, StreamConnectorsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<StreamConnectorsListAsyncPage> list(
            final UUID orgId, final UUID harborId, final StreamConnectorsListOptions options) {
        return list(orgId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<StreamConnectorsListAsyncPage> list(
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
     * @return the page, once received
     */
    public CompletableFuture<StreamConnectorsListAsyncPage> list(
            final UUID orgId,
            final UUID harborId,
            final StreamConnectorsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(orgId, harborId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, orgId, harborId, options, requestOptions));
    }

    private StreamConnectorsListAsyncPage pageOfList(
            StreamConnectorsPage response,
            final UUID orgId,
            final UUID harborId,
            final StreamConnectorsListOptions options,
            final RequestOptions requestOptions) {
        List<StreamConnectorResponse> items = StreamConnectors.itemsOfList(response);
        Long next = StreamConnectors.nextOfList(response, items, options.page().orElse(0L));
        return new StreamConnectorsListAsyncPage(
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

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createStreamConnectorRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<StreamConnectorResponse> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<StreamConnectorResponse> create(
            final UUID orgId,
            final UUID harborId,
            final CreateStreamConnectorRequest createStreamConnectorRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(orgId, harborId, createStreamConnectorRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/stream-connectors/catalog}.
     *
     * @param orgId the {@code org_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<StreamConnectorKindResponse>> listCatalog(final UUID orgId) {
        return listCatalog(orgId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/stream-connectors/catalog}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<StreamConnectorKindResponse>> listCatalog(
            final UUID orgId, final RequestOptions requestOptions) {
        return sync.exchangeListCatalog(orgId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/stream-connectors/{connector_id}}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<StreamConnectorResponse> retrieve(final UUID connectorId) {
        return retrieve(connectorId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/stream-connectors/{connector_id}}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<StreamConnectorResponse> retrieve(
            final UUID connectorId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(connectorId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/stream-connectors/{connector_id}}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID connectorId) {
        return delete(connectorId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/stream-connectors/{connector_id}}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID connectorId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(connectorId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/stream-connectors/{connector_id}}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @param updateStreamConnectorRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<StreamConnectorResponse> update(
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
     * @return the response body, once received
     */
    public CompletableFuture<StreamConnectorResponse> update(
            final UUID connectorId,
            final UpdateStreamConnectorRequest updateStreamConnectorRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(connectorId, updateStreamConnectorRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/stream-connectors/{connector_id}/actions}.
     *
     * @param connectorId the {@code connector_id} path parameter
     * @param streamConnectorActionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<StreamConnectorResponse> createAction(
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
     * @return the response body, once received
     */
    public CompletableFuture<StreamConnectorResponse> createAction(
            final UUID connectorId,
            final StreamConnectorActionRequest streamConnectorActionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateAction(connectorId, streamConnectorActionRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<StreamConnectorsListAsyncPage>> list(
                final UUID orgId, final UUID harborId) {
            return list(orgId, harborId, StreamConnectorsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<StreamConnectorsListAsyncPage>> list(
                final UUID orgId, final UUID harborId, final StreamConnectorsListOptions options) {
            return list(orgId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<StreamConnectorsListAsyncPage>> list(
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
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<StreamConnectorsListAsyncPage>> list(
                final UUID orgId,
                final UUID harborId,
                final StreamConnectorsListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(orgId, harborId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    orgId,
                                                    harborId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createStreamConnectorRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StreamConnectorResponse>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StreamConnectorResponse>> create(
                final UUID orgId,
                final UUID harborId,
                final CreateStreamConnectorRequest createStreamConnectorRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            orgId, harborId, createStreamConnectorRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/stream-connectors/catalog}.
         *
         * @param orgId the {@code org_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<StreamConnectorKindResponse>>> listCatalog(
                final UUID orgId) {
            return listCatalog(orgId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/stream-connectors/catalog}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<StreamConnectorKindResponse>>> listCatalog(
                final UUID orgId, final RequestOptions requestOptions) {
            return sync.exchangeListCatalog(orgId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/stream-connectors/{connector_id}}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StreamConnectorResponse>> retrieve(
                final UUID connectorId) {
            return retrieve(connectorId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/stream-connectors/{connector_id}}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StreamConnectorResponse>> retrieve(
                final UUID connectorId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(connectorId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/stream-connectors/{connector_id}}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final UUID connectorId) {
            return delete(connectorId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/stream-connectors/{connector_id}}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID connectorId, final RequestOptions requestOptions) {
            return sync.exchangeDelete(connectorId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/stream-connectors/{connector_id}}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @param updateStreamConnectorRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StreamConnectorResponse>> update(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StreamConnectorResponse>> update(
                final UUID connectorId,
                final UpdateStreamConnectorRequest updateStreamConnectorRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(connectorId, updateStreamConnectorRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/stream-connectors/{connector_id}/actions}.
         *
         * @param connectorId the {@code connector_id} path parameter
         * @param streamConnectorActionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StreamConnectorResponse>> createAction(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<StreamConnectorResponse>> createAction(
                final UUID connectorId,
                final StreamConnectorActionRequest streamConnectorActionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateAction(
                            connectorId, streamConnectorActionRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
