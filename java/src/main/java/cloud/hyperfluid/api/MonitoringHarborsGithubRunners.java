// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.GithubRunnerPoolEgressFlowsResponse;
import cloud.hyperfluid.models.LogLevel;
import cloud.hyperfluid.models.LogStream;
import cloud.hyperfluid.models.LogsInclude;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;
import cloud.hyperfluid.models.SearchMode;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code monitoring.harbors.github_runners} operations, blocking. {@link #withRawResponse()}
 * has the same methods returning the status and headers along with the body.
 */
public final class MonitoringHarborsGithubRunners {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public MonitoringHarborsGithubRunners(HyperfluidHttpClient client) {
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
     * @return the response body
     */
    public GithubRunnerPoolEgressFlowsResponse listEgressFlows(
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
     * @return the response body
     */
    public GithubRunnerPoolEgressFlowsResponse listEgressFlows(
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
     * @return the response body
     */
    public GithubRunnerPoolEgressFlowsResponse listEgressFlows(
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
     * @return the response body
     */
    public GithubRunnerPoolEgressFlowsResponse listEgressFlows(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringHarborsGithubRunnersListEgressFlowsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListEgressFlows(organizationId, harborId, name, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<GithubRunnerPoolEgressFlowsResponse> exchangeListEgressFlows(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringHarborsGithubRunnersListEgressFlowsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("monitoring/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("github-runners")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("egress-flows");
        Long value1 = options.sinceSecs().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("since_secs", Utils.serializeQueryParam(value1));
        }
        String value2 = options.verdict().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("verdict", value2);
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "500")
                .options(requestOptions)
                .returning(GithubRunnerPoolEgressFlowsResponse.class);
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
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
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
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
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
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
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
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringHarborsGithubRunnersListLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListLogs(organizationId, harborId, name, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListLogs(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringHarborsGithubRunnersListLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("monitoring/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("github-runners")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("logs");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        String value2 = options.search().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("search", value2);
        }
        SearchMode value3 = options.searchMode().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("search_mode", Utils.serializeQueryParam(value3));
        }
        String value4 = options.pod().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("pod", value4);
        }
        String value5 = options.container().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("container", value5);
        }
        LogStream value6 = options.stream().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("stream", Utils.serializeQueryParam(value6));
        }
        LogLevel value7 = options.level().orElse(null);
        if (value7 != null) {
            url.addQueryParameter("level", Utils.serializeQueryParam(value7));
        }
        Long value8 = options.start().orElse(null);
        if (value8 != null) {
            url.addQueryParameter("start", Utils.serializeQueryParam(value8));
        }
        Long value9 = options.end().orElse(null);
        if (value9 != null) {
            url.addQueryParameter("end", Utils.serializeQueryParam(value9));
        }
        Integer value10 = options.limit().orElse(null);
        if (value10 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value10));
        }
        LogsInclude value11 = options.include().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("include", Utils.serializeQueryParam(value11));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "500",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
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
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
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
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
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
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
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
     * @return the response body
     */
    public ResourceMetricsResponse listMetrics(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringHarborsGithubRunnersListMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListMetrics(organizationId, harborId, name, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListMetrics(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringHarborsGithubRunnersListMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/organizations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "organization_id",
                                        Utils.encodePathParam(
                                                "organization_id",
                                                organizationId,
                                                "simple",
                                                false)))
                        .addPathSegments("monitoring/harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("github-runners")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("metrics");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "500")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubRunnerPoolEgressFlowsResponse> listEgressFlows(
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubRunnerPoolEgressFlowsResponse> listEgressFlows(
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubRunnerPoolEgressFlowsResponse> listEgressFlows(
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubRunnerPoolEgressFlowsResponse> listEgressFlows(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringHarborsGithubRunnersListEgressFlowsOptions options,
                final RequestOptions requestOptions) {
            return MonitoringHarborsGithubRunners.this
                    .exchangeListEgressFlows(
                            organizationId, harborId, name, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringHarborsGithubRunnersListLogsOptions options,
                final RequestOptions requestOptions) {
            return MonitoringHarborsGithubRunners.this
                    .exchangeListLogs(organizationId, harborId, name, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listMetrics(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringHarborsGithubRunnersListMetricsOptions options,
                final RequestOptions requestOptions) {
            return MonitoringHarborsGithubRunners.this
                    .exchangeListMetrics(organizationId, harborId, name, options, requestOptions)
                    .sendRaw();
        }
    }
}
