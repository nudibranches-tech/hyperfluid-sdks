// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring.data_docks} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringDataDocksAsync {
    private final MonitoringDataDocks sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringDataDocksAsync(MonitoringDataDocks sync) {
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
     * Get historical logs for a Trino data dock (its whole dedicated namespace).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID dataDockId) {
        return listLogs(
                organizationId,
                dataDockId,
                MonitoringDataDocksListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a Trino data dock (its whole dedicated namespace).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID dataDockId,
            final MonitoringDataDocksListLogsOptions options) {
        return listLogs(organizationId, dataDockId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a Trino data dock (its whole dedicated namespace).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID dataDockId, final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                dataDockId,
                MonitoringDataDocksListLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a Trino data dock (its whole dedicated namespace).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID dataDockId,
            final MonitoringDataDocksListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, dataDockId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get metrics for a Trino data dock.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final UUID dataDockId) {
        return listMetrics(
                organizationId,
                dataDockId,
                MonitoringDataDocksListMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a Trino data dock.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID dataDockId,
            final MonitoringDataDocksListMetricsOptions options) {
        return listMetrics(organizationId, dataDockId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a Trino data dock.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final UUID dataDockId, final RequestOptions requestOptions) {
        return listMetrics(
                organizationId,
                dataDockId,
                MonitoringDataDocksListMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a Trino data dock.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID dataDockId,
            final MonitoringDataDocksListMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListMetrics(organizationId, dataDockId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get historical logs for a Trino data dock (its whole dedicated namespace).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final UUID dataDockId) {
            return listLogs(
                    organizationId,
                    dataDockId,
                    MonitoringDataDocksListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a Trino data dock (its whole dedicated namespace).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID dataDockId,
                final MonitoringDataDocksListLogsOptions options) {
            return listLogs(organizationId, dataDockId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a Trino data dock (its whole dedicated namespace).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID dataDockId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    dataDockId,
                    MonitoringDataDocksListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a Trino data dock (its whole dedicated namespace).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID dataDockId,
                final MonitoringDataDocksListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, dataDockId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a Trino data dock.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId, final UUID dataDockId) {
            return listMetrics(
                    organizationId,
                    dataDockId,
                    MonitoringDataDocksListMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a Trino data dock.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID dataDockId,
                final MonitoringDataDocksListMetricsOptions options) {
            return listMetrics(organizationId, dataDockId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a Trino data dock.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID dataDockId,
                final RequestOptions requestOptions) {
            return listMetrics(
                    organizationId,
                    dataDockId,
                    MonitoringDataDocksListMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a Trino data dock.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID dataDockId,
                final MonitoringDataDocksListMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListMetrics(organizationId, dataDockId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
