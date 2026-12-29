// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateKafkaHfServiceRequest;
import cloud.hyperfluid.models.KafkaClusterCaResponse;
import cloud.hyperfluid.models.KafkaHfServiceResponse;
import cloud.hyperfluid.models.KafkaHfServicesPage;
import cloud.hyperfluid.models.KafkaMetadata;
import cloud.hyperfluid.models.KafkaNodePoolMigrationResponse;
import cloud.hyperfluid.models.UpdateKafkaHfServiceRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code kafka_services} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class KafkaServicesAsync {
    private final KafkaServices sync;
    private final WithRawResponse withRawResponse;

    private final KafkaServicesRebalanceAsync rebalance;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public KafkaServicesAsync(KafkaServices sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.rebalance = new KafkaServicesRebalanceAsync(sync.rebalance());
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
     * The {@code rebalance} operations.
     *
     * @return the operations
     */
    public KafkaServicesRebalanceAsync rebalance() {
        return rebalance;
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfServiceResponse> retrieve(final UUID kafkaServiceId) {
        return retrieve(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfServiceResponse> retrieve(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(kafkaServiceId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteKafkaHfService(final UUID kafkaServiceId) {
        return deleteKafkaHfService(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/kafka-services/{kafka_service_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteKafkaHfService(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteKafkaHfService(kafkaServiceId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/kafka-services/{kafka_service_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param updateKafkaHfServiceRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfServiceResponse> update(
            final UUID kafkaServiceId,
            final UpdateKafkaHfServiceRequest updateKafkaHfServiceRequest) {
        return update(kafkaServiceId, updateKafkaHfServiceRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/kafka-services/{kafka_service_id}}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param updateKafkaHfServiceRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfServiceResponse> update(
            final UUID kafkaServiceId,
            final UpdateKafkaHfServiceRequest updateKafkaHfServiceRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(kafkaServiceId, updateKafkaHfServiceRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/cluster-ca}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaClusterCaResponse> retrieveClusterCa(final UUID kafkaServiceId) {
        return retrieveClusterCa(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/kafka-services/{kafka_service_id}/cluster-ca}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaClusterCaResponse> retrieveClusterCa(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveClusterCa(kafkaServiceId, requestOptions).sendAsync();
    }

    /**
     * The cluster's metadata as the console stored it. Superseded by the live broker routes (<code>
     * GET .../broker</code>, <code>.../topics</code>, <code>.../consumer-groups</code>): the
     * console no longer calls it.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     * @deprecated the API deprecates this operation.
     */
    @Deprecated
    public CompletableFuture<KafkaMetadata> retrieveMetadata(final UUID kafkaServiceId) {
        return retrieveMetadata(kafkaServiceId, RequestOptions.none());
    }

    /**
     * The cluster's metadata as the console stored it. Superseded by the live broker routes (<code>
     * GET .../broker</code>, <code>.../topics</code>, <code>.../consumer-groups</code>): the
     * console no longer calls it.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     * @deprecated the API deprecates this operation.
     */
    @Deprecated
    public CompletableFuture<KafkaMetadata> retrieveMetadata(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveMetadata(kafkaServiceId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/node-pool-migration}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<KafkaNodePoolMigrationResponse> nodePoolMigration(
            final UUID kafkaServiceId) {
        return nodePoolMigration(kafkaServiceId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/kafka-services/{kafka_service_id}/node-pool-migration}.
     *
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaNodePoolMigrationResponse> nodePoolMigration(
            final UUID kafkaServiceId, final RequestOptions requestOptions) {
        return sync.exchangeNodePoolMigration(kafkaServiceId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<KafkaServicesListAsyncPage> list(
            final UUID orgId, final UUID harborId) {
        return list(orgId, harborId, KafkaServicesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<KafkaServicesListAsyncPage> list(
            final UUID orgId, final UUID harborId, final KafkaServicesListOptions options) {
        return list(orgId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<KafkaServicesListAsyncPage> list(
            final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
        return list(orgId, harborId, KafkaServicesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<KafkaServicesListAsyncPage> list(
            final UUID orgId,
            final UUID harborId,
            final KafkaServicesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(orgId, harborId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, orgId, harborId, options, requestOptions));
    }

    private KafkaServicesListAsyncPage pageOfList(
            KafkaHfServicesPage response,
            final UUID orgId,
            final UUID harborId,
            final KafkaServicesListOptions options,
            final RequestOptions requestOptions) {
        List<KafkaHfServiceResponse> items = KafkaServices.itemsOfList(response);
        Long next = KafkaServices.nextOfList(response, items, options.page().orElse(0L));
        return new KafkaServicesListAsyncPage(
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
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createKafkaHfServiceRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfServiceResponse> create(
            final UUID orgId,
            final UUID harborId,
            final CreateKafkaHfServiceRequest createKafkaHfServiceRequest) {
        return create(orgId, harborId, createKafkaHfServiceRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createKafkaHfServiceRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<KafkaHfServiceResponse> create(
            final UUID orgId,
            final UUID harborId,
            final CreateKafkaHfServiceRequest createKafkaHfServiceRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(orgId, harborId, createKafkaHfServiceRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Deprecated: superseded by the id-scoped canonical <code>
     * DELETE /api/v1/kafka-services/{kafka_service_id}</code> above. Kept as a harbor-scoped alias
     * only because hfctl/terraform may still be pinned to this path — do not remove without a
     * deprecation window.
     *
     * <p>Deprecated: use <code>DELETE /api/v1/kafka-services/{kafka_service_id}</code> instead.
     * Kept for existing hfctl/terraform callers pinned to the harbor-scoped path.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteKafkaHfServiceByHarbor(
            final UUID orgId, final UUID harborId, final UUID kafkaServiceId) {
        return deleteKafkaHfServiceByHarbor(orgId, harborId, kafkaServiceId, RequestOptions.none());
    }

    /**
     * Deprecated: superseded by the id-scoped canonical <code>
     * DELETE /api/v1/kafka-services/{kafka_service_id}</code> above. Kept as a harbor-scoped alias
     * only because hfctl/terraform may still be pinned to this path — do not remove without a
     * deprecation window.
     *
     * <p>Deprecated: use <code>DELETE /api/v1/kafka-services/{kafka_service_id}</code> instead.
     * Kept for existing hfctl/terraform callers pinned to the harbor-scoped path.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteKafkaHfServiceByHarbor(
            final UUID orgId,
            final UUID harborId,
            final UUID kafkaServiceId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteKafkaHfServiceByHarbor(
                        orgId, harborId, kafkaServiceId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code rebalance} operations.
         *
         * @return the operations
         */
        public KafkaServicesRebalanceAsync.WithRawResponse rebalance() {
            return KafkaServicesAsync.this.rebalance.withRawResponse();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfServiceResponse>> retrieve(
                final UUID kafkaServiceId) {
            return retrieve(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfServiceResponse>> retrieve(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(kafkaServiceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteKafkaHfService(
                final UUID kafkaServiceId) {
            return deleteKafkaHfService(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/kafka-services/{kafka_service_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteKafkaHfService(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteKafkaHfService(kafkaServiceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/kafka-services/{kafka_service_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param updateKafkaHfServiceRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfServiceResponse>> update(
                final UUID kafkaServiceId,
                final UpdateKafkaHfServiceRequest updateKafkaHfServiceRequest) {
            return update(kafkaServiceId, updateKafkaHfServiceRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/kafka-services/{kafka_service_id}}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param updateKafkaHfServiceRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfServiceResponse>> update(
                final UUID kafkaServiceId,
                final UpdateKafkaHfServiceRequest updateKafkaHfServiceRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(kafkaServiceId, updateKafkaHfServiceRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/cluster-ca}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaClusterCaResponse>> retrieveClusterCa(
                final UUID kafkaServiceId) {
            return retrieveClusterCa(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/kafka-services/{kafka_service_id}/cluster-ca}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaClusterCaResponse>> retrieveClusterCa(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveClusterCa(kafkaServiceId, requestOptions).sendRawAsync();
        }

        /**
         * The cluster's metadata as the console stored it. Superseded by the live broker routes (
         * <code>GET .../broker</code>, <code>.../topics</code>, <code>.../consumer-groups</code>):
         * the console no longer calls it.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         * @deprecated the API deprecates this operation.
         */
        @Deprecated
        public CompletableFuture<ApiResponse<KafkaMetadata>> retrieveMetadata(
                final UUID kafkaServiceId) {
            return retrieveMetadata(kafkaServiceId, RequestOptions.none());
        }

        /**
         * The cluster's metadata as the console stored it. Superseded by the live broker routes (
         * <code>GET .../broker</code>, <code>.../topics</code>, <code>.../consumer-groups</code>):
         * the console no longer calls it.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         * @deprecated the API deprecates this operation.
         */
        @Deprecated
        public CompletableFuture<ApiResponse<KafkaMetadata>> retrieveMetadata(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveMetadata(kafkaServiceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/node-pool-migration}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaNodePoolMigrationResponse>> nodePoolMigration(
                final UUID kafkaServiceId) {
            return nodePoolMigration(kafkaServiceId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/kafka-services/{kafka_service_id}/node-pool-migration}.
         *
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaNodePoolMigrationResponse>> nodePoolMigration(
                final UUID kafkaServiceId, final RequestOptions requestOptions) {
            return sync.exchangeNodePoolMigration(kafkaServiceId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaServicesListAsyncPage>> list(
                final UUID orgId, final UUID harborId) {
            return list(orgId, harborId, KafkaServicesListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaServicesListAsyncPage>> list(
                final UUID orgId, final UUID harborId, final KafkaServicesListOptions options) {
            return list(orgId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaServicesListAsyncPage>> list(
                final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
            return list(orgId, harborId, KafkaServicesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<KafkaServicesListAsyncPage>> list(
                final UUID orgId,
                final UUID harborId,
                final KafkaServicesListOptions options,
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
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createKafkaHfServiceRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfServiceResponse>> create(
                final UUID orgId,
                final UUID harborId,
                final CreateKafkaHfServiceRequest createKafkaHfServiceRequest) {
            return create(orgId, harborId, createKafkaHfServiceRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createKafkaHfServiceRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<KafkaHfServiceResponse>> create(
                final UUID orgId,
                final UUID harborId,
                final CreateKafkaHfServiceRequest createKafkaHfServiceRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(orgId, harborId, createKafkaHfServiceRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Deprecated: superseded by the id-scoped canonical <code>
         * DELETE /api/v1/kafka-services/{kafka_service_id}</code> above. Kept as a harbor-scoped
         * alias only because hfctl/terraform may still be pinned to this path — do not remove
         * without a deprecation window.
         *
         * <p>Deprecated: use <code>DELETE /api/v1/kafka-services/{kafka_service_id}</code> instead.
         * Kept for existing hfctl/terraform callers pinned to the harbor-scoped path.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteKafkaHfServiceByHarbor(
                final UUID orgId, final UUID harborId, final UUID kafkaServiceId) {
            return deleteKafkaHfServiceByHarbor(
                    orgId, harborId, kafkaServiceId, RequestOptions.none());
        }

        /**
         * Deprecated: superseded by the id-scoped canonical <code>
         * DELETE /api/v1/kafka-services/{kafka_service_id}</code> above. Kept as a harbor-scoped
         * alias only because hfctl/terraform may still be pinned to this path — do not remove
         * without a deprecation window.
         *
         * <p>Deprecated: use <code>DELETE /api/v1/kafka-services/{kafka_service_id}</code> instead.
         * Kept for existing hfctl/terraform callers pinned to the harbor-scoped path.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteKafkaHfServiceByHarbor(
                final UUID orgId,
                final UUID harborId,
                final UUID kafkaServiceId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteKafkaHfServiceByHarbor(
                            orgId, harborId, kafkaServiceId, requestOptions)
                    .sendRawAsync();
        }
    }
}
