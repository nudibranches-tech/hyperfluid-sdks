// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateFlinkHfDeploymentRequest;
import cloud.hyperfluid.models.FlinkDeploymentActionRequest;
import cloud.hyperfluid.models.FlinkHfDeploymentResponse;
import cloud.hyperfluid.models.FlinkHfDeploymentsPage;
import cloud.hyperfluid.models.UpdateFlinkHfDeploymentRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code flink_deployments} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FlinkDeploymentsAsync {
    private final FlinkDeployments sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FlinkDeploymentsAsync(FlinkDeployments sync) {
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
     * {@code GET /api/v1/flink-deployments/{deployment_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfDeploymentResponse> retrieve(final UUID deploymentId) {
        return retrieve(deploymentId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfDeploymentResponse> retrieve(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(deploymentId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/flink-deployments/{deployment_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID deploymentId) {
        return delete(deploymentId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/flink-deployments/{deployment_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(deploymentId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/flink-deployments/{deployment_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param updateFlinkHfDeploymentRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfDeploymentResponse> update(
            final UUID deploymentId,
            final UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest) {
        return update(deploymentId, updateFlinkHfDeploymentRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/flink-deployments/{deployment_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param updateFlinkHfDeploymentRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfDeploymentResponse> update(
            final UUID deploymentId,
            final UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(deploymentId, updateFlinkHfDeploymentRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/actions}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param flinkDeploymentActionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfDeploymentResponse> createAction(
            final UUID deploymentId,
            final FlinkDeploymentActionRequest flinkDeploymentActionRequest) {
        return createAction(deploymentId, flinkDeploymentActionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/actions}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param flinkDeploymentActionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfDeploymentResponse> createAction(
            final UUID deploymentId,
            final FlinkDeploymentActionRequest flinkDeploymentActionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateAction(deploymentId, flinkDeploymentActionRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<FlinkDeploymentsListAsyncPage> list(
            final UUID orgId, final UUID harborId) {
        return list(orgId, harborId, FlinkDeploymentsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<FlinkDeploymentsListAsyncPage> list(
            final UUID orgId, final UUID harborId, final FlinkDeploymentsListOptions options) {
        return list(orgId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<FlinkDeploymentsListAsyncPage> list(
            final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
        return list(orgId, harborId, FlinkDeploymentsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<FlinkDeploymentsListAsyncPage> list(
            final UUID orgId,
            final UUID harborId,
            final FlinkDeploymentsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(orgId, harborId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, orgId, harborId, options, requestOptions));
    }

    private FlinkDeploymentsListAsyncPage pageOfList(
            FlinkHfDeploymentsPage response,
            final UUID orgId,
            final UUID harborId,
            final FlinkDeploymentsListOptions options,
            final RequestOptions requestOptions) {
        List<FlinkHfDeploymentResponse> items = FlinkDeployments.itemsOfList(response);
        Long next = FlinkDeployments.nextOfList(response, items, options.page().orElse(0L));
        return new FlinkDeploymentsListAsyncPage(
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
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createFlinkHfDeploymentRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfDeploymentResponse> create(
            final UUID orgId,
            final UUID harborId,
            final CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest) {
        return create(orgId, harborId, createFlinkHfDeploymentRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createFlinkHfDeploymentRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfDeploymentResponse> create(
            final UUID orgId,
            final UUID harborId,
            final CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(orgId, harborId, createFlinkHfDeploymentRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfDeploymentResponse>> retrieve(
                final UUID deploymentId) {
            return retrieve(deploymentId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfDeploymentResponse>> retrieve(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(deploymentId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/flink-deployments/{deployment_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final UUID deploymentId) {
            return delete(deploymentId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/flink-deployments/{deployment_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return sync.exchangeDelete(deploymentId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/flink-deployments/{deployment_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param updateFlinkHfDeploymentRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfDeploymentResponse>> update(
                final UUID deploymentId,
                final UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest) {
            return update(deploymentId, updateFlinkHfDeploymentRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/flink-deployments/{deployment_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param updateFlinkHfDeploymentRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfDeploymentResponse>> update(
                final UUID deploymentId,
                final UpdateFlinkHfDeploymentRequest updateFlinkHfDeploymentRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(deploymentId, updateFlinkHfDeploymentRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/actions}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param flinkDeploymentActionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfDeploymentResponse>> createAction(
                final UUID deploymentId,
                final FlinkDeploymentActionRequest flinkDeploymentActionRequest) {
            return createAction(deploymentId, flinkDeploymentActionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/actions}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param flinkDeploymentActionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfDeploymentResponse>> createAction(
                final UUID deploymentId,
                final FlinkDeploymentActionRequest flinkDeploymentActionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateAction(
                            deploymentId, flinkDeploymentActionRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FlinkDeploymentsListAsyncPage>> list(
                final UUID orgId, final UUID harborId) {
            return list(orgId, harborId, FlinkDeploymentsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FlinkDeploymentsListAsyncPage>> list(
                final UUID orgId, final UUID harborId, final FlinkDeploymentsListOptions options) {
            return list(orgId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FlinkDeploymentsListAsyncPage>> list(
                final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
            return list(orgId, harborId, FlinkDeploymentsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FlinkDeploymentsListAsyncPage>> list(
                final UUID orgId,
                final UUID harborId,
                final FlinkDeploymentsListOptions options,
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
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createFlinkHfDeploymentRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfDeploymentResponse>> create(
                final UUID orgId,
                final UUID harborId,
                final CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest) {
            return create(orgId, harborId, createFlinkHfDeploymentRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-deployments}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createFlinkHfDeploymentRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfDeploymentResponse>> create(
                final UUID orgId,
                final UUID harborId,
                final CreateFlinkHfDeploymentRequest createFlinkHfDeploymentRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            orgId, harborId, createFlinkHfDeploymentRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
