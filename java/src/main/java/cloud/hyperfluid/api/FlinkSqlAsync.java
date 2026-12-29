// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DeployFlinkSqlJobRequest;
import cloud.hyperfluid.models.FlinkHfDeploymentResponse;
import cloud.hyperfluid.models.FlinkSqlCatalogsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code flink_sql} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FlinkSqlAsync {
    private final FlinkSql sync;
    private final WithRawResponse withRawResponse;

    private final FlinkSqlSessionsAsync sessions;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FlinkSqlAsync(FlinkSql sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.sessions = new FlinkSqlSessionsAsync(sync.sessions());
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
     * The {@code sessions} operations.
     *
     * @return the operations
     */
    public FlinkSqlSessionsAsync sessions() {
        return sessions;
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<FlinkSqlCatalogsResponse> listFlinkDeploymentSqlCatalogs(
            final UUID deploymentId) {
        return listFlinkDeploymentSqlCatalogs(deploymentId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FlinkSqlCatalogsResponse> listFlinkDeploymentSqlCatalogs(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return sync.exchangeListFlinkDeploymentSqlCatalogs(deploymentId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/deploy}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param deployFlinkSqlJobRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfDeploymentResponse> sqlDeployFlinkDeployment(
            final UUID deploymentId, final DeployFlinkSqlJobRequest deployFlinkSqlJobRequest) {
        return sqlDeployFlinkDeployment(
                deploymentId, deployFlinkSqlJobRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/deploy}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param deployFlinkSqlJobRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<FlinkHfDeploymentResponse> sqlDeployFlinkDeployment(
            final UUID deploymentId,
            final DeployFlinkSqlJobRequest deployFlinkSqlJobRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeSqlDeployFlinkDeployment(
                        deploymentId, deployFlinkSqlJobRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code sessions} operations.
         *
         * @return the operations
         */
        public FlinkSqlSessionsAsync.WithRawResponse sessions() {
            return FlinkSqlAsync.this.sessions.withRawResponse();
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkSqlCatalogsResponse>>
                listFlinkDeploymentSqlCatalogs(final UUID deploymentId) {
            return listFlinkDeploymentSqlCatalogs(deploymentId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkSqlCatalogsResponse>>
                listFlinkDeploymentSqlCatalogs(
                        final UUID deploymentId, final RequestOptions requestOptions) {
            return sync.exchangeListFlinkDeploymentSqlCatalogs(deploymentId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/deploy}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param deployFlinkSqlJobRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfDeploymentResponse>> sqlDeployFlinkDeployment(
                final UUID deploymentId, final DeployFlinkSqlJobRequest deployFlinkSqlJobRequest) {
            return sqlDeployFlinkDeployment(
                    deploymentId, deployFlinkSqlJobRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/deploy}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param deployFlinkSqlJobRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkHfDeploymentResponse>> sqlDeployFlinkDeployment(
                final UUID deploymentId,
                final DeployFlinkSqlJobRequest deployFlinkSqlJobRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeSqlDeployFlinkDeployment(
                            deploymentId, deployFlinkSqlJobRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
