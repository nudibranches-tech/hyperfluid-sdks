// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.GithubRunnerPoolEgressFlowsResponse;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring.harbors.github_runners} operations, without blocking: each method returns a
 * {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringHarborsGithubRunnersAsync {
    private final MonitoringHarborsGithubRunners sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringHarborsGithubRunnersAsync(MonitoringHarborsGithubRunners sync) {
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
     * Get aggregated egress flows for one CI Farm runner pool.
     *
     * <p>A <code>dropped</code> row is a destination the pool's egress policy refuses: the job
     * waits for its connection timeout instead of failing at once. Add the row's <code>fqdn</code>
     * to the pool's <code>extra_egress_fqdns</code> (<code>PATCH</code> on the pool) to allow it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerPoolEgressFlowsResponse> listEgressFlows(
            final UUID organizationId, final UUID harborId, final String name) {
        return listEgressFlows(
                organizationId,
                harborId,
                name,
                MonitoringHarborsGithubRunnersListEgressFlowsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get aggregated egress flows for one CI Farm runner pool.
     *
     * <p>A <code>dropped</code> row is a destination the pool's egress policy refuses: the job
     * waits for its connection timeout instead of failing at once. Add the row's <code>fqdn</code>
     * to the pool's <code>extra_egress_fqdns</code> (<code>PATCH</code> on the pool) to allow it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerPoolEgressFlowsResponse> listEgressFlows(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringHarborsGithubRunnersListEgressFlowsOptions options) {
        return listEgressFlows(organizationId, harborId, name, options, RequestOptions.none());
    }

    /**
     * Get aggregated egress flows for one CI Farm runner pool.
     *
     * <p>A <code>dropped</code> row is a destination the pool's egress policy refuses: the job
     * waits for its connection timeout instead of failing at once. Add the row's <code>fqdn</code>
     * to the pool's <code>extra_egress_fqdns</code> (<code>PATCH</code> on the pool) to allow it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerPoolEgressFlowsResponse> listEgressFlows(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return listEgressFlows(
                organizationId,
                harborId,
                name,
                MonitoringHarborsGithubRunnersListEgressFlowsOptions.none(),
                requestOptions);
    }

    /**
     * Get aggregated egress flows for one CI Farm runner pool.
     *
     * <p>A <code>dropped</code> row is a destination the pool's egress policy refuses: the job
     * waits for its connection timeout instead of failing at once. Add the row's <code>fqdn</code>
     * to the pool's <code>extra_egress_fqdns</code> (<code>PATCH</code> on the pool) to allow it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerPoolEgressFlowsResponse> listEgressFlows(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringHarborsGithubRunnersListEgressFlowsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListEgressFlows(organizationId, harborId, name, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get logs for one CI Farm runner pool.
     *
     * <p>Only the runners of this pool are read, not those of the environment's other pools.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID harborId, final String name) {
        return listLogs(
                organizationId,
                harborId,
                name,
                MonitoringHarborsGithubRunnersListLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get logs for one CI Farm runner pool.
     *
     * <p>Only the runners of this pool are read, not those of the environment's other pools.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringHarborsGithubRunnersListLogsOptions options) {
        return listLogs(organizationId, harborId, name, options, RequestOptions.none());
    }

    /**
     * Get logs for one CI Farm runner pool.
     *
     * <p>Only the runners of this pool are read, not those of the environment's other pools.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                harborId,
                name,
                MonitoringHarborsGithubRunnersListLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get logs for one CI Farm runner pool.
     *
     * <p>Only the runners of this pool are read, not those of the environment's other pools.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringHarborsGithubRunnersListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, harborId, name, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get metrics for one CI Farm runner pool.
     *
     * <p>A pool that is still provisioning answers 200 with every panel present and each <code>
     * series</code> empty. A pool that does not exist, or belongs to another environment or
     * organization, is a 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId, final UUID harborId, final String name) {
        return listMetrics(
                organizationId,
                harborId,
                name,
                MonitoringHarborsGithubRunnersListMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for one CI Farm runner pool.
     *
     * <p>A pool that is still provisioning answers 200 with every panel present and each <code>
     * series</code> empty. A pool that does not exist, or belongs to another environment or
     * organization, is a 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringHarborsGithubRunnersListMetricsOptions options) {
        return listMetrics(organizationId, harborId, name, options, RequestOptions.none());
    }

    /**
     * Get metrics for one CI Farm runner pool.
     *
     * <p>A pool that is still provisioning answers 200 with every panel present and each <code>
     * series</code> empty. A pool that does not exist, or belongs to another environment or
     * organization, is a 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return listMetrics(
                organizationId,
                harborId,
                name,
                MonitoringHarborsGithubRunnersListMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for one CI Farm runner pool.
     *
     * <p>A pool that is still provisioning answers 200 with every panel present and each <code>
     * series</code> empty. A pool that does not exist, or belongs to another environment or
     * organization, is a 404.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listMetrics(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringHarborsGithubRunnersListMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListMetrics(organizationId, harborId, name, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get aggregated egress flows for one CI Farm runner pool.
         *
         * <p>A <code>dropped</code> row is a destination the pool's egress policy refuses: the job
         * waits for its connection timeout instead of failing at once. Add the row's <code>fqdn
         * </code> to the pool's <code>extra_egress_fqdns</code> (<code>PATCH</code> on the pool) to
         * allow it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerPoolEgressFlowsResponse>> listEgressFlows(
                final UUID organizationId, final UUID harborId, final String name) {
            return listEgressFlows(
                    organizationId,
                    harborId,
                    name,
                    MonitoringHarborsGithubRunnersListEgressFlowsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get aggregated egress flows for one CI Farm runner pool.
         *
         * <p>A <code>dropped</code> row is a destination the pool's egress policy refuses: the job
         * waits for its connection timeout instead of failing at once. Add the row's <code>fqdn
         * </code> to the pool's <code>extra_egress_fqdns</code> (<code>PATCH</code> on the pool) to
         * allow it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerPoolEgressFlowsResponse>> listEgressFlows(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringHarborsGithubRunnersListEgressFlowsOptions options) {
            return listEgressFlows(organizationId, harborId, name, options, RequestOptions.none());
        }

        /**
         * Get aggregated egress flows for one CI Farm runner pool.
         *
         * <p>A <code>dropped</code> row is a destination the pool's egress policy refuses: the job
         * waits for its connection timeout instead of failing at once. Add the row's <code>fqdn
         * </code> to the pool's <code>extra_egress_fqdns</code> (<code>PATCH</code> on the pool) to
         * allow it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerPoolEgressFlowsResponse>> listEgressFlows(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return listEgressFlows(
                    organizationId,
                    harborId,
                    name,
                    MonitoringHarborsGithubRunnersListEgressFlowsOptions.none(),
                    requestOptions);
        }

        /**
         * Get aggregated egress flows for one CI Farm runner pool.
         *
         * <p>A <code>dropped</code> row is a destination the pool's egress policy refuses: the job
         * waits for its connection timeout instead of failing at once. Add the row's <code>fqdn
         * </code> to the pool's <code>extra_egress_fqdns</code> (<code>PATCH</code> on the pool) to
         * allow it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerPoolEgressFlowsResponse>> listEgressFlows(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringHarborsGithubRunnersListEgressFlowsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListEgressFlows(
                            organizationId, harborId, name, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get logs for one CI Farm runner pool.
         *
         * <p>Only the runners of this pool are read, not those of the environment's other pools.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final UUID harborId, final String name) {
            return listLogs(
                    organizationId,
                    harborId,
                    name,
                    MonitoringHarborsGithubRunnersListLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get logs for one CI Farm runner pool.
         *
         * <p>Only the runners of this pool are read, not those of the environment's other pools.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringHarborsGithubRunnersListLogsOptions options) {
            return listLogs(organizationId, harborId, name, options, RequestOptions.none());
        }

        /**
         * Get logs for one CI Farm runner pool.
         *
         * <p>Only the runners of this pool are read, not those of the environment's other pools.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    harborId,
                    name,
                    MonitoringHarborsGithubRunnersListLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get logs for one CI Farm runner pool.
         *
         * <p>Only the runners of this pool are read, not those of the environment's other pools.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringHarborsGithubRunnersListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, harborId, name, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for one CI Farm runner pool.
         *
         * <p>A pool that is still provisioning answers 200 with every panel present and each <code>
         * series</code> empty. A pool that does not exist, or belongs to another environment or
         * organization, is a 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId, final UUID harborId, final String name) {
            return listMetrics(
                    organizationId,
                    harborId,
                    name,
                    MonitoringHarborsGithubRunnersListMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for one CI Farm runner pool.
         *
         * <p>A pool that is still provisioning answers 200 with every panel present and each <code>
         * series</code> empty. A pool that does not exist, or belongs to another environment or
         * organization, is a 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringHarborsGithubRunnersListMetricsOptions options) {
            return listMetrics(organizationId, harborId, name, options, RequestOptions.none());
        }

        /**
         * Get metrics for one CI Farm runner pool.
         *
         * <p>A pool that is still provisioning answers 200 with every panel present and each <code>
         * series</code> empty. A pool that does not exist, or belongs to another environment or
         * organization, is a 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return listMetrics(
                    organizationId,
                    harborId,
                    name,
                    MonitoringHarborsGithubRunnersListMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for one CI Farm runner pool.
         *
         * <p>A pool that is still provisioning answers 200 with every panel present and each <code>
         * series</code> empty. A pool that does not exist, or belongs to another environment or
         * organization, is a 404.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listMetrics(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringHarborsGithubRunnersListMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListMetrics(organizationId, harborId, name, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
