// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.ExecuteFlinkSqlStatementRequest;
import cloud.hyperfluid.models.ExecuteFlinkSqlStatementResponse;
import cloud.hyperfluid.models.FlinkSqlResultsResponse;
import cloud.hyperfluid.models.OpenFlinkSqlSessionResponse;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code flink_sql.sessions} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class FlinkSqlSessions {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public FlinkSqlSessions(HyperfluidHttpClient client) {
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
     * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/sessions}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body
     */
    public OpenFlinkSqlSessionResponse create(final UUID deploymentId) {
        return create(deploymentId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/sessions}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OpenFlinkSqlSessionResponse create(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return exchangeCreate(deploymentId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<OpenFlinkSqlSessionResponse> exchangeCreate(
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
                        .addPathSegments("sql/sessions")
                        .build();
        return client.call("POST", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "502",
                        "503")
                .options(requestOptions)
                .returning(OpenFlinkSqlSessionResponse.class);
    }

    /**
     * {@code DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     */
    public void close(final UUID deploymentId, final UUID sessionId) {
        close(deploymentId, sessionId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void close(
            final UUID deploymentId, final UUID sessionId, final RequestOptions requestOptions) {
        exchangeClose(deploymentId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeClose(
            final UUID deploymentId, final UUID sessionId, final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        Objects.requireNonNull(sessionId, "session_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .addPathSegments("sql/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET
     * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @return the response body
     */
    public FlinkSqlResultsResponse listOperationResults(
            final UUID deploymentId, final UUID sessionId, final UUID operationId) {
        return listOperationResults(
                deploymentId,
                sessionId,
                operationId,
                FlinkSqlSessionsListOperationResultsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public FlinkSqlResultsResponse listOperationResults(
            final UUID deploymentId,
            final UUID sessionId,
            final UUID operationId,
            final FlinkSqlSessionsListOperationResultsOptions options) {
        return listOperationResults(
                deploymentId, sessionId, operationId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkSqlResultsResponse listOperationResults(
            final UUID deploymentId,
            final UUID sessionId,
            final UUID operationId,
            final RequestOptions requestOptions) {
        return listOperationResults(
                deploymentId,
                sessionId,
                operationId,
                FlinkSqlSessionsListOperationResultsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public FlinkSqlResultsResponse listOperationResults(
            final UUID deploymentId,
            final UUID sessionId,
            final UUID operationId,
            final FlinkSqlSessionsListOperationResultsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListOperationResults(
                        deploymentId, sessionId, operationId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<FlinkSqlResultsResponse> exchangeListOperationResults(
            final UUID deploymentId,
            final UUID sessionId,
            final UUID operationId,
            final FlinkSqlSessionsListOperationResultsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(operationId, "operation_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .addPathSegments("sql/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("operations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "operation_id",
                                        Utils.encodePathParam(
                                                "operation_id", operationId, "simple", false)))
                        .addPathSegments("results");
        String value1 = options.token().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("token", value1);
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "422",
                        "502",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(FlinkSqlResultsResponse.class);
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param executeFlinkSqlStatementRequest the request body
     * @return the response body
     */
    public ExecuteFlinkSqlStatementResponse createStatement(
            final UUID deploymentId,
            final UUID sessionId,
            final ExecuteFlinkSqlStatementRequest executeFlinkSqlStatementRequest) {
        return createStatement(
                deploymentId, sessionId, executeFlinkSqlStatementRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param executeFlinkSqlStatementRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ExecuteFlinkSqlStatementResponse createStatement(
            final UUID deploymentId,
            final UUID sessionId,
            final ExecuteFlinkSqlStatementRequest executeFlinkSqlStatementRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateStatement(
                        deploymentId, sessionId, executeFlinkSqlStatementRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ExecuteFlinkSqlStatementResponse> exchangeCreateStatement(
            final UUID deploymentId,
            final UUID sessionId,
            final ExecuteFlinkSqlStatementRequest executeFlinkSqlStatementRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(deploymentId, "deployment_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(executeFlinkSqlStatementRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/flink-deployments")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "deployment_id",
                                        Utils.encodePathParam(
                                                "deployment_id", deploymentId, "simple", false)))
                        .addPathSegments("sql/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("statements")
                        .build();
        return client.call("POST", url)
                .json(executeFlinkSqlStatementRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "422",
                        "502",
                        "503")
                .options(requestOptions)
                .returning(ExecuteFlinkSqlStatementResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/sessions}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<OpenFlinkSqlSessionResponse> create(final UUID deploymentId) {
            return create(deploymentId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/sessions}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OpenFlinkSqlSessionResponse> create(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return FlinkSqlSessions.this.exchangeCreate(deploymentId, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> close(final UUID deploymentId, final UUID sessionId) {
            return close(deploymentId, sessionId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> close(
                final UUID deploymentId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return FlinkSqlSessions.this
                    .exchangeClose(deploymentId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<FlinkSqlResultsResponse> listOperationResults(
                final UUID deploymentId, final UUID sessionId, final UUID operationId) {
            return listOperationResults(
                    deploymentId,
                    sessionId,
                    operationId,
                    FlinkSqlSessionsListOperationResultsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<FlinkSqlResultsResponse> listOperationResults(
                final UUID deploymentId,
                final UUID sessionId,
                final UUID operationId,
                final FlinkSqlSessionsListOperationResultsOptions options) {
            return listOperationResults(
                    deploymentId, sessionId, operationId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkSqlResultsResponse> listOperationResults(
                final UUID deploymentId,
                final UUID sessionId,
                final UUID operationId,
                final RequestOptions requestOptions) {
            return listOperationResults(
                    deploymentId,
                    sessionId,
                    operationId,
                    FlinkSqlSessionsListOperationResultsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<FlinkSqlResultsResponse> listOperationResults(
                final UUID deploymentId,
                final UUID sessionId,
                final UUID operationId,
                final FlinkSqlSessionsListOperationResultsOptions options,
                final RequestOptions requestOptions) {
            return FlinkSqlSessions.this
                    .exchangeListOperationResults(
                            deploymentId, sessionId, operationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param executeFlinkSqlStatementRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<ExecuteFlinkSqlStatementResponse> createStatement(
                final UUID deploymentId,
                final UUID sessionId,
                final ExecuteFlinkSqlStatementRequest executeFlinkSqlStatementRequest) {
            return createStatement(
                    deploymentId,
                    sessionId,
                    executeFlinkSqlStatementRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param executeFlinkSqlStatementRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ExecuteFlinkSqlStatementResponse> createStatement(
                final UUID deploymentId,
                final UUID sessionId,
                final ExecuteFlinkSqlStatementRequest executeFlinkSqlStatementRequest,
                final RequestOptions requestOptions) {
            return FlinkSqlSessions.this
                    .exchangeCreateStatement(
                            deploymentId,
                            sessionId,
                            executeFlinkSqlStatementRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
