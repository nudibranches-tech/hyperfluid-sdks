// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.DeployFlinkSqlJobRequest;
import cloud.hyperfluid.models.FlinkHfDeploymentResponse;
import cloud.hyperfluid.models.FlinkSqlCatalogsResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code flink_sql} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class FlinkSql {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final FlinkSqlSessions sessions;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FlinkSql(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.sessions = new FlinkSqlSessions(client);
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
    public FlinkSqlSessions sessions() {
        return sessions;
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body
     */
    public FlinkSqlCatalogsResponse listFlinkDeploymentSqlCatalogs(final UUID deploymentId) {
        return listFlinkDeploymentSqlCatalogs(deploymentId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkSqlCatalogsResponse listFlinkDeploymentSqlCatalogs(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return exchangeListFlinkDeploymentSqlCatalogs(deploymentId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<FlinkSqlCatalogsResponse> exchangeListFlinkDeploymentSqlCatalogs(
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
                        .addPathSegments("sql/catalogs")
                        .build();
        return client.call("GET", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "502",
                        "503")
                .options(requestOptions)
                .returning(FlinkSqlCatalogsResponse.class);
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/deploy}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param deployFlinkSqlJobRequest the request body
     * @return the response body
     */
    public FlinkHfDeploymentResponse sqlDeployFlinkDeployment(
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
     * @return the response body
     */
    public FlinkHfDeploymentResponse sqlDeployFlinkDeployment(
            final UUID deploymentId,
            final DeployFlinkSqlJobRequest deployFlinkSqlJobRequest,
            final RequestOptions requestOptions) {
        return exchangeSqlDeployFlinkDeployment(
                        deploymentId, deployFlinkSqlJobRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<FlinkHfDeploymentResponse> exchangeSqlDeployFlinkDeployment(
            final UUID deploymentId,
            final DeployFlinkSqlJobRequest deployFlinkSqlJobRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        Objects.requireNonNull(deployFlinkSqlJobRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .addPathSegments("sql/deploy")
                        .build();
        return client.call("POST", url)
                .json(deployFlinkSqlJobRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "502",
                        "503")
                .options(requestOptions)
                .returning(FlinkHfDeploymentResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code sessions} operations.
         *
         * @return the operations
         */
        public FlinkSqlSessions.WithRawResponse sessions() {
            return FlinkSql.this.sessions.withRawResponse();
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<FlinkSqlCatalogsResponse> listFlinkDeploymentSqlCatalogs(
                final UUID deploymentId) {
            return listFlinkDeploymentSqlCatalogs(deploymentId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/flink-deployments/{deployment_id}/sql/catalogs}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkSqlCatalogsResponse> listFlinkDeploymentSqlCatalogs(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return FlinkSql.this
                    .exchangeListFlinkDeploymentSqlCatalogs(deploymentId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/deploy}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param deployFlinkSqlJobRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfDeploymentResponse> sqlDeployFlinkDeployment(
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
         * @return the status, headers and body
         */
        public ApiResponse<FlinkHfDeploymentResponse> sqlDeployFlinkDeployment(
                final UUID deploymentId,
                final DeployFlinkSqlJobRequest deployFlinkSqlJobRequest,
                final RequestOptions requestOptions) {
            return FlinkSql.this
                    .exchangeSqlDeployFlinkDeployment(
                            deploymentId, deployFlinkSqlJobRequest, requestOptions)
                    .sendRaw();
        }
    }
}
