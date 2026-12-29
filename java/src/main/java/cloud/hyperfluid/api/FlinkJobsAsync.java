// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.FlinkCheckpointsResponse;
import cloud.hyperfluid.models.FlinkJobGraph;
import cloud.hyperfluid.models.FlinkJobResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code flink_jobs} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FlinkJobsAsync {
    private final FlinkJobs sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FlinkJobsAsync(FlinkJobs sync) {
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
     * {@code GET /api/v1/flink-deployments/{deployment_id}/job}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<FlinkJobResponse> retrieveFlinkDeploymentJob(final UUID deploymentId) {
        return retrieveFlinkDeploymentJob(deploymentId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/job}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FlinkJobResponse> retrieveFlinkDeploymentJob(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveFlinkDeploymentJob(deploymentId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/job/checkpoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<FlinkCheckpointsResponse> listFlinkDeploymentJobCheckpoints(
            final UUID deploymentId) {
        return listFlinkDeploymentJobCheckpoints(deploymentId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/job/checkpoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FlinkCheckpointsResponse> listFlinkDeploymentJobCheckpoints(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return sync.exchangeListFlinkDeploymentJobCheckpoints(deploymentId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/job/graph}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<FlinkJobGraph> retrieveFlinkDeploymentJobGraph(
            final UUID deploymentId) {
        return retrieveFlinkDeploymentJobGraph(deploymentId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/job/graph}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FlinkJobGraph> retrieveFlinkDeploymentJobGraph(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveFlinkDeploymentJobGraph(deploymentId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/job}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkJobResponse>> retrieveFlinkDeploymentJob(
                final UUID deploymentId) {
            return retrieveFlinkDeploymentJob(deploymentId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/job}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkJobResponse>> retrieveFlinkDeploymentJob(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveFlinkDeploymentJob(deploymentId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/job/checkpoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkCheckpointsResponse>>
                listFlinkDeploymentJobCheckpoints(final UUID deploymentId) {
            return listFlinkDeploymentJobCheckpoints(deploymentId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/job/checkpoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkCheckpointsResponse>>
                listFlinkDeploymentJobCheckpoints(
                        final UUID deploymentId, final RequestOptions requestOptions) {
            return sync.exchangeListFlinkDeploymentJobCheckpoints(deploymentId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/job/graph}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkJobGraph>> retrieveFlinkDeploymentJobGraph(
                final UUID deploymentId) {
            return retrieveFlinkDeploymentJobGraph(deploymentId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/job/graph}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkJobGraph>> retrieveFlinkDeploymentJobGraph(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveFlinkDeploymentJobGraph(deploymentId, requestOptions)
                    .sendRawAsync();
        }
    }
}
