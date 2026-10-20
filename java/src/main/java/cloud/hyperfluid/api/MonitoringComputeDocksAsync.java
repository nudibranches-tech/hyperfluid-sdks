// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring.compute_docks} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringComputeDocksAsync {
    private final MonitoringComputeDocks sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringComputeDocksAsync(MonitoringComputeDocks sync) {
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
     * Get historical logs for a Compute Dock (all its pods in the org namespace).
     *
     * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the harbor's
     * workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID computeDockId) {
        return listLogs(
                organizationId,
                computeDockId,
                MonitoringComputeDocksListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a Compute Dock (all its pods in the org namespace).
     *
     * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the harbor's
     * workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringComputeDocksListLogsOptions options) {
        return listLogs(organizationId, computeDockId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a Compute Dock (all its pods in the org namespace).
     *
     * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the harbor's
     * workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID computeDockId,
            final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                computeDockId,
                MonitoringComputeDocksListLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a Compute Dock (all its pods in the org namespace).
     *
     * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the harbor's
     * workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringComputeDocksListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, computeDockId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get historical resource metrics for a Compute Dock.
     *
     * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
     * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the PromQL
     * panels join series against that label in the org namespace.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final UUID computeDockId) {
        return listMetrics(
                organizationId,
                computeDockId,
                MonitoringComputeDocksListMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical resource metrics for a Compute Dock.
     *
     * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
     * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the PromQL
     * panels join series against that label in the org namespace.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringComputeDocksListMetricsOptions options) {
        return listMetrics(organizationId, computeDockId, options, RequestOptions.none());
    }

    /**
     * Get historical resource metrics for a Compute Dock.
     *
     * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
     * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the PromQL
     * panels join series against that label in the org namespace.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID computeDockId,
            final RequestOptions requestOptions) {
        return listMetrics(
                organizationId,
                computeDockId,
                MonitoringComputeDocksListMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical resource metrics for a Compute Dock.
     *
     * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
     * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the PromQL
     * panels join series against that label in the org namespace.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringComputeDocksListMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListMetrics(organizationId, computeDockId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get historical logs for a Compute Dock (all its pods in the org namespace).
         *
         * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the
         * harbor's workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock
         * </code> pod label.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final UUID computeDockId) {
            return listLogs(
                    organizationId,
                    computeDockId,
                    MonitoringComputeDocksListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a Compute Dock (all its pods in the org namespace).
         *
         * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the
         * harbor's workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock
         * </code> pod label.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringComputeDocksListLogsOptions options) {
            return listLogs(organizationId, computeDockId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a Compute Dock (all its pods in the org namespace).
         *
         * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the
         * harbor's workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock
         * </code> pod label.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID computeDockId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    computeDockId,
                    MonitoringComputeDocksListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a Compute Dock (all its pods in the org namespace).
         *
         * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the
         * harbor's workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock
         * </code> pod label.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringComputeDocksListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, computeDockId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get historical resource metrics for a Compute Dock.
         *
         * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
         * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the
         * PromQL panels join series against that label in the org namespace.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId, final UUID computeDockId) {
            return listMetrics(
                    organizationId,
                    computeDockId,
                    MonitoringComputeDocksListMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical resource metrics for a Compute Dock.
         *
         * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
         * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the
         * PromQL panels join series against that label in the org namespace.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringComputeDocksListMetricsOptions options) {
            return listMetrics(organizationId, computeDockId, options, RequestOptions.none());
        }

        /**
         * Get historical resource metrics for a Compute Dock.
         *
         * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
         * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the
         * PromQL panels join series against that label in the org namespace.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID computeDockId,
                final RequestOptions requestOptions) {
            return listMetrics(
                    organizationId,
                    computeDockId,
                    MonitoringComputeDocksListMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical resource metrics for a Compute Dock.
         *
         * <p>A dock spans many pods (login, REST API, slurmctld, worker <code>slurmd</code>), all
         * stamped with the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label; the
         * PromQL panels join series against that label in the org namespace.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param computeDockId the {@code compute_dock_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringComputeDocksListMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListMetrics(organizationId, computeDockId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
