// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring.managed_postgresqls} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringManagedPostgresqlsAsync {
    private final MonitoringManagedPostgresqls sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringManagedPostgresqlsAsync(MonitoringManagedPostgresqls sync) {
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
     * Get historical logs for a managed PostgreSQL instance.
     *
     * <p>Sensitive-line parity with the live SSE path: non-editor members get the same <code>
     * is_sensitive_postgres_log</code> redaction the streaming endpoint applies.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID instanceId) {
        return listLogs(
                organizationId,
                instanceId,
                MonitoringManagedPostgresqlsListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a managed PostgreSQL instance.
     *
     * <p>Sensitive-line parity with the live SSE path: non-editor members get the same <code>
     * is_sensitive_postgres_log</code> redaction the streaming endpoint applies.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringManagedPostgresqlsListLogsOptions options) {
        return listLogs(organizationId, instanceId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a managed PostgreSQL instance.
     *
     * <p>Sensitive-line parity with the live SSE path: non-editor members get the same <code>
     * is_sensitive_postgres_log</code> redaction the streaming endpoint applies.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                instanceId,
                MonitoringManagedPostgresqlsListLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a managed PostgreSQL instance.
     *
     * <p>Sensitive-line parity with the live SSE path: non-editor members get the same <code>
     * is_sensitive_postgres_log</code> redaction the streaming endpoint applies.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringManagedPostgresqlsListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, instanceId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get metrics for a managed PostgreSQL instance.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final UUID instanceId) {
        return listMetrics(
                organizationId,
                instanceId,
                MonitoringManagedPostgresqlsListMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a managed PostgreSQL instance.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringManagedPostgresqlsListMetricsOptions options) {
        return listMetrics(organizationId, instanceId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a managed PostgreSQL instance.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return listMetrics(
                organizationId,
                instanceId,
                MonitoringManagedPostgresqlsListMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a managed PostgreSQL instance.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringManagedPostgresqlsListMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListMetrics(organizationId, instanceId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get historical logs for a managed PostgreSQL instance.
         *
         * <p>Sensitive-line parity with the live SSE path: non-editor members get the same <code>
         * is_sensitive_postgres_log</code> redaction the streaming endpoint applies.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final UUID instanceId) {
            return listLogs(
                    organizationId,
                    instanceId,
                    MonitoringManagedPostgresqlsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a managed PostgreSQL instance.
         *
         * <p>Sensitive-line parity with the live SSE path: non-editor members get the same <code>
         * is_sensitive_postgres_log</code> redaction the streaming endpoint applies.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringManagedPostgresqlsListLogsOptions options) {
            return listLogs(organizationId, instanceId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a managed PostgreSQL instance.
         *
         * <p>Sensitive-line parity with the live SSE path: non-editor members get the same <code>
         * is_sensitive_postgres_log</code> redaction the streaming endpoint applies.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    instanceId,
                    MonitoringManagedPostgresqlsListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a managed PostgreSQL instance.
         *
         * <p>Sensitive-line parity with the live SSE path: non-editor members get the same <code>
         * is_sensitive_postgres_log</code> redaction the streaming endpoint applies.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringManagedPostgresqlsListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, instanceId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a managed PostgreSQL instance.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId, final UUID instanceId) {
            return listMetrics(
                    organizationId,
                    instanceId,
                    MonitoringManagedPostgresqlsListMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a managed PostgreSQL instance.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringManagedPostgresqlsListMetricsOptions options) {
            return listMetrics(organizationId, instanceId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a managed PostgreSQL instance.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return listMetrics(
                    organizationId,
                    instanceId,
                    MonitoringManagedPostgresqlsListMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a managed PostgreSQL instance.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringManagedPostgresqlsListMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListMetrics(organizationId, instanceId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
