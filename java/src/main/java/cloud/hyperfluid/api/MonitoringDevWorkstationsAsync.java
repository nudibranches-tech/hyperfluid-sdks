// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.DevWorkstationSetupReportResponse;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring.dev_workstations} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringDevWorkstationsAsync {
    private final MonitoringDevWorkstations sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringDevWorkstationsAsync(MonitoringDevWorkstations sync) {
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
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID workstationId) {
        return listLogs(
                organizationId,
                workstationId,
                MonitoringDevWorkstationsListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringDevWorkstationsListLogsOptions options) {
        return listLogs(organizationId, workstationId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                workstationId,
                MonitoringDevWorkstationsListLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringDevWorkstationsListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, workstationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get historical resource metrics for a dev workstation.
     *
     * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
     * endpoint: this serves the same PromQL-backed panel set as every other monitoring resource,
     * scoped to the workstation's single pod.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final UUID workstationId) {
        return listMetrics(
                organizationId,
                workstationId,
                MonitoringDevWorkstationsListMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical resource metrics for a dev workstation.
     *
     * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
     * endpoint: this serves the same PromQL-backed panel set as every other monitoring resource,
     * scoped to the workstation's single pod.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringDevWorkstationsListMetricsOptions options) {
        return listMetrics(organizationId, workstationId, options, RequestOptions.none());
    }

    /**
     * Get historical resource metrics for a dev workstation.
     *
     * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
     * endpoint: this serves the same PromQL-backed panel set as every other monitoring resource,
     * scoped to the workstation's single pod.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        return listMetrics(
                organizationId,
                workstationId,
                MonitoringDevWorkstationsListMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical resource metrics for a dev workstation.
     *
     * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
     * endpoint: this serves the same PromQL-backed panel set as every other monitoring resource,
     * scoped to the workstation's single pod.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringDevWorkstationsListMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListMetrics(organizationId, workstationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Report on the latest template-setup-script run of a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationSetupReportResponse> retrieveSetupReport(
            final UUID organizationId, final UUID workstationId) {
        return retrieveSetupReport(organizationId, workstationId, RequestOptions.none());
    }

    /**
     * Report on the latest template-setup-script run of a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationSetupReportResponse> retrieveSetupReport(
            final UUID organizationId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSetupReport(organizationId, workstationId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final UUID workstationId) {
            return listLogs(
                    organizationId,
                    workstationId,
                    MonitoringDevWorkstationsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringDevWorkstationsListLogsOptions options) {
            return listLogs(organizationId, workstationId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID workstationId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    workstationId,
                    MonitoringDevWorkstationsListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringDevWorkstationsListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, workstationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get historical resource metrics for a dev workstation.
         *
         * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
         * endpoint: this serves the same PromQL-backed panel set as every other monitoring
         * resource, scoped to the workstation's single pod.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId, final UUID workstationId) {
            return listMetrics(
                    organizationId,
                    workstationId,
                    MonitoringDevWorkstationsListMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical resource metrics for a dev workstation.
         *
         * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
         * endpoint: this serves the same PromQL-backed panel set as every other monitoring
         * resource, scoped to the workstation's single pod.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringDevWorkstationsListMetricsOptions options) {
            return listMetrics(organizationId, workstationId, options, RequestOptions.none());
        }

        /**
         * Get historical resource metrics for a dev workstation.
         *
         * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
         * endpoint: this serves the same PromQL-backed panel set as every other monitoring
         * resource, scoped to the workstation's single pod.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID workstationId,
                final RequestOptions requestOptions) {
            return listMetrics(
                    organizationId,
                    workstationId,
                    MonitoringDevWorkstationsListMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical resource metrics for a dev workstation.
         *
         * <p>Distinct from the owner-only live <code>/api/dev/workstations/{id}/metrics</code>
         * endpoint: this serves the same PromQL-backed panel set as every other monitoring
         * resource, scoped to the workstation's single pod.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringDevWorkstationsListMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListMetrics(organizationId, workstationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Report on the latest template-setup-script run of a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationSetupReportResponse>>
                retrieveSetupReport(final UUID organizationId, final UUID workstationId) {
            return retrieveSetupReport(organizationId, workstationId, RequestOptions.none());
        }

        /**
         * Report on the latest template-setup-script run of a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationSetupReportResponse>>
                retrieveSetupReport(
                        final UUID organizationId,
                        final UUID workstationId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSetupReport(organizationId, workstationId, requestOptions)
                    .sendRawAsync();
        }
    }
}
