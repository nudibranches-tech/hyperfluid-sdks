// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.FlinkCheckpointsResponse;
import cloud.hyperfluid.models.FlinkJobGraph;
import cloud.hyperfluid.models.FlinkJobResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code flink_jobs} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class FlinkJobs {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FlinkJobs(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/flink-deployments/{deployment_id}/job}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body
     */
    public FlinkJobResponse retrieveFlinkDeploymentJob(final UUID deploymentId) {
        return retrieveFlinkDeploymentJob(deploymentId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/job}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkJobResponse retrieveFlinkDeploymentJob(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return exchangeRetrieveFlinkDeploymentJob(deploymentId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<FlinkJobResponse> exchangeRetrieveFlinkDeploymentJob(
            final UUID deploymentId, final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .addPathSegments("job")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502", "503")
                .options(requestOptions)
                .returning(FlinkJobResponse.class);
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/job/checkpoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body
     */
    public FlinkCheckpointsResponse listFlinkDeploymentJobCheckpoints(final UUID deploymentId) {
        return listFlinkDeploymentJobCheckpoints(deploymentId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/job/checkpoints}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkCheckpointsResponse listFlinkDeploymentJobCheckpoints(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return exchangeListFlinkDeploymentJobCheckpoints(deploymentId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<FlinkCheckpointsResponse>
            exchangeListFlinkDeploymentJobCheckpoints(
                    final UUID deploymentId, final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .addPathSegments("job/checkpoints")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502", "503")
                .options(requestOptions)
                .returning(FlinkCheckpointsResponse.class);
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/job/graph}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body
     */
    public FlinkJobGraph retrieveFlinkDeploymentJobGraph(final UUID deploymentId) {
        return retrieveFlinkDeploymentJobGraph(deploymentId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/job/graph}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkJobGraph retrieveFlinkDeploymentJobGraph(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return exchangeRetrieveFlinkDeploymentJobGraph(deploymentId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<FlinkJobGraph> exchangeRetrieveFlinkDeploymentJobGraph(
            final UUID deploymentId, final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .addPathSegments("job/graph")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502", "503")
                .options(requestOptions)
                .returning(FlinkJobGraph.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/job}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<FlinkJobResponse> retrieveFlinkDeploymentJob(final UUID deploymentId) {
            return retrieveFlinkDeploymentJob(deploymentId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/job}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkJobResponse> retrieveFlinkDeploymentJob(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return FlinkJobs.this
                    .exchangeRetrieveFlinkDeploymentJob(deploymentId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/job/checkpoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<FlinkCheckpointsResponse> listFlinkDeploymentJobCheckpoints(
                final UUID deploymentId) {
            return listFlinkDeploymentJobCheckpoints(deploymentId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/job/checkpoints}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkCheckpointsResponse> listFlinkDeploymentJobCheckpoints(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return FlinkJobs.this
                    .exchangeListFlinkDeploymentJobCheckpoints(deploymentId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/job/graph}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<FlinkJobGraph> retrieveFlinkDeploymentJobGraph(final UUID deploymentId) {
            return retrieveFlinkDeploymentJobGraph(deploymentId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/job/graph}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkJobGraph> retrieveFlinkDeploymentJobGraph(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return FlinkJobs.this
                    .exchangeRetrieveFlinkDeploymentJobGraph(deploymentId, requestOptions)
                    .sendRaw();
        }
    }
}
