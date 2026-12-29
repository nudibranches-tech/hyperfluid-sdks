// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.FlinkArtifactResponse;
import cloud.hyperfluid.models.FlinkArtifactsPage;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code flink_artifacts} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FlinkArtifactsAsync {
    private final FlinkArtifacts sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FlinkArtifactsAsync(FlinkArtifacts sync) {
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
     * {@code DELETE /api/v1/flink-artifacts/{artifact_id}}.
     *
     * @param artifactId the {@code artifact_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID artifactId) {
        return delete(artifactId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/flink-artifacts/{artifact_id}}.
     *
     * @param artifactId the {@code artifact_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID artifactId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(artifactId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<FlinkArtifactsListAsyncPage> list(
            final UUID orgId, final UUID harborId) {
        return list(orgId, harborId, FlinkArtifactsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<FlinkArtifactsListAsyncPage> list(
            final UUID orgId, final UUID harborId, final FlinkArtifactsListOptions options) {
        return list(orgId, harborId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<FlinkArtifactsListAsyncPage> list(
            final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
        return list(orgId, harborId, FlinkArtifactsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<FlinkArtifactsListAsyncPage> list(
            final UUID orgId,
            final UUID harborId,
            final FlinkArtifactsListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(orgId, harborId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, orgId, harborId, options, requestOptions));
    }

    private FlinkArtifactsListAsyncPage pageOfList(
            FlinkArtifactsPage response,
            final UUID orgId,
            final UUID harborId,
            final FlinkArtifactsListOptions options,
            final RequestOptions requestOptions) {
        List<FlinkArtifactResponse> items = FlinkArtifacts.itemsOfList(response);
        Long next = FlinkArtifacts.nextOfList(response, items, options.page().orElse(0L));
        return new FlinkArtifactsListAsyncPage(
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
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param body the request body
     * @return the response body, once received
     */
    public CompletableFuture<FlinkArtifactResponse> upload(
            final UUID orgId, final UUID harborId, final FlinkArtifacts.UploadBody body) {
        return upload(orgId, harborId, body, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
     *
     * @param orgId the {@code org_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param body the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FlinkArtifactResponse> upload(
            final UUID orgId,
            final UUID harborId,
            final FlinkArtifacts.UploadBody body,
            final RequestOptions requestOptions) {
        return sync.exchangeUpload(orgId, harborId, body, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code DELETE /api/v1/flink-artifacts/{artifact_id}}.
         *
         * @param artifactId the {@code artifact_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final UUID artifactId) {
            return delete(artifactId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/flink-artifacts/{artifact_id}}.
         *
         * @param artifactId the {@code artifact_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID artifactId, final RequestOptions requestOptions) {
            return sync.exchangeDelete(artifactId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FlinkArtifactsListAsyncPage>> list(
                final UUID orgId, final UUID harborId) {
            return list(orgId, harborId, FlinkArtifactsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FlinkArtifactsListAsyncPage>> list(
                final UUID orgId, final UUID harborId, final FlinkArtifactsListOptions options) {
            return list(orgId, harborId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FlinkArtifactsListAsyncPage>> list(
                final UUID orgId, final UUID harborId, final RequestOptions requestOptions) {
            return list(orgId, harborId, FlinkArtifactsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<FlinkArtifactsListAsyncPage>> list(
                final UUID orgId,
                final UUID harborId,
                final FlinkArtifactsListOptions options,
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
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param body the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkArtifactResponse>> upload(
                final UUID orgId, final UUID harborId, final FlinkArtifacts.UploadBody body) {
            return upload(orgId, harborId, body, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/flink-artifacts}.
         *
         * @param orgId the {@code org_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param body the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkArtifactResponse>> upload(
                final UUID orgId,
                final UUID harborId,
                final FlinkArtifacts.UploadBody body,
                final RequestOptions requestOptions) {
            return sync.exchangeUpload(orgId, harborId, body, requestOptions).sendRawAsync();
        }
    }
}
