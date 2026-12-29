// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateKafkaHfReplicationRequest;
import cloud.hyperfluid.models.KafkaHfReplicationResponse;
import cloud.hyperfluid.models.KafkaHfReplicationsPage;
import cloud.hyperfluid.models.UpdateKafkaHfReplicationRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_replication} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaReplicationAsync {
    private final KafkaReplication sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaReplicationAsync(KafkaReplication sync) {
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
     * {@code GET /api/v1/kafka-replications/{replication_id}}.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfReplicationResponse> retrieve(final UUID replicationId) {
        return retrieve(replicationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-replications/{replication_id}}.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfReplicationResponse> retrieve(
            final UUID replicationId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(replicationId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/kafka-replications/{replication_id}}.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID replicationId) {
        return delete(replicationId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-replications/{replication_id}}.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID replicationId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(replicationId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/kafka-replications/{replication_id}}.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @param updateKafkaHfReplicationRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfReplicationResponse> update(
            final UUID replicationId,
            final UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest) {
        return update(replicationId, updateKafkaHfReplicationRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/kafka-replications/{replication_id}}.
     *
     * @param replicationId the {@code replication_id} path parameter
     * @param updateKafkaHfReplicationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfReplicationResponse> update(
            final UUID replicationId,
            final UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(replicationId, updateKafkaHfReplicationRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<KafkaReplicationListAsyncPage> list(
            final UUID orgId, final UUID harborId) {
        return list(orgId, harborId, KafkaReplicationListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<KafkaReplicationListAsyncPage> list(
            final UUID orgId, final UUID harborId, final KafkaReplicationListOptions options) {
        return list(orgId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<KafkaReplicationListAsyncPage> list(
            final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
        return list(orgId, harborId, KafkaReplicationListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<KafkaReplicationListAsyncPage> list(
            final UUID orgId,
            final UUID harborId,
            final KafkaReplicationListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(orgId, harborId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, orgId, harborId, options, requestOptions));
    }

    private KafkaReplicationListAsyncPage pageOfList(
            KafkaHfReplicationsPage response,
            final UUID orgId,
            final UUID harborId,
            final KafkaReplicationListOptions options,
            final RequestOptions requestOptions) {
        List<KafkaHfReplicationResponse> items = KafkaReplication.itemsOfList(response);
        Long next = KafkaReplication.nextOfList(response, items, options.page().orElse(0L));
        return new KafkaReplicationListAsyncPage(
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
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createKafkaHfReplicationRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfReplicationResponse> create(
            final UUID orgId,
            final UUID harborId,
            final CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest) {
        return create(orgId, harborId, createKafkaHfReplicationRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createKafkaHfReplicationRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfReplicationResponse> create(
            final UUID orgId,
            final UUID harborId,
            final CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(orgId, harborId, createKafkaHfReplicationRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/kafka-replications/{replication_id}}.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfReplicationResponse>> retrieve(
                final UUID replicationId) {
            return retrieve(replicationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-replications/{replication_id}}.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfReplicationResponse>> retrieve(
                final UUID replicationId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(replicationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/kafka-replications/{replication_id}}.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final UUID replicationId) {
            return delete(replicationId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-replications/{replication_id}}.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID replicationId, final RequestOptions requestOptions) {
            return sync.exchangeDelete(replicationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/kafka-replications/{replication_id}}.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @param updateKafkaHfReplicationRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfReplicationResponse>> update(
                final UUID replicationId,
                final UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest) {
            return update(replicationId, updateKafkaHfReplicationRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/kafka-replications/{replication_id}}.
         *
         * @param replicationId the {@code replication_id} path parameter
         * @param updateKafkaHfReplicationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfReplicationResponse>> update(
                final UUID replicationId,
                final UpdateKafkaHfReplicationRequest updateKafkaHfReplicationRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            replicationId, updateKafkaHfReplicationRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaReplicationListAsyncPage>> list(
                final UUID orgId, final UUID harborId) {
            return list(orgId, harborId, KafkaReplicationListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaReplicationListAsyncPage>> list(
                final UUID orgId, final UUID harborId, final KafkaReplicationListOptions options) {
            return list(orgId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaReplicationListAsyncPage>> list(
                final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
            return list(orgId, harborId, KafkaReplicationListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaReplicationListAsyncPage>> list(
                final UUID orgId,
                final UUID harborId,
                final KafkaReplicationListOptions options,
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
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createKafkaHfReplicationRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfReplicationResponse>> create(
                final UUID orgId,
                final UUID harborId,
                final CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest) {
            return create(orgId, harborId, createKafkaHfReplicationRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createKafkaHfReplicationRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfReplicationResponse>> create(
                final UUID orgId,
                final UUID harborId,
                final CreateKafkaHfReplicationRequest createKafkaHfReplicationRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            orgId, harborId, createKafkaHfReplicationRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
