// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.ContainerAppVolumesResponse;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring.container_apps} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringContainerAppsAsync {
    private final MonitoringContainerApps sync;
    private final WithRawResponse withRawResponse;

    private final MonitoringContainerAppsCustomMetricsAsync customMetrics;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringContainerAppsAsync(MonitoringContainerApps sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.customMetrics = new MonitoringContainerAppsCustomMetricsAsync(sync.customMetrics());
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
     * The {@code custom_metrics} operations.
     *
     * @return the operations
     */
    public MonitoringContainerAppsCustomMetricsAsync customMetrics() {
        return customMetrics;
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID appId) {
        return listLogs(
                organizationId,
                appId,
                MonitoringContainerAppsListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsListLogsOptions options) {
        return listLogs(organizationId, appId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                appId,
                MonitoringContainerAppsListLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, appId, options, requestOptions).sendAsync();
    }

    /**
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final UUID appId) {
        return listMetrics(
                organizationId,
                appId,
                MonitoringContainerAppsListMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsListMetricsOptions options) {
        return listMetrics(organizationId, appId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return listMetrics(
                organizationId,
                appId,
                MonitoringContainerAppsListMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID appId,
            final MonitoringContainerAppsListMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListMetrics(organizationId, appId, options, requestOptions).sendAsync();
    }

    /**
     * Current fill of each persistent volume of a container app, from the kubelet's volume stats —
     * the "how full is my disk" figure the Environment tab shows beside every <code>
     * spec.persistence</code> entry.
     *
     * <p>Claims are addressed by their exact name (<code>&lt;app&gt;-&lt;volume&gt;</code>, the
     * operator's naming, shared through <code>hf_lib_domain_caas::persistence</code>) rather than
     * by a label join, so an app whose slug is a prefix of another's never picks up the neighbour's
     * volume. A volume without a recent sample — the kubelet only reports a claim while a pod has
     * it mounted, so a stopped app goes quiet — comes back with <code>null</code> figures; a
     * metrics-store failure is a 5xx, never a row of nulls.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppVolumesResponse> listVolumes(
            final UUID organizationId, final UUID appId) {
        return listVolumes(organizationId, appId, RequestOptions.none());
    }

    /**
     * Current fill of each persistent volume of a container app, from the kubelet's volume stats —
     * the "how full is my disk" figure the Environment tab shows beside every <code>
     * spec.persistence</code> entry.
     *
     * <p>Claims are addressed by their exact name (<code>&lt;app&gt;-&lt;volume&gt;</code>, the
     * operator's naming, shared through <code>hf_lib_domain_caas::persistence</code>) rather than
     * by a label join, so an app whose slug is a prefix of another's never picks up the neighbour's
     * volume. A volume without a recent sample — the kubelet only reports a claim while a pod has
     * it mounted, so a stopped app goes quiet — comes back with <code>null</code> figures; a
     * metrics-store failure is a 5xx, never a row of nulls.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppVolumesResponse> listVolumes(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return sync.exchangeListVolumes(organizationId, appId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code custom_metrics} operations.
         *
         * @return the operations
         */
        public MonitoringContainerAppsCustomMetricsAsync.WithRawResponse customMetrics() {
            return MonitoringContainerAppsAsync.this.customMetrics.withRawResponse();
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final UUID appId) {
            return listLogs(
                    organizationId,
                    appId,
                    MonitoringContainerAppsListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID appId,
                final MonitoringContainerAppsListLogsOptions options) {
            return listLogs(organizationId, appId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    appId,
                    MonitoringContainerAppsListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID appId,
                final MonitoringContainerAppsListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, appId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId, final UUID appId) {
            return listMetrics(
                    organizationId,
                    appId,
                    MonitoringContainerAppsListMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID appId,
                final MonitoringContainerAppsListMetricsOptions options) {
            return listMetrics(organizationId, appId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return listMetrics(
                    organizationId,
                    appId,
                    MonitoringContainerAppsListMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID appId,
                final MonitoringContainerAppsListMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListMetrics(organizationId, appId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Current fill of each persistent volume of a container app, from the kubelet's volume
         * stats — the "how full is my disk" figure the Environment tab shows beside every <code>
         * spec.persistence</code> entry.
         *
         * <p>Claims are addressed by their exact name (<code>&lt;app&gt;-&lt;volume&gt;</code>, the
         * operator's naming, shared through <code>hf_lib_domain_caas::persistence</code>) rather
         * than by a label join, so an app whose slug is a prefix of another's never picks up the
         * neighbour's volume. A volume without a recent sample — the kubelet only reports a claim
         * while a pod has it mounted, so a stopped app goes quiet — comes back with <code>null
         * </code> figures; a metrics-store failure is a 5xx, never a row of nulls.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppVolumesResponse>> listVolumes(
                final UUID organizationId, final UUID appId) {
            return listVolumes(organizationId, appId, RequestOptions.none());
        }

        /**
         * Current fill of each persistent volume of a container app, from the kubelet's volume
         * stats — the "how full is my disk" figure the Environment tab shows beside every <code>
         * spec.persistence</code> entry.
         *
         * <p>Claims are addressed by their exact name (<code>&lt;app&gt;-&lt;volume&gt;</code>, the
         * operator's naming, shared through <code>hf_lib_domain_caas::persistence</code>) rather
         * than by a label join, so an app whose slug is a prefix of another's never picks up the
         * neighbour's volume. A volume without a recent sample — the kubelet only reports a claim
         * while a pod has it mounted, so a stopped app goes quiet — comes back with <code>null
         * </code> figures; a metrics-store failure is a 5xx, never a row of nulls.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppVolumesResponse>> listVolumes(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return sync.exchangeListVolumes(organizationId, appId, requestOptions).sendRawAsync();
        }
    }
}
