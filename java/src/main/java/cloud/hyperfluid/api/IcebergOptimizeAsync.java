// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.IcebergOptimizeConfig;
import cloud.hyperfluid.models.IcebergOptimizeRun;
import cloud.hyperfluid.models.IcebergOptimizeRunsPage;
import cloud.hyperfluid.models.IcebergOptimizeSummary;
import cloud.hyperfluid.models.UpsertOptimizeConfigRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_optimize} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergOptimizeAsync {
    private final IcebergOptimize sync;
    private final WithRawResponse withRawResponse;

    private final IcebergOptimizeRunsAsync runs;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergOptimizeAsync(IcebergOptimize sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.runs = new IcebergOptimizeRunsAsync(sync.runs());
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
     * The {@code runs} operations.
     *
     * @return the operations
     */
    public IcebergOptimizeRunsAsync runs() {
        return runs;
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeConfig> retrieveDataContainerOptimize(
            final UUID dataContainerId) {
        return retrieveDataContainerOptimize(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeConfig> retrieveDataContainerOptimize(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDataContainerOptimize(dataContainerId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param upsertOptimizeConfigRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeConfig> updateDataContainerOptimize(
            final UUID dataContainerId,
            final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest) {
        return updateDataContainerOptimize(
                dataContainerId, upsertOptimizeConfigRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param upsertOptimizeConfigRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeConfig> updateDataContainerOptimize(
            final UUID dataContainerId,
            final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDataContainerOptimize(
                        dataContainerId, upsertOptimizeConfigRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerOptimize(final UUID dataContainerId) {
        return deleteDataContainerOptimize(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerOptimize(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDataContainerOptimize(dataContainerId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage>
            listDataContainerOptimizeHistory(final UUID dataContainerId) {
        return listDataContainerOptimizeHistory(
                dataContainerId,
                IcebergOptimizeListDataContainerOptimizeHistoryOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage>
            listDataContainerOptimizeHistory(
                    final UUID dataContainerId,
                    final IcebergOptimizeListDataContainerOptimizeHistoryOptions options) {
        return listDataContainerOptimizeHistory(dataContainerId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage>
            listDataContainerOptimizeHistory(
                    final UUID dataContainerId, final RequestOptions requestOptions) {
        return listDataContainerOptimizeHistory(
                dataContainerId,
                IcebergOptimizeListDataContainerOptimizeHistoryOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage>
            listDataContainerOptimizeHistory(
                    final UUID dataContainerId,
                    final IcebergOptimizeListDataContainerOptimizeHistoryOptions options,
                    final RequestOptions requestOptions) {
        return sync.exchangeListDataContainerOptimizeHistory(
                        dataContainerId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListDataContainerOptimizeHistory(
                                        response, dataContainerId, options, requestOptions));
    }

    private IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage
            pageOfListDataContainerOptimizeHistory(
                    IcebergOptimizeRunsPage response,
                    final UUID dataContainerId,
                    final IcebergOptimizeListDataContainerOptimizeHistoryOptions options,
                    final RequestOptions requestOptions) {
        List<IcebergOptimizeRun> items =
                IcebergOptimize.itemsOfListDataContainerOptimizeHistory(response);
        Long next =
                IcebergOptimize.nextOfListDataContainerOptimizeHistory(
                        response, items, options.page().orElse(0L));
        return new IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listDataContainerOptimizeHistory(
                                        dataContainerId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    /**
     * Rolling outcome of this catalog's maintenance.
     *
     * <p>Read from the runs the console recorded, not from the metrics store: the runner is a batch
     * pod that is gone by the time anyone looks, so what it did is reported to us and kept rather
     * than scraped.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeSummary> retrieveDataContainerOptimizeSummary(
            final UUID dataContainerId) {
        return retrieveDataContainerOptimizeSummary(dataContainerId, RequestOptions.none());
    }

    /**
     * Rolling outcome of this catalog's maintenance.
     *
     * <p>Read from the runs the console recorded, not from the metrics store: the runner is a batch
     * pod that is gone by the time anyone looks, so what it did is reported to us and kept rather
     * than scraped.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeSummary> retrieveDataContainerOptimizeSummary(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDataContainerOptimizeSummary(dataContainerId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeRun> optimizeTriggerDataContainer(
            final UUID dataContainerId) {
        return optimizeTriggerDataContainer(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeRun> optimizeTriggerDataContainer(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeOptimizeTriggerDataContainer(dataContainerId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code runs} operations.
         *
         * @return the operations
         */
        public IcebergOptimizeRunsAsync.WithRawResponse runs() {
            return IcebergOptimizeAsync.this.runs.withRawResponse();
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeConfig>> retrieveDataContainerOptimize(
                final UUID dataContainerId) {
            return retrieveDataContainerOptimize(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeConfig>> retrieveDataContainerOptimize(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDataContainerOptimize(dataContainerId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param upsertOptimizeConfigRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeConfig>> updateDataContainerOptimize(
                final UUID dataContainerId,
                final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest) {
            return updateDataContainerOptimize(
                    dataContainerId, upsertOptimizeConfigRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param upsertOptimizeConfigRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeConfig>> updateDataContainerOptimize(
                final UUID dataContainerId,
                final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDataContainerOptimize(
                            dataContainerId, upsertOptimizeConfigRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerOptimize(
                final UUID dataContainerId) {
            return deleteDataContainerOptimize(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerOptimize(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteDataContainerOptimize(dataContainerId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage>>
                listDataContainerOptimizeHistory(final UUID dataContainerId) {
            return listDataContainerOptimizeHistory(
                    dataContainerId,
                    IcebergOptimizeListDataContainerOptimizeHistoryOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage>>
                listDataContainerOptimizeHistory(
                        final UUID dataContainerId,
                        final IcebergOptimizeListDataContainerOptimizeHistoryOptions options) {
            return listDataContainerOptimizeHistory(
                    dataContainerId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage>>
                listDataContainerOptimizeHistory(
                        final UUID dataContainerId, final RequestOptions requestOptions) {
            return listDataContainerOptimizeHistory(
                    dataContainerId,
                    IcebergOptimizeListDataContainerOptimizeHistoryOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<
                        ApiResponse<IcebergOptimizeListDataContainerOptimizeHistoryAsyncPage>>
                listDataContainerOptimizeHistory(
                        final UUID dataContainerId,
                        final IcebergOptimizeListDataContainerOptimizeHistoryOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListDataContainerOptimizeHistory(
                            dataContainerId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListDataContainerOptimizeHistory(
                                                    response.body(),
                                                    dataContainerId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * Rolling outcome of this catalog's maintenance.
         *
         * <p>Read from the runs the console recorded, not from the metrics store: the runner is a
         * batch pod that is gone by the time anyone looks, so what it did is reported to us and
         * kept rather than scraped.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeSummary>>
                retrieveDataContainerOptimizeSummary(final UUID dataContainerId) {
            return retrieveDataContainerOptimizeSummary(dataContainerId, RequestOptions.none());
        }

        /**
         * Rolling outcome of this catalog's maintenance.
         *
         * <p>Read from the runs the console recorded, not from the metrics store: the runner is a
         * batch pod that is gone by the time anyone looks, so what it did is reported to us and
         * kept rather than scraped.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeSummary>>
                retrieveDataContainerOptimizeSummary(
                        final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDataContainerOptimizeSummary(
                            dataContainerId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeRun>> optimizeTriggerDataContainer(
                final UUID dataContainerId) {
            return optimizeTriggerDataContainer(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeRun>> optimizeTriggerDataContainer(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeOptimizeTriggerDataContainer(dataContainerId, requestOptions)
                    .sendRawAsync();
        }
    }
}
