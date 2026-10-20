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
     * <p>The <code>dropped</code> rows are the product point: a runner runs behind a default-deny
     * egress policy, and a destination that is not allow-listed does not fail fast — DNS resolves,
     * the TCP connect blackholes, and the workflow step burns its connect timeout (five minutes per
     * attempt) before saying anything useful. This endpoint is how that becomes visible, and a
     * <code>fqdn</code> row is directly actionable: adding it to the pool's <code>
     * extra_egress_fqdns</code> (<code>PATCH</code> on the pool) re-renders the
     * CiliumNetworkPolicy.
     *
     * <p>A pool that has not run anything yet answers **200 with an empty list** — there is simply
     * nothing in the relay's window for it.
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
     * <p>The <code>dropped</code> rows are the product point: a runner runs behind a default-deny
     * egress policy, and a destination that is not allow-listed does not fail fast — DNS resolves,
     * the TCP connect blackholes, and the workflow step burns its connect timeout (five minutes per
     * attempt) before saying anything useful. This endpoint is how that becomes visible, and a
     * <code>fqdn</code> row is directly actionable: adding it to the pool's <code>
     * extra_egress_fqdns</code> (<code>PATCH</code> on the pool) re-renders the
     * CiliumNetworkPolicy.
     *
     * <p>A pool that has not run anything yet answers **200 with an empty list** — there is simply
     * nothing in the relay's window for it.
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
     * <p>The <code>dropped</code> rows are the product point: a runner runs behind a default-deny
     * egress policy, and a destination that is not allow-listed does not fail fast — DNS resolves,
     * the TCP connect blackholes, and the workflow step burns its connect timeout (five minutes per
     * attempt) before saying anything useful. This endpoint is how that becomes visible, and a
     * <code>fqdn</code> row is directly actionable: adding it to the pool's <code>
     * extra_egress_fqdns</code> (<code>PATCH</code> on the pool) re-renders the
     * CiliumNetworkPolicy.
     *
     * <p>A pool that has not run anything yet answers **200 with an empty list** — there is simply
     * nothing in the relay's window for it.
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
     * <p>The <code>dropped</code> rows are the product point: a runner runs behind a default-deny
     * egress policy, and a destination that is not allow-listed does not fail fast — DNS resolves,
     * the TCP connect blackholes, and the workflow step burns its connect timeout (five minutes per
     * attempt) before saying anything useful. This endpoint is how that becomes visible, and a
     * <code>fqdn</code> row is directly actionable: adding it to the pool's <code>
     * extra_egress_fqdns</code> (<code>PATCH</code> on the pool) re-renders the
     * CiliumNetworkPolicy.
     *
     * <p>A pool that has not run anything yet answers **200 with an empty list** — there is simply
     * nothing in the relay's window for it.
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
     * <p>Scoped to the pool, not to its namespace: the log filter matches the <code>
     * hyperfluid.io/github-runner</code> pod label, so a sibling pool sharing the namespace
     * contributes nothing.
     *
     * <p>Same provisioning rule as the metrics sibling — a pool whose runners have not started yet
     * answers **200 with an empty entry list** rather than 404, so the logs tab renders its empty
     * state while the pool provisions.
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
     * <p>Scoped to the pool, not to its namespace: the log filter matches the <code>
     * hyperfluid.io/github-runner</code> pod label, so a sibling pool sharing the namespace
     * contributes nothing.
     *
     * <p>Same provisioning rule as the metrics sibling — a pool whose runners have not started yet
     * answers **200 with an empty entry list** rather than 404, so the logs tab renders its empty
     * state while the pool provisions.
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
     * <p>Scoped to the pool, not to its namespace: the log filter matches the <code>
     * hyperfluid.io/github-runner</code> pod label, so a sibling pool sharing the namespace
     * contributes nothing.
     *
     * <p>Same provisioning rule as the metrics sibling — a pool whose runners have not started yet
     * answers **200 with an empty entry list** rather than 404, so the logs tab renders its empty
     * state while the pool provisions.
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
     * <p>Scoped to the pool, not to its namespace: the log filter matches the <code>
     * hyperfluid.io/github-runner</code> pod label, so a sibling pool sharing the namespace
     * contributes nothing.
     *
     * <p>Same provisioning rule as the metrics sibling — a pool whose runners have not started yet
     * answers **200 with an empty entry list** rather than 404, so the logs tab renders its empty
     * state while the pool provisions.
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
     * <p>A pool that exists but is still provisioning answers **200 with every panel present and
     * each <code>series</code> empty**, not 404 and not 500: the panel grid is rendered from the
     * catalog, so an empty chart grid is the honest rendering of "no data yet" and it is the same
     * grid that fills in once ARC's listener comes online. A pool that does not exist, or belongs
     * to another harbor or another organization, is a 404.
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
     * <p>A pool that exists but is still provisioning answers **200 with every panel present and
     * each <code>series</code> empty**, not 404 and not 500: the panel grid is rendered from the
     * catalog, so an empty chart grid is the honest rendering of "no data yet" and it is the same
     * grid that fills in once ARC's listener comes online. A pool that does not exist, or belongs
     * to another harbor or another organization, is a 404.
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
     * <p>A pool that exists but is still provisioning answers **200 with every panel present and
     * each <code>series</code> empty**, not 404 and not 500: the panel grid is rendered from the
     * catalog, so an empty chart grid is the honest rendering of "no data yet" and it is the same
     * grid that fills in once ARC's listener comes online. A pool that does not exist, or belongs
     * to another harbor or another organization, is a 404.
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
     * <p>A pool that exists but is still provisioning answers **200 with every panel present and
     * each <code>series</code> empty**, not 404 and not 500: the panel grid is rendered from the
     * catalog, so an empty chart grid is the honest rendering of "no data yet" and it is the same
     * grid that fills in once ARC's listener comes online. A pool that does not exist, or belongs
     * to another harbor or another organization, is a 404.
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
         * <p>The <code>dropped</code> rows are the product point: a runner runs behind a
         * default-deny egress policy, and a destination that is not allow-listed does not fail fast
         * — DNS resolves, the TCP connect blackholes, and the workflow step burns its connect
         * timeout (five minutes per attempt) before saying anything useful. This endpoint is how
         * that becomes visible, and a <code>fqdn</code> row is directly actionable: adding it to
         * the pool's <code>extra_egress_fqdns</code> (<code>PATCH</code> on the pool) re-renders
         * the CiliumNetworkPolicy.
         *
         * <p>A pool that has not run anything yet answers **200 with an empty list** — there is
         * simply nothing in the relay's window for it.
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
         * <p>The <code>dropped</code> rows are the product point: a runner runs behind a
         * default-deny egress policy, and a destination that is not allow-listed does not fail fast
         * — DNS resolves, the TCP connect blackholes, and the workflow step burns its connect
         * timeout (five minutes per attempt) before saying anything useful. This endpoint is how
         * that becomes visible, and a <code>fqdn</code> row is directly actionable: adding it to
         * the pool's <code>extra_egress_fqdns</code> (<code>PATCH</code> on the pool) re-renders
         * the CiliumNetworkPolicy.
         *
         * <p>A pool that has not run anything yet answers **200 with an empty list** — there is
         * simply nothing in the relay's window for it.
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
         * <p>The <code>dropped</code> rows are the product point: a runner runs behind a
         * default-deny egress policy, and a destination that is not allow-listed does not fail fast
         * — DNS resolves, the TCP connect blackholes, and the workflow step burns its connect
         * timeout (five minutes per attempt) before saying anything useful. This endpoint is how
         * that becomes visible, and a <code>fqdn</code> row is directly actionable: adding it to
         * the pool's <code>extra_egress_fqdns</code> (<code>PATCH</code> on the pool) re-renders
         * the CiliumNetworkPolicy.
         *
         * <p>A pool that has not run anything yet answers **200 with an empty list** — there is
         * simply nothing in the relay's window for it.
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
         * <p>The <code>dropped</code> rows are the product point: a runner runs behind a
         * default-deny egress policy, and a destination that is not allow-listed does not fail fast
         * — DNS resolves, the TCP connect blackholes, and the workflow step burns its connect
         * timeout (five minutes per attempt) before saying anything useful. This endpoint is how
         * that becomes visible, and a <code>fqdn</code> row is directly actionable: adding it to
         * the pool's <code>extra_egress_fqdns</code> (<code>PATCH</code> on the pool) re-renders
         * the CiliumNetworkPolicy.
         *
         * <p>A pool that has not run anything yet answers **200 with an empty list** — there is
         * simply nothing in the relay's window for it.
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
         * <p>Scoped to the pool, not to its namespace: the log filter matches the <code>
         * hyperfluid.io/github-runner</code> pod label, so a sibling pool sharing the namespace
         * contributes nothing.
         *
         * <p>Same provisioning rule as the metrics sibling — a pool whose runners have not started
         * yet answers **200 with an empty entry list** rather than 404, so the logs tab renders its
         * empty state while the pool provisions.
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
         * <p>Scoped to the pool, not to its namespace: the log filter matches the <code>
         * hyperfluid.io/github-runner</code> pod label, so a sibling pool sharing the namespace
         * contributes nothing.
         *
         * <p>Same provisioning rule as the metrics sibling — a pool whose runners have not started
         * yet answers **200 with an empty entry list** rather than 404, so the logs tab renders its
         * empty state while the pool provisions.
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
         * <p>Scoped to the pool, not to its namespace: the log filter matches the <code>
         * hyperfluid.io/github-runner</code> pod label, so a sibling pool sharing the namespace
         * contributes nothing.
         *
         * <p>Same provisioning rule as the metrics sibling — a pool whose runners have not started
         * yet answers **200 with an empty entry list** rather than 404, so the logs tab renders its
         * empty state while the pool provisions.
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
         * <p>Scoped to the pool, not to its namespace: the log filter matches the <code>
         * hyperfluid.io/github-runner</code> pod label, so a sibling pool sharing the namespace
         * contributes nothing.
         *
         * <p>Same provisioning rule as the metrics sibling — a pool whose runners have not started
         * yet answers **200 with an empty entry list** rather than 404, so the logs tab renders its
         * empty state while the pool provisions.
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
         * <p>A pool that exists but is still provisioning answers **200 with every panel present
         * and each <code>series</code> empty**, not 404 and not 500: the panel grid is rendered
         * from the catalog, so an empty chart grid is the honest rendering of "no data yet" and it
         * is the same grid that fills in once ARC's listener comes online. A pool that does not
         * exist, or belongs to another harbor or another organization, is a 404.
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
         * <p>A pool that exists but is still provisioning answers **200 with every panel present
         * and each <code>series</code> empty**, not 404 and not 500: the panel grid is rendered
         * from the catalog, so an empty chart grid is the honest rendering of "no data yet" and it
         * is the same grid that fills in once ARC's listener comes online. A pool that does not
         * exist, or belongs to another harbor or another organization, is a 404.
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
         * <p>A pool that exists but is still provisioning answers **200 with every panel present
         * and each <code>series</code> empty**, not 404 and not 500: the panel grid is rendered
         * from the catalog, so an empty chart grid is the honest rendering of "no data yet" and it
         * is the same grid that fills in once ARC's listener comes online. A pool that does not
         * exist, or belongs to another harbor or another organization, is a 404.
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
         * <p>A pool that exists but is still provisioning answers **200 with every panel present
         * and each <code>series</code> empty**, not 404 and not 500: the panel grid is rendered
         * from the catalog, so an empty chart grid is the honest rendering of "no data yet" and it
         * is the same grid that fills in once ARC's listener comes online. A pool that does not
         * exist, or belongs to another harbor or another organization, is a 404.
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
