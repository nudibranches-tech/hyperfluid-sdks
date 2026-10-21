// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.PipelineStats;
import cloud.hyperfluid.models.PipelinesStats;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code pipelines.stats} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class PipelinesStatsApiAsync {
    private final PipelinesStatsApi sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public PipelinesStatsApiAsync(PipelinesStatsApi sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PipelinesStats> getPipelinesStats(final UUID organizationId) {
        return getPipelinesStats(
                organizationId,
                PipelinesStatsApiGetPipelinesStatsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<PipelinesStats> getPipelinesStats(
            final UUID organizationId, final PipelinesStatsApiGetPipelinesStatsOptions options) {
        return getPipelinesStats(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PipelinesStats> getPipelinesStats(
            final UUID organizationId, final RequestOptions requestOptions) {
        return getPipelinesStats(
                organizationId, PipelinesStatsApiGetPipelinesStatsOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PipelinesStats> getPipelinesStats(
            final UUID organizationId,
            final PipelinesStatsApiGetPipelinesStatsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeGetPipelinesStats(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PipelineStats> getPipelineStats(
            final UUID organizationId, final UUID pipelineId) {
        return getPipelineStats(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PipelineStats> getPipelineStats(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return sync.exchangeGetPipelineStats(organizationId, pipelineId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelinesStats>> getPipelinesStats(
                final UUID organizationId) {
            return getPipelinesStats(
                    organizationId,
                    PipelinesStatsApiGetPipelinesStatsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelinesStats>> getPipelinesStats(
                final UUID organizationId,
                final PipelinesStatsApiGetPipelinesStatsOptions options) {
            return getPipelinesStats(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelinesStats>> getPipelinesStats(
                final UUID organizationId, final RequestOptions requestOptions) {
            return getPipelinesStats(
                    organizationId,
                    PipelinesStatsApiGetPipelinesStatsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelinesStats>> getPipelinesStats(
                final UUID organizationId,
                final PipelinesStatsApiGetPipelinesStatsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeGetPipelinesStats(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelineStats>> getPipelineStats(
                final UUID organizationId, final UUID pipelineId) {
            return getPipelineStats(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelineStats>> getPipelineStats(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return sync.exchangeGetPipelineStats(organizationId, pipelineId, requestOptions)
                    .sendRawAsync();
        }
    }
}
