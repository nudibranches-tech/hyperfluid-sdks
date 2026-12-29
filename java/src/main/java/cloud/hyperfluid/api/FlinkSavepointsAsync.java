// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.FlinkHfDeploymentResponse;
import cloud.hyperfluid.models.FlinkHfSavepointResponse;
import cloud.hyperfluid.models.FlinkHfSavepointsPage;
import cloud.hyperfluid.models.RestoreFlinkHfDeploymentRequest;
import cloud.hyperfluid.models.TriggerFlinkHfSavepointRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code flink_savepoints} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FlinkSavepointsAsync {
    private final FlinkSavepoints sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FlinkSavepointsAsync(FlinkSavepoints sync) {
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
     * {@code POST /api/v1/flink-deployments/{deployment_id}/restore}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param restoreFlinkHfDeploymentRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfDeploymentResponse> restoreFlinkDeployment(
            final UUID deploymentId,
            final RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest) {
        return restoreFlinkDeployment(
                deploymentId, restoreFlinkHfDeploymentRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/restore}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param restoreFlinkHfDeploymentRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfDeploymentResponse> restoreFlinkDeployment(
            final UUID deploymentId,
            final RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeRestoreFlinkDeployment(
                        deploymentId, restoreFlinkHfDeploymentRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage>
            listFlinkDeploymentSavepoints(final UUID deploymentId) {
        return listFlinkDeploymentSavepoints(
                deploymentId,
                FlinkSavepointsListFlinkDeploymentSavepointsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage>
            listFlinkDeploymentSavepoints(
                    final UUID deploymentId,
                    final FlinkSavepointsListFlinkDeploymentSavepointsOptions options) {
        return listFlinkDeploymentSavepoints(deploymentId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage>
            listFlinkDeploymentSavepoints(
                    final UUID deploymentId, final RequestOptions requestOptions) {
        return listFlinkDeploymentSavepoints(
                deploymentId,
                FlinkSavepointsListFlinkDeploymentSavepointsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage>
            listFlinkDeploymentSavepoints(
                    final UUID deploymentId,
                    final FlinkSavepointsListFlinkDeploymentSavepointsOptions options,
                    final RequestOptions requestOptions) {
        return sync.exchangeListFlinkDeploymentSavepoints(deploymentId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response ->
                                pageOfListFlinkDeploymentSavepoints(
                                        response, deploymentId, options, requestOptions));
    }

    private FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage
            pageOfListFlinkDeploymentSavepoints(
                    FlinkHfSavepointsPage response,
                    final UUID deploymentId,
                    final FlinkSavepointsListFlinkDeploymentSavepointsOptions options,
                    final RequestOptions requestOptions) {
        List<FlinkHfSavepointResponse> items =
                FlinkSavepoints.itemsOfListFlinkDeploymentSavepoints(response);
        Long next =
                FlinkSavepoints.nextOfListFlinkDeploymentSavepoints(
                        response, items, options.page().orElse(0L));
        return new FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                listFlinkDeploymentSavepoints(
                                        deploymentId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/savepoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param triggerFlinkHfSavepointRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfSavepointResponse> createFlinkDeploymentSavepoint(
            final UUID deploymentId,
            final TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest) {
        return createFlinkDeploymentSavepoint(
                deploymentId, triggerFlinkHfSavepointRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/savepoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param triggerFlinkHfSavepointRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfSavepointResponse> createFlinkDeploymentSavepoint(
            final UUID deploymentId,
            final TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateFlinkDeploymentSavepoint(
                        deploymentId, triggerFlinkHfSavepointRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/flink-savepoints/{savepoint_id}}.
     *
     * @param savepointId the {@code savepoint_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID savepointId) {
        return delete(savepointId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/flink-savepoints/{savepoint_id}}.
     *
     * @param savepointId the {@code savepoint_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID savepointId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(savepointId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/restore}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param restoreFlinkHfDeploymentRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfDeploymentResponse>> restoreFlinkDeployment(
                final UUID deploymentId,
                final RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest) {
            return restoreFlinkDeployment(
                    deploymentId, restoreFlinkHfDeploymentRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/restore}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param restoreFlinkHfDeploymentRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfDeploymentResponse>> restoreFlinkDeployment(
                final UUID deploymentId,
                final RestoreFlinkHfDeploymentRequest restoreFlinkHfDeploymentRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeRestoreFlinkDeployment(
                            deploymentId, restoreFlinkHfDeploymentRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage>>
                listFlinkDeploymentSavepoints(final UUID deploymentId) {
            return listFlinkDeploymentSavepoints(
                    deploymentId,
                    FlinkSavepointsListFlinkDeploymentSavepointsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage>>
                listFlinkDeploymentSavepoints(
                        final UUID deploymentId,
                        final FlinkSavepointsListFlinkDeploymentSavepointsOptions options) {
            return listFlinkDeploymentSavepoints(deploymentId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage>>
                listFlinkDeploymentSavepoints(
                        final UUID deploymentId, final RequestOptions requestOptions) {
            return listFlinkDeploymentSavepoints(
                    deploymentId,
                    FlinkSavepointsListFlinkDeploymentSavepointsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/savepoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FlinkSavepointsListFlinkDeploymentSavepointsAsyncPage>>
                listFlinkDeploymentSavepoints(
                        final UUID deploymentId,
                        final FlinkSavepointsListFlinkDeploymentSavepointsOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListFlinkDeploymentSavepoints(deploymentId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfListFlinkDeploymentSavepoints(
                                                    response.body(),
                                                    deploymentId,
                                                    options,
                                                    requestOptions)));
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/savepoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param triggerFlinkHfSavepointRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfSavepointResponse>>
                createFlinkDeploymentSavepoint(
                        final UUID deploymentId,
                        final TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest) {
            return createFlinkDeploymentSavepoint(
                    deploymentId, triggerFlinkHfSavepointRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/savepoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param triggerFlinkHfSavepointRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfSavepointResponse>>
                createFlinkDeploymentSavepoint(
                        final UUID deploymentId,
                        final TriggerFlinkHfSavepointRequest triggerFlinkHfSavepointRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeCreateFlinkDeploymentSavepoint(
                            deploymentId, triggerFlinkHfSavepointRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/flink-savepoints/{savepoint_id}}.
         *
         * @param savepointId the {@code savepoint_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final UUID savepointId) {
            return delete(savepointId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/flink-savepoints/{savepoint_id}}.
         *
         * @param savepointId the {@code savepoint_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID savepointId, final RequestOptions requestOptions) {
            return sync.exchangeDelete(savepointId, requestOptions).sendRawAsync();
        }
    }
}
