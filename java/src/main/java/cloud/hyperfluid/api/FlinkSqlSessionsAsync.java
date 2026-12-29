// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ExecuteFlinkSqlStatementRequest;
import cloud.hyperfluid.models.ExecuteFlinkSqlStatementResponse;
import cloud.hyperfluid.models.FlinkSqlResultsResponse;
import cloud.hyperfluid.models.OpenFlinkSqlSessionResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code flink_sql.sessions} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class FlinkSqlSessionsAsync {
    private final FlinkSqlSessions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public FlinkSqlSessionsAsync(FlinkSqlSessions sync) {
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
     * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/sessions}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<OpenFlinkSqlSessionResponse> create(final UUID deploymentId) {
        return create(deploymentId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/sessions}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<OpenFlinkSqlSessionResponse> create(
            final UUID deploymentId, final RequestOptions requestOptions) {
        return sync.exchangeCreate(deploymentId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> close(final UUID deploymentId, final UUID sessionId) {
        return close(deploymentId, sessionId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> close(
            final UUID deploymentId, final UUID sessionId, final RequestOptions requestOptions) {
        return sync.exchangeClose(deploymentId, sessionId, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param operationId the {@code operation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<FlinkSqlResultsResponse> listOperationResults(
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
     * @return the response body, once received
     */
    public CompletableFuture<FlinkSqlResultsResponse> listOperationResults(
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
     * @return the response body, once received
     */
    public CompletableFuture<FlinkSqlResultsResponse> listOperationResults(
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
     * @return the response body, once received
     */
    public CompletableFuture<FlinkSqlResultsResponse> listOperationResults(
            final UUID deploymentId,
            final UUID sessionId,
            final UUID operationId,
            final FlinkSqlSessionsListOperationResultsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListOperationResults(
                        deploymentId, sessionId, operationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements}.
     *
     * @param deploymentId the {@code deployment_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param executeFlinkSqlStatementRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<ExecuteFlinkSqlStatementResponse> createStatement(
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
     * @return the response body, once received
     */
    public CompletableFuture<ExecuteFlinkSqlStatementResponse> createStatement(
            final UUID deploymentId,
            final UUID sessionId,
            final ExecuteFlinkSqlStatementRequest executeFlinkSqlStatementRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateStatement(
                        deploymentId, sessionId, executeFlinkSqlStatementRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/sessions}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OpenFlinkSqlSessionResponse>> create(
                final UUID deploymentId) {
            return create(deploymentId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/flink-deployments/{deployment_id}/sql/sessions}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OpenFlinkSqlSessionResponse>> create(
                final UUID deploymentId, final RequestOptions requestOptions) {
            return sync.exchangeCreate(deploymentId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> close(
                final UUID deploymentId, final UUID sessionId) {
            return close(deploymentId, sessionId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> close(
                final UUID deploymentId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeClose(deploymentId, sessionId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/operations/{operation_id}/results}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param operationId the {@code operation_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkSqlResultsResponse>> listOperationResults(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkSqlResultsResponse>> listOperationResults(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkSqlResultsResponse>> listOperationResults(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<FlinkSqlResultsResponse>> listOperationResults(
                final UUID deploymentId,
                final UUID sessionId,
                final UUID operationId,
                final FlinkSqlSessionsListOperationResultsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListOperationResults(
                            deploymentId, sessionId, operationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/flink-deployments/{deployment_id}/sql/sessions/{session_id}/statements}.
         *
         * @param deploymentId the {@code deployment_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param executeFlinkSqlStatementRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ExecuteFlinkSqlStatementResponse>> createStatement(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ExecuteFlinkSqlStatementResponse>> createStatement(
                final UUID deploymentId,
                final UUID sessionId,
                final ExecuteFlinkSqlStatementRequest executeFlinkSqlStatementRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateStatement(
                            deploymentId,
                            sessionId,
                            executeFlinkSqlStatementRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
