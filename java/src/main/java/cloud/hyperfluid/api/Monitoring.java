// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.Page;
import cloud.hyperfluid.Paginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.BifrostEventDto;
import cloud.hyperfluid.models.BifrostEventStatus;
import cloud.hyperfluid.models.BifrostEventsResponse;
import cloud.hyperfluid.models.BifrostOverviewResponse;
import cloud.hyperfluid.models.BifrostProtocol;
import cloud.hyperfluid.models.BifrostTimeseriesResponse;
import cloud.hyperfluid.models.BifrostTopResponse;
import cloud.hyperfluid.models.ContainerAppVolumesResponse;
import cloud.hyperfluid.models.CustomMetricNamesResponse;
import cloud.hyperfluid.models.CustomMetricsQueryRequest;
import cloud.hyperfluid.models.CustomMetricsQueryResponse;
import cloud.hyperfluid.models.DevWorkstationSetupReportResponse;
import cloud.hyperfluid.models.GithubRunnerPoolEgressFlowsResponse;
import cloud.hyperfluid.models.LogLevel;
import cloud.hyperfluid.models.LogStream;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.NextflowPodRole;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;
import cloud.hyperfluid.models.SearchMode;
import cloud.hyperfluid.models.TimeseriesMetric;
import cloud.hyperfluid.models.TopDimension;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code monitoring} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Monitoring {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Monitoring(HyperfluidHttpClient client) {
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
     * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
     *
     * <p>One target covering several pods on purpose: an agent is a routing pod plus one per
     * capability, and a dashboard showing only the router would describe the part that does the
     * least. The series are named after the agent and its capabilities rather than after pods, so
     * the legend reads like the Capabilities tab.
     *
     * <p>There is deliberately no matching <code>/logs</code> route: an agent's log lines carry the
     * tool names, dispatch decisions and preamble fragments that are our machinery rather than
     * anything the person who owns the agent can act on.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param agentId the {@code agent_id} path parameter
     * @return the response body
     */
    public ResourceMetricsResponse listAiAgentMetrics(
            final UUID organizationId, final UUID agentId) {
        return listAiAgentMetrics(
                organizationId,
                agentId,
                MonitoringListAiAgentMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
     *
     * <p>One target covering several pods on purpose: an agent is a routing pod plus one per
     * capability, and a dashboard showing only the router would describe the part that does the
     * least. The series are named after the agent and its capabilities rather than after pods, so
     * the legend reads like the Capabilities tab.
     *
     * <p>There is deliberately no matching <code>/logs</code> route: an agent's log lines carry the
     * tool names, dispatch decisions and preamble fragments that are our machinery rather than
     * anything the person who owns the agent can act on.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param agentId the {@code agent_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceMetricsResponse listAiAgentMetrics(
            final UUID organizationId,
            final UUID agentId,
            final MonitoringListAiAgentMetricsOptions options) {
        return listAiAgentMetrics(organizationId, agentId, options, RequestOptions.none());
    }

    /**
     * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
     *
     * <p>One target covering several pods on purpose: an agent is a routing pod plus one per
     * capability, and a dashboard showing only the router would describe the part that does the
     * least. The series are named after the agent and its capabilities rather than after pods, so
     * the legend reads like the Capabilities tab.
     *
     * <p>There is deliberately no matching <code>/logs</code> route: an agent's log lines carry the
     * tool names, dispatch decisions and preamble fragments that are our machinery rather than
     * anything the person who owns the agent can act on.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param agentId the {@code agent_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listAiAgentMetrics(
            final UUID organizationId, final UUID agentId, final RequestOptions requestOptions) {
        return listAiAgentMetrics(
                organizationId,
                agentId,
                MonitoringListAiAgentMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
     *
     * <p>One target covering several pods on purpose: an agent is a routing pod plus one per
     * capability, and a dashboard showing only the router would describe the part that does the
     * least. The series are named after the agent and its capabilities rather than after pods, so
     * the legend reads like the Capabilities tab.
     *
     * <p>There is deliberately no matching <code>/logs</code> route: an agent's log lines carry the
     * tool names, dispatch decisions and preamble fragments that are our machinery rather than
     * anything the person who owns the agent can act on.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param agentId the {@code agent_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listAiAgentMetrics(
            final UUID organizationId,
            final UUID agentId,
            final MonitoringListAiAgentMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListAiAgentMetrics(organizationId, agentId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListAiAgentMetrics(
            final UUID organizationId,
            final UUID agentId,
            final MonitoringListAiAgentMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(agentId, "agent_id");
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
                        .addPathSegments("monitoring/ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "agent_id",
                                        Utils.encodePathParam(
                                                "agent_id", agentId, "simple", false)))
                        .addPathSegments("metrics");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
    }

    /**
     * Get historical logs for an Airflow environment's component pods
     * (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are out of scope — see
     * <code>MonitoringTarget::AirflowEnvironment</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listAirflowLogs(final UUID organizationId, final UUID instanceId) {
        return listAirflowLogs(
                organizationId,
                instanceId,
                MonitoringListAirflowLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for an Airflow environment's component pods
     * (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are out of scope — see
     * <code>MonitoringTarget::AirflowEnvironment</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listAirflowLogs(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListAirflowLogsOptions options) {
        return listAirflowLogs(organizationId, instanceId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for an Airflow environment's component pods
     * (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are out of scope — see
     * <code>MonitoringTarget::AirflowEnvironment</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listAirflowLogs(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return listAirflowLogs(
                organizationId,
                instanceId,
                MonitoringListAirflowLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for an Airflow environment's component pods
     * (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are out of scope — see
     * <code>MonitoringTarget::AirflowEnvironment</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listAirflowLogs(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListAirflowLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListAirflowLogs(organizationId, instanceId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListAirflowLogs(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListAirflowLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("monitoring/airflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /**
     * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted to
     * organization editors/admins — the per-event feed names who touched sensitive data (mirrors
     * <code>get_monitoring_logs</code>'s gate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public BifrostEventsResponse listBifrostEvents(final UUID organizationId) {
        return listBifrostEvents(
                organizationId, MonitoringListBifrostEventsOptions.none(), RequestOptions.none());
    }

    /**
     * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted to
     * organization editors/admins — the per-event feed names who touched sensitive data (mirrors
     * <code>get_monitoring_logs</code>'s gate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public BifrostEventsResponse listBifrostEvents(
            final UUID organizationId, final MonitoringListBifrostEventsOptions options) {
        return listBifrostEvents(organizationId, options, RequestOptions.none());
    }

    /**
     * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted to
     * organization editors/admins — the per-event feed names who touched sensitive data (mirrors
     * <code>get_monitoring_logs</code>'s gate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BifrostEventsResponse listBifrostEvents(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listBifrostEvents(
                organizationId, MonitoringListBifrostEventsOptions.none(), requestOptions);
    }

    /**
     * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted to
     * organization editors/admins — the per-event feed names who touched sensitive data (mirrors
     * <code>get_monitoring_logs</code>'s gate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BifrostEventsResponse listBifrostEvents(
            final UUID organizationId,
            final MonitoringListBifrostEventsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListBifrostEvents(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BifrostEventsResponse> exchangeListBifrostEvents(
            final UUID organizationId,
            final MonitoringListBifrostEventsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("monitoring/bifrost/events");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        String value2 = options.search().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("search", value2);
        }
        BifrostProtocol value3 = options.protocol().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("protocol", Utils.serializeQueryParam(value3));
        }
        BifrostEventStatus value4 = options.status().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("status", Utils.serializeQueryParam(value4));
        }
        String value5 = options.cursor().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("cursor", value5);
        }
        Integer value6 = options.limit().orElse(null);
        if (value6 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value6));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(BifrostEventsResponse.class);
    }

    /**
     * Iterates over every item of {@link #listBifrostEvents}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return every item, across pages
     */
    public Paginator<BifrostEventDto> listBifrostEventsIter(final UUID organizationId) {
        return listBifrostEventsIter(
                organizationId, MonitoringListBifrostEventsOptions.none(), RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #listBifrostEvents}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public Paginator<BifrostEventDto> listBifrostEventsIter(
            final UUID organizationId, final MonitoringListBifrostEventsOptions options) {
        return listBifrostEventsIter(organizationId, options, RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #listBifrostEvents}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public Paginator<BifrostEventDto> listBifrostEventsIter(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listBifrostEventsIter(
                organizationId, MonitoringListBifrostEventsOptions.none(), requestOptions);
    }

    /**
     * Iterates over every item of {@link #listBifrostEvents}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public Paginator<BifrostEventDto> listBifrostEventsIter(
            final UUID organizationId,
            final MonitoringListBifrostEventsOptions options,
            final RequestOptions requestOptions) {
        return new Paginator<>(
                () -> pageOfListBifrostEvents(organizationId, options, requestOptions));
    }

    private Page<BifrostEventDto> pageOfListBifrostEvents(
            final UUID organizationId,
            final MonitoringListBifrostEventsOptions options,
            final RequestOptions requestOptions) {
        BifrostEventsResponse response = listBifrostEvents(organizationId, options, requestOptions);
        List<BifrostEventDto> items = itemsOfListBifrostEvents(response);
        String next = nextOfListBifrostEvents(response, items, options.cursor().orElse(null));
        return Page.of(
                items,
                next == null
                        ? null
                        : () ->
                                pageOfListBifrostEvents(
                                        organizationId,
                                        options.toBuilder().cursor(next).build(),
                                        requestOptions));
    }

    static List<BifrostEventDto> itemsOfListBifrostEvents(BifrostEventsResponse response) {
        return Utils.optional(response.events()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfListBifrostEvents(
            BifrostEventsResponse response, List<BifrostEventDto> items, String current) {
        if (items.isEmpty()) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Get Bifrost data-consumption KPI aggregates for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public BifrostOverviewResponse retrieveBifrostOverview(final UUID organizationId) {
        return retrieveBifrostOverview(
                organizationId,
                MonitoringRetrieveBifrostOverviewOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption KPI aggregates for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public BifrostOverviewResponse retrieveBifrostOverview(
            final UUID organizationId, final MonitoringRetrieveBifrostOverviewOptions options) {
        return retrieveBifrostOverview(organizationId, options, RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption KPI aggregates for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BifrostOverviewResponse retrieveBifrostOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveBifrostOverview(
                organizationId, MonitoringRetrieveBifrostOverviewOptions.none(), requestOptions);
    }

    /**
     * Get Bifrost data-consumption KPI aggregates for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BifrostOverviewResponse retrieveBifrostOverview(
            final UUID organizationId,
            final MonitoringRetrieveBifrostOverviewOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveBifrostOverview(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<BifrostOverviewResponse> exchangeRetrieveBifrostOverview(
            final UUID organizationId,
            final MonitoringRetrieveBifrostOverviewOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("monitoring/bifrost/overview");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(BifrostOverviewResponse.class);
    }

    /**
     * Get Bifrost data-consumption volume over time, broken down by protocol.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param metric the {@code metric} required parameter
     * @return the response body
     */
    public BifrostTimeseriesResponse listBifrostTimeseries(
            final UUID organizationId, final TimeseriesMetric metric) {
        return listBifrostTimeseries(
                organizationId,
                metric,
                MonitoringListBifrostTimeseriesOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption volume over time, broken down by protocol.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public BifrostTimeseriesResponse listBifrostTimeseries(
            final UUID organizationId,
            final TimeseriesMetric metric,
            final MonitoringListBifrostTimeseriesOptions options) {
        return listBifrostTimeseries(organizationId, metric, options, RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption volume over time, broken down by protocol.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BifrostTimeseriesResponse listBifrostTimeseries(
            final UUID organizationId,
            final TimeseriesMetric metric,
            final RequestOptions requestOptions) {
        return listBifrostTimeseries(
                organizationId,
                metric,
                MonitoringListBifrostTimeseriesOptions.none(),
                requestOptions);
    }

    /**
     * Get Bifrost data-consumption volume over time, broken down by protocol.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param metric the {@code metric} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BifrostTimeseriesResponse listBifrostTimeseries(
            final UUID organizationId,
            final TimeseriesMetric metric,
            final MonitoringListBifrostTimeseriesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListBifrostTimeseries(organizationId, metric, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BifrostTimeseriesResponse> exchangeListBifrostTimeseries(
            final UUID organizationId,
            final TimeseriesMetric metric,
            final MonitoringListBifrostTimeseriesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(metric, "metric");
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
                        .addPathSegments("monitoring/bifrost/timeseries");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        url.addQueryParameter("metric", Utils.serializeQueryParam(metric));
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(BifrostTimeseriesResponse.class);
    }

    /**
     * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or sensitivity
     * tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events carry no
     * sensitivity tier — classification lives in Console/Vauban, not Bifrost): this handler runs
     * the <code>table</code> grouping and joins each table's tier from <code>
     * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
     * classification row as <code>"unclassified"</code> — never fabricated.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dimension the {@code dimension} required parameter
     * @return the response body
     */
    public BifrostTopResponse retrieveBifrostTop(
            final UUID organizationId, final TopDimension dimension) {
        return retrieveBifrostTop(
                organizationId,
                dimension,
                MonitoringRetrieveBifrostTopOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or sensitivity
     * tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events carry no
     * sensitivity tier — classification lives in Console/Vauban, not Bifrost): this handler runs
     * the <code>table</code> grouping and joins each table's tier from <code>
     * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
     * classification row as <code>"unclassified"</code> — never fabricated.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dimension the {@code dimension} required parameter
     * @param options the optional parameters
     * @return the response body
     */
    public BifrostTopResponse retrieveBifrostTop(
            final UUID organizationId,
            final TopDimension dimension,
            final MonitoringRetrieveBifrostTopOptions options) {
        return retrieveBifrostTop(organizationId, dimension, options, RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or sensitivity
     * tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events carry no
     * sensitivity tier — classification lives in Console/Vauban, not Bifrost): this handler runs
     * the <code>table</code> grouping and joins each table's tier from <code>
     * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
     * classification row as <code>"unclassified"</code> — never fabricated.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dimension the {@code dimension} required parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BifrostTopResponse retrieveBifrostTop(
            final UUID organizationId,
            final TopDimension dimension,
            final RequestOptions requestOptions) {
        return retrieveBifrostTop(
                organizationId,
                dimension,
                MonitoringRetrieveBifrostTopOptions.none(),
                requestOptions);
    }

    /**
     * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or sensitivity
     * tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events carry no
     * sensitivity tier — classification lives in Console/Vauban, not Bifrost): this handler runs
     * the <code>table</code> grouping and joins each table's tier from <code>
     * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
     * classification row as <code>"unclassified"</code> — never fabricated.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dimension the {@code dimension} required parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public BifrostTopResponse retrieveBifrostTop(
            final UUID organizationId,
            final TopDimension dimension,
            final MonitoringRetrieveBifrostTopOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveBifrostTop(organizationId, dimension, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BifrostTopResponse> exchangeRetrieveBifrostTop(
            final UUID organizationId,
            final TopDimension dimension,
            final MonitoringRetrieveBifrostTopOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(dimension, "dimension");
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
                        .addPathSegments("monitoring/bifrost/top");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        url.addQueryParameter("dimension", Utils.serializeQueryParam(dimension));
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(BifrostTopResponse.class);
    }

    /**
     * Get historical logs for a Compute Dock (all its pods in the org namespace).
     *
     * <p>Ownership check is copied verbatim from the metrics twin; scoping filters by the harbor's
     * workload namespace and the <code>hyperfluid.nudibranches.tech/compute-dock</code> pod label.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param computeDockId the {@code compute_dock_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listComputeDockLogs(
            final UUID organizationId, final UUID computeDockId) {
        return listComputeDockLogs(
                organizationId,
                computeDockId,
                MonitoringListComputeDockLogsOptions.none(),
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
     * @return the response body
     */
    public ResourceLogsResponse listComputeDockLogs(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringListComputeDockLogsOptions options) {
        return listComputeDockLogs(organizationId, computeDockId, options, RequestOptions.none());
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
     * @return the response body
     */
    public ResourceLogsResponse listComputeDockLogs(
            final UUID organizationId,
            final UUID computeDockId,
            final RequestOptions requestOptions) {
        return listComputeDockLogs(
                organizationId,
                computeDockId,
                MonitoringListComputeDockLogsOptions.none(),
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
     * @return the response body
     */
    public ResourceLogsResponse listComputeDockLogs(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringListComputeDockLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListComputeDockLogs(organizationId, computeDockId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListComputeDockLogs(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringListComputeDockLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(computeDockId, "compute_dock_id");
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
                        .addPathSegments("monitoring/compute-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "compute_dock_id",
                                        Utils.encodePathParam(
                                                "compute_dock_id", computeDockId, "simple", false)))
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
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
     * @return the response body
     */
    public ResourceMetricsResponse listComputeDockMetrics(
            final UUID organizationId, final UUID computeDockId) {
        return listComputeDockMetrics(
                organizationId,
                computeDockId,
                MonitoringListComputeDockMetricsOptions.none(),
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
     * @return the response body
     */
    public ResourceMetricsResponse listComputeDockMetrics(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringListComputeDockMetricsOptions options) {
        return listComputeDockMetrics(
                organizationId, computeDockId, options, RequestOptions.none());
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
     * @return the response body
     */
    public ResourceMetricsResponse listComputeDockMetrics(
            final UUID organizationId,
            final UUID computeDockId,
            final RequestOptions requestOptions) {
        return listComputeDockMetrics(
                organizationId,
                computeDockId,
                MonitoringListComputeDockMetricsOptions.none(),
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
     * @return the response body
     */
    public ResourceMetricsResponse listComputeDockMetrics(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringListComputeDockMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListComputeDockMetrics(
                        organizationId, computeDockId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListComputeDockMetrics(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringListComputeDockMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(computeDockId, "compute_dock_id");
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
                        .addPathSegments("monitoring/compute-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "compute_dock_id",
                                        Utils.encodePathParam(
                                                "compute_dock_id", computeDockId, "simple", false)))
                        .addPathSegments("metrics");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
    }

    /**
     * List the metric names a container app exposes.
     *
     * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
     * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or has
     * not been scraped in the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public CustomMetricNamesResponse listContainerAppCustomMetricsNames(
            final UUID organizationId, final UUID appId) {
        return listContainerAppCustomMetricsNames(
                organizationId,
                appId,
                MonitoringListContainerAppCustomMetricsNamesOptions.none(),
                RequestOptions.none());
    }

    /**
     * List the metric names a container app exposes.
     *
     * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
     * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or has
     * not been scraped in the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public CustomMetricNamesResponse listContainerAppCustomMetricsNames(
            final UUID organizationId,
            final UUID appId,
            final MonitoringListContainerAppCustomMetricsNamesOptions options) {
        return listContainerAppCustomMetricsNames(
                organizationId, appId, options, RequestOptions.none());
    }

    /**
     * List the metric names a container app exposes.
     *
     * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
     * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or has
     * not been scraped in the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomMetricNamesResponse listContainerAppCustomMetricsNames(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return listContainerAppCustomMetricsNames(
                organizationId,
                appId,
                MonitoringListContainerAppCustomMetricsNamesOptions.none(),
                requestOptions);
    }

    /**
     * List the metric names a container app exposes.
     *
     * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
     * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or has
     * not been scraped in the window.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomMetricNamesResponse listContainerAppCustomMetricsNames(
            final UUID organizationId,
            final UUID appId,
            final MonitoringListContainerAppCustomMetricsNamesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListContainerAppCustomMetricsNames(
                        organizationId, appId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CustomMetricNamesResponse>
            exchangeListContainerAppCustomMetricsNames(
                    final UUID organizationId,
                    final UUID appId,
                    final MonitoringListContainerAppCustomMetricsNamesOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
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
                        .addPathSegments("monitoring/container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("custom-metrics/names");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(CustomMetricNamesResponse.class);
    }

    /**
     * Run a PromQL query over a container app's own custom metrics.
     *
     * <p>This is the one place a caller-written PromQL expression reaches the metrics store
     * (ADR-0051). It cannot read anything but this app's series: the store applies <code>
     * {job="tenant-apps",namespace=…,container_app=…}</code> to every selector of the query.
     * Malformed PromQL is a 400 carrying the store's message.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param customMetricsQueryRequest the request body
     * @return the response body
     */
    public CustomMetricsQueryResponse customMetricsQueryContainerApp(
            final UUID organizationId,
            final UUID appId,
            final CustomMetricsQueryRequest customMetricsQueryRequest) {
        return customMetricsQueryContainerApp(
                organizationId, appId, customMetricsQueryRequest, RequestOptions.none());
    }

    /**
     * Run a PromQL query over a container app's own custom metrics.
     *
     * <p>This is the one place a caller-written PromQL expression reaches the metrics store
     * (ADR-0051). It cannot read anything but this app's series: the store applies <code>
     * {job="tenant-apps",namespace=…,container_app=…}</code> to every selector of the query.
     * Malformed PromQL is a 400 carrying the store's message.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param customMetricsQueryRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CustomMetricsQueryResponse customMetricsQueryContainerApp(
            final UUID organizationId,
            final UUID appId,
            final CustomMetricsQueryRequest customMetricsQueryRequest,
            final RequestOptions requestOptions) {
        return exchangeCustomMetricsQueryContainerApp(
                        organizationId, appId, customMetricsQueryRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CustomMetricsQueryResponse>
            exchangeCustomMetricsQueryContainerApp(
                    final UUID organizationId,
                    final UUID appId,
                    final CustomMetricsQueryRequest customMetricsQueryRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
        Objects.requireNonNull(customMetricsQueryRequest, "body");
        HttpUrl url =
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
                        .addPathSegments("monitoring/container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("custom-metrics/query")
                        .build();
        return client.call("POST", url)
                .json(customMetricsQueryRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "401", "403", "404")
                .options(requestOptions)
                .returning(CustomMetricsQueryResponse.class);
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listContainerAppLogs(final UUID organizationId, final UUID appId) {
        return listContainerAppLogs(
                organizationId,
                appId,
                MonitoringListContainerAppLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listContainerAppLogs(
            final UUID organizationId,
            final UUID appId,
            final MonitoringListContainerAppLogsOptions options) {
        return listContainerAppLogs(organizationId, appId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listContainerAppLogs(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return listContainerAppLogs(
                organizationId,
                appId,
                MonitoringListContainerAppLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listContainerAppLogs(
            final UUID organizationId,
            final UUID appId,
            final MonitoringListContainerAppLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListContainerAppLogs(organizationId, appId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListContainerAppLogs(
            final UUID organizationId,
            final UUID appId,
            final MonitoringListContainerAppLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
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
                        .addPathSegments("monitoring/container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /**
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body
     */
    public ResourceMetricsResponse listContainerAppMetrics(
            final UUID organizationId, final UUID appId) {
        return listContainerAppMetrics(
                organizationId,
                appId,
                MonitoringListContainerAppMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceMetricsResponse listContainerAppMetrics(
            final UUID organizationId,
            final UUID appId,
            final MonitoringListContainerAppMetricsOptions options) {
        return listContainerAppMetrics(organizationId, appId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listContainerAppMetrics(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return listContainerAppMetrics(
                organizationId,
                appId,
                MonitoringListContainerAppMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listContainerAppMetrics(
            final UUID organizationId,
            final UUID appId,
            final MonitoringListContainerAppMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListContainerAppMetrics(organizationId, appId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListContainerAppMetrics(
            final UUID organizationId,
            final UUID appId,
            final MonitoringListContainerAppMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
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
                        .addPathSegments("monitoring/container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("metrics");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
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
     * @return the response body
     */
    public ContainerAppVolumesResponse listContainerAppVolumes(
            final UUID organizationId, final UUID appId) {
        return listContainerAppVolumes(organizationId, appId, RequestOptions.none());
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
     * @return the response body
     */
    public ContainerAppVolumesResponse listContainerAppVolumes(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return exchangeListContainerAppVolumes(organizationId, appId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ContainerAppVolumesResponse> exchangeListContainerAppVolumes(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(appId, "app_id");
        HttpUrl url =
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
                        .addPathSegments("monitoring/container-apps")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "app_id",
                                        Utils.encodePathParam("app_id", appId, "simple", false)))
                        .addPathSegments("volumes")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ContainerAppVolumesResponse.class);
    }

    /**
     * Get historical logs for a Trino data dock (its whole dedicated namespace).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listDataDockLogs(final UUID organizationId, final UUID dataDockId) {
        return listDataDockLogs(
                organizationId,
                dataDockId,
                MonitoringListDataDockLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a Trino data dock (its whole dedicated namespace).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listDataDockLogs(
            final UUID organizationId,
            final UUID dataDockId,
            final MonitoringListDataDockLogsOptions options) {
        return listDataDockLogs(organizationId, dataDockId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a Trino data dock (its whole dedicated namespace).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listDataDockLogs(
            final UUID organizationId, final UUID dataDockId, final RequestOptions requestOptions) {
        return listDataDockLogs(
                organizationId,
                dataDockId,
                MonitoringListDataDockLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a Trino data dock (its whole dedicated namespace).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listDataDockLogs(
            final UUID organizationId,
            final UUID dataDockId,
            final MonitoringListDataDockLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDataDockLogs(organizationId, dataDockId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListDataDockLogs(
            final UUID organizationId,
            final UUID dataDockId,
            final MonitoringListDataDockLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(dataDockId, "data_dock_id");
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
                        .addPathSegments("monitoring/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /**
     * Get metrics for a Trino data dock.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body
     */
    public ResourceMetricsResponse listDataDockMetrics(
            final UUID organizationId, final UUID dataDockId) {
        return listDataDockMetrics(
                organizationId,
                dataDockId,
                MonitoringListDataDockMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a Trino data dock.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceMetricsResponse listDataDockMetrics(
            final UUID organizationId,
            final UUID dataDockId,
            final MonitoringListDataDockMetricsOptions options) {
        return listDataDockMetrics(organizationId, dataDockId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a Trino data dock.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listDataDockMetrics(
            final UUID organizationId, final UUID dataDockId, final RequestOptions requestOptions) {
        return listDataDockMetrics(
                organizationId,
                dataDockId,
                MonitoringListDataDockMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a Trino data dock.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listDataDockMetrics(
            final UUID organizationId,
            final UUID dataDockId,
            final MonitoringListDataDockMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDataDockMetrics(organizationId, dataDockId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListDataDockMetrics(
            final UUID organizationId,
            final UUID dataDockId,
            final MonitoringListDataDockMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(dataDockId, "data_dock_id");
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
                        .addPathSegments("monitoring/data-docks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_dock_id",
                                        Utils.encodePathParam(
                                                "data_dock_id", dataDockId, "simple", false)))
                        .addPathSegments("metrics");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
    }

    /**
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listDevWorkstationLogs(
            final UUID organizationId, final UUID workstationId) {
        return listDevWorkstationLogs(
                organizationId,
                workstationId,
                MonitoringListDevWorkstationLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listDevWorkstationLogs(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringListDevWorkstationLogsOptions options) {
        return listDevWorkstationLogs(
                organizationId, workstationId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listDevWorkstationLogs(
            final UUID organizationId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        return listDevWorkstationLogs(
                organizationId,
                workstationId,
                MonitoringListDevWorkstationLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listDevWorkstationLogs(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringListDevWorkstationLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDevWorkstationLogs(
                        organizationId, workstationId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListDevWorkstationLogs(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringListDevWorkstationLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(workstationId, "workstation_id");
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
                        .addPathSegments("monitoring/dev-workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "workstation_id",
                                        Utils.encodePathParam(
                                                "workstation_id", workstationId, "simple", false)))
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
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
     * @return the response body
     */
    public ResourceMetricsResponse listDevWorkstationMetrics(
            final UUID organizationId, final UUID workstationId) {
        return listDevWorkstationMetrics(
                organizationId,
                workstationId,
                MonitoringListDevWorkstationMetricsOptions.none(),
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
     * @return the response body
     */
    public ResourceMetricsResponse listDevWorkstationMetrics(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringListDevWorkstationMetricsOptions options) {
        return listDevWorkstationMetrics(
                organizationId, workstationId, options, RequestOptions.none());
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
     * @return the response body
     */
    public ResourceMetricsResponse listDevWorkstationMetrics(
            final UUID organizationId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        return listDevWorkstationMetrics(
                organizationId,
                workstationId,
                MonitoringListDevWorkstationMetricsOptions.none(),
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
     * @return the response body
     */
    public ResourceMetricsResponse listDevWorkstationMetrics(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringListDevWorkstationMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDevWorkstationMetrics(
                        organizationId, workstationId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListDevWorkstationMetrics(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringListDevWorkstationMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(workstationId, "workstation_id");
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
                        .addPathSegments("monitoring/dev-workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "workstation_id",
                                        Utils.encodePathParam(
                                                "workstation_id", workstationId, "simple", false)))
                        .addPathSegments("metrics");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
    }

    /**
     * Report on the latest template-setup-script run of a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @return the response body
     */
    public DevWorkstationSetupReportResponse retrieveDevWorkstationSetupReport(
            final UUID organizationId, final UUID workstationId) {
        return retrieveDevWorkstationSetupReport(
                organizationId, workstationId, RequestOptions.none());
    }

    /**
     * Report on the latest template-setup-script run of a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public DevWorkstationSetupReportResponse retrieveDevWorkstationSetupReport(
            final UUID organizationId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveDevWorkstationSetupReport(
                        organizationId, workstationId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<DevWorkstationSetupReportResponse>
            exchangeRetrieveDevWorkstationSetupReport(
                    final UUID organizationId,
                    final UUID workstationId,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(workstationId, "workstation_id");
        HttpUrl url =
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
                        .addPathSegments("monitoring/dev-workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "workstation_id",
                                        Utils.encodePathParam(
                                                "workstation_id", workstationId, "simple", false)))
                        .addPathSegments("setup-report")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(DevWorkstationSetupReportResponse.class);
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
    public GithubRunnerPoolEgressFlowsResponse listHarborGithubRunnerEgressFlows(
            final UUID organizationId, final UUID harborId, final String name) {
        return listHarborGithubRunnerEgressFlows(
                organizationId,
                harborId,
                name,
                MonitoringListHarborGithubRunnerEgressFlowsOptions.none(),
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
    public GithubRunnerPoolEgressFlowsResponse listHarborGithubRunnerEgressFlows(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringListHarborGithubRunnerEgressFlowsOptions options) {
        return listHarborGithubRunnerEgressFlows(
                organizationId, harborId, name, options, RequestOptions.none());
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
    public GithubRunnerPoolEgressFlowsResponse listHarborGithubRunnerEgressFlows(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return listHarborGithubRunnerEgressFlows(
                organizationId,
                harborId,
                name,
                MonitoringListHarborGithubRunnerEgressFlowsOptions.none(),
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
    public GithubRunnerPoolEgressFlowsResponse listHarborGithubRunnerEgressFlows(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringListHarborGithubRunnerEgressFlowsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListHarborGithubRunnerEgressFlows(
                        organizationId, harborId, name, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<GithubRunnerPoolEgressFlowsResponse>
            exchangeListHarborGithubRunnerEgressFlows(
                    final UUID organizationId,
                    final UUID harborId,
                    final String name,
                    final MonitoringListHarborGithubRunnerEgressFlowsOptions options,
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
    public ResourceLogsResponse listHarborGithubRunnerLogs(
            final UUID organizationId, final UUID harborId, final String name) {
        return listHarborGithubRunnerLogs(
                organizationId,
                harborId,
                name,
                MonitoringListHarborGithubRunnerLogsOptions.none(),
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
    public ResourceLogsResponse listHarborGithubRunnerLogs(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringListHarborGithubRunnerLogsOptions options) {
        return listHarborGithubRunnerLogs(
                organizationId, harborId, name, options, RequestOptions.none());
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
    public ResourceLogsResponse listHarborGithubRunnerLogs(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return listHarborGithubRunnerLogs(
                organizationId,
                harborId,
                name,
                MonitoringListHarborGithubRunnerLogsOptions.none(),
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
    public ResourceLogsResponse listHarborGithubRunnerLogs(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringListHarborGithubRunnerLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListHarborGithubRunnerLogs(
                        organizationId, harborId, name, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListHarborGithubRunnerLogs(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringListHarborGithubRunnerLogsOptions options,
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
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "500")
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
    public ResourceMetricsResponse listHarborGithubRunnerMetrics(
            final UUID organizationId, final UUID harborId, final String name) {
        return listHarborGithubRunnerMetrics(
                organizationId,
                harborId,
                name,
                MonitoringListHarborGithubRunnerMetricsOptions.none(),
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
    public ResourceMetricsResponse listHarborGithubRunnerMetrics(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringListHarborGithubRunnerMetricsOptions options) {
        return listHarborGithubRunnerMetrics(
                organizationId, harborId, name, options, RequestOptions.none());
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
    public ResourceMetricsResponse listHarborGithubRunnerMetrics(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final RequestOptions requestOptions) {
        return listHarborGithubRunnerMetrics(
                organizationId,
                harborId,
                name,
                MonitoringListHarborGithubRunnerMetricsOptions.none(),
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
    public ResourceMetricsResponse listHarborGithubRunnerMetrics(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringListHarborGithubRunnerMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListHarborGithubRunnerMetrics(
                        organizationId, harborId, name, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListHarborGithubRunnerMetrics(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringListHarborGithubRunnerMetricsOptions options,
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

    /**
     * Get historical logs for a Valkey cache (HfKeyValueCache).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listHfKeyValueCachLogs(
            final UUID organizationId, final UUID cacheId) {
        return listHfKeyValueCachLogs(
                organizationId,
                cacheId,
                MonitoringListHfKeyValueCachLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a Valkey cache (HfKeyValueCache).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listHfKeyValueCachLogs(
            final UUID organizationId,
            final UUID cacheId,
            final MonitoringListHfKeyValueCachLogsOptions options) {
        return listHfKeyValueCachLogs(organizationId, cacheId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a Valkey cache (HfKeyValueCache).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listHfKeyValueCachLogs(
            final UUID organizationId, final UUID cacheId, final RequestOptions requestOptions) {
        return listHfKeyValueCachLogs(
                organizationId,
                cacheId,
                MonitoringListHfKeyValueCachLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a Valkey cache (HfKeyValueCache).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listHfKeyValueCachLogs(
            final UUID organizationId,
            final UUID cacheId,
            final MonitoringListHfKeyValueCachLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListHfKeyValueCachLogs(organizationId, cacheId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListHfKeyValueCachLogs(
            final UUID organizationId,
            final UUID cacheId,
            final MonitoringListHfKeyValueCachLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(cacheId, "cache_id");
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
                        .addPathSegments("monitoring/hf-key-value-caches")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "cache_id",
                                        Utils.encodePathParam(
                                                "cache_id", cacheId, "simple", false)))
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /**
     * Get metrics for a Valkey cache (HfKeyValueCache).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @return the response body
     */
    public ResourceMetricsResponse listHfKeyValueCachMetrics(
            final UUID organizationId, final UUID cacheId) {
        return listHfKeyValueCachMetrics(
                organizationId,
                cacheId,
                MonitoringListHfKeyValueCachMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a Valkey cache (HfKeyValueCache).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceMetricsResponse listHfKeyValueCachMetrics(
            final UUID organizationId,
            final UUID cacheId,
            final MonitoringListHfKeyValueCachMetricsOptions options) {
        return listHfKeyValueCachMetrics(organizationId, cacheId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a Valkey cache (HfKeyValueCache).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listHfKeyValueCachMetrics(
            final UUID organizationId, final UUID cacheId, final RequestOptions requestOptions) {
        return listHfKeyValueCachMetrics(
                organizationId,
                cacheId,
                MonitoringListHfKeyValueCachMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a Valkey cache (HfKeyValueCache).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listHfKeyValueCachMetrics(
            final UUID organizationId,
            final UUID cacheId,
            final MonitoringListHfKeyValueCachMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListHfKeyValueCachMetrics(organizationId, cacheId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListHfKeyValueCachMetrics(
            final UUID organizationId,
            final UUID cacheId,
            final MonitoringListHfKeyValueCachMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(cacheId, "cache_id");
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
                        .addPathSegments("monitoring/hf-key-value-caches")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "cache_id",
                                        Utils.encodePathParam(
                                                "cache_id", cacheId, "simple", false)))
                        .addPathSegments("metrics");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
    }

    /**
     * Get historical logs for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listKafkaServiceLogs(
            final UUID organizationId, final UUID kafkaServiceId) {
        return listKafkaServiceLogs(
                organizationId,
                kafkaServiceId,
                MonitoringListKafkaServiceLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listKafkaServiceLogs(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final MonitoringListKafkaServiceLogsOptions options) {
        return listKafkaServiceLogs(organizationId, kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listKafkaServiceLogs(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final RequestOptions requestOptions) {
        return listKafkaServiceLogs(
                organizationId,
                kafkaServiceId,
                MonitoringListKafkaServiceLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get historical logs for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listKafkaServiceLogs(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final MonitoringListKafkaServiceLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListKafkaServiceLogs(organizationId, kafkaServiceId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListKafkaServiceLogs(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final MonitoringListKafkaServiceLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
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
                        .addPathSegments("monitoring/kafka-services")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kafka_service_id",
                                        Utils.encodePathParam(
                                                "kafka_service_id",
                                                kafkaServiceId,
                                                "simple",
                                                false)))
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /**
     * Get metrics for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body
     */
    public ResourceMetricsResponse listKafkaServiceMetrics(
            final UUID organizationId, final UUID kafkaServiceId) {
        return listKafkaServiceMetrics(
                organizationId,
                kafkaServiceId,
                MonitoringListKafkaServiceMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceMetricsResponse listKafkaServiceMetrics(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final MonitoringListKafkaServiceMetricsOptions options) {
        return listKafkaServiceMetrics(
                organizationId, kafkaServiceId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listKafkaServiceMetrics(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final RequestOptions requestOptions) {
        return listKafkaServiceMetrics(
                organizationId,
                kafkaServiceId,
                MonitoringListKafkaServiceMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listKafkaServiceMetrics(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final MonitoringListKafkaServiceMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListKafkaServiceMetrics(
                        organizationId, kafkaServiceId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListKafkaServiceMetrics(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final MonitoringListKafkaServiceMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(kafkaServiceId, "kafka_service_id");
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
                        .addPathSegments("monitoring/kafka-services")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "kafka_service_id",
                                        Utils.encodePathParam(
                                                "kafka_service_id",
                                                kafkaServiceId,
                                                "simple",
                                                false)))
                        .addPathSegments("metrics");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
    }

    /**
     * Get org-level logs across all of the organization's namespaces.
     *
     * <p>Restricted to organization editors/admins: viewers keep the per-resource logs tabs, but
     * the org-wide view spans every namespace (including the CNPG pods) and is refused outright for
     * non-editors instead of redacted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listLogs(final UUID organizationId) {
        return listLogs(organizationId, MonitoringListLogsOptions.none(), RequestOptions.none());
    }

    /**
     * Get org-level logs across all of the organization's namespaces.
     *
     * <p>Restricted to organization editors/admins: viewers keep the per-resource logs tabs, but
     * the org-wide view spans every namespace (including the CNPG pods) and is refused outright for
     * non-editors instead of redacted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId, final MonitoringListLogsOptions options) {
        return listLogs(organizationId, options, RequestOptions.none());
    }

    /**
     * Get org-level logs across all of the organization's namespaces.
     *
     * <p>Restricted to organization editors/admins: viewers keep the per-resource logs tabs, but
     * the org-wide view spans every namespace (including the CNPG pods) and is refused outright for
     * non-editors instead of redacted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listLogs(organizationId, MonitoringListLogsOptions.none(), requestOptions);
    }

    /**
     * Get org-level logs across all of the organization's namespaces.
     *
     * <p>Restricted to organization editors/admins: viewers keep the per-resource logs tabs, but
     * the org-wide view spans every namespace (including the CNPG pods) and is refused outright for
     * non-editors instead of redacted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listLogs(
            final UUID organizationId,
            final MonitoringListLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListLogs(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListLogs(
            final UUID organizationId,
            final MonitoringListLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("monitoring/logs");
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /**
     * Get historical logs for a managed PostgreSQL instance.
     *
     * <p>Sensitive-line parity with the live SSE path: non-editor members get the same <code>
     * is_sensitive_postgres_log</code> redaction the streaming endpoint applies.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listManagedPostgresqlLogs(
            final UUID organizationId, final UUID instanceId) {
        return listManagedPostgresqlLogs(
                organizationId,
                instanceId,
                MonitoringListManagedPostgresqlLogsOptions.none(),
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
     * @return the response body
     */
    public ResourceLogsResponse listManagedPostgresqlLogs(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListManagedPostgresqlLogsOptions options) {
        return listManagedPostgresqlLogs(
                organizationId, instanceId, options, RequestOptions.none());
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
     * @return the response body
     */
    public ResourceLogsResponse listManagedPostgresqlLogs(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return listManagedPostgresqlLogs(
                organizationId,
                instanceId,
                MonitoringListManagedPostgresqlLogsOptions.none(),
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
     * @return the response body
     */
    public ResourceLogsResponse listManagedPostgresqlLogs(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListManagedPostgresqlLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListManagedPostgresqlLogs(
                        organizationId, instanceId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListManagedPostgresqlLogs(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListManagedPostgresqlLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("monitoring/managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /**
     * Get metrics for a managed PostgreSQL instance.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body
     */
    public ResourceMetricsResponse listManagedPostgresqlMetrics(
            final UUID organizationId, final UUID instanceId) {
        return listManagedPostgresqlMetrics(
                organizationId,
                instanceId,
                MonitoringListManagedPostgresqlMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a managed PostgreSQL instance.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceMetricsResponse listManagedPostgresqlMetrics(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListManagedPostgresqlMetricsOptions options) {
        return listManagedPostgresqlMetrics(
                organizationId, instanceId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a managed PostgreSQL instance.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listManagedPostgresqlMetrics(
            final UUID organizationId, final UUID instanceId, final RequestOptions requestOptions) {
        return listManagedPostgresqlMetrics(
                organizationId,
                instanceId,
                MonitoringListManagedPostgresqlMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a managed PostgreSQL instance.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listManagedPostgresqlMetrics(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListManagedPostgresqlMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListManagedPostgresqlMetrics(
                        organizationId, instanceId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListManagedPostgresqlMetrics(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListManagedPostgresqlMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(instanceId, "instance_id");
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
                        .addPathSegments("monitoring/managed-postgresqls")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "instance_id",
                                        Utils.encodePathParam(
                                                "instance_id", instanceId, "simple", false)))
                        .addPathSegments("metrics");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
    }

    /**
     * Get historical logs for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listModelServingLogs(final UUID organizationId, final String name) {
        return listModelServingLogs(
                organizationId,
                name,
                MonitoringListModelServingLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get historical logs for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listModelServingLogs(
            final UUID organizationId,
            final String name,
            final MonitoringListModelServingLogsOptions options) {
        return listModelServingLogs(organizationId, name, options, RequestOptions.none());
    }

    /**
     * Get historical logs for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listModelServingLogs(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return listModelServingLogs(
                organizationId, name, MonitoringListModelServingLogsOptions.none(), requestOptions);
    }

    /**
     * Get historical logs for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listModelServingLogs(
            final UUID organizationId,
            final String name,
            final MonitoringListModelServingLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListModelServingLogs(organizationId, name, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListModelServingLogs(
            final UUID organizationId,
            final String name,
            final MonitoringListModelServingLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("monitoring/model-servings")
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /**
     * Get metrics for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body
     */
    public ResourceMetricsResponse listModelServingMetrics(
            final UUID organizationId, final String name) {
        return listModelServingMetrics(
                organizationId,
                name,
                MonitoringListModelServingMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceMetricsResponse listModelServingMetrics(
            final UUID organizationId,
            final String name,
            final MonitoringListModelServingMetricsOptions options) {
        return listModelServingMetrics(organizationId, name, options, RequestOptions.none());
    }

    /**
     * Get metrics for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listModelServingMetrics(
            final UUID organizationId, final String name, final RequestOptions requestOptions) {
        return listModelServingMetrics(
                organizationId,
                name,
                MonitoringListModelServingMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listModelServingMetrics(
            final UUID organizationId,
            final String name,
            final MonitoringListModelServingMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListModelServingMetrics(organizationId, name, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListModelServingMetrics(
            final UUID organizationId,
            final String name,
            final MonitoringListModelServingMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("monitoring/model-servings")
                        .addPathSegment(Utils.pathSegment("name", name))
                        .addPathSegments("metrics");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
    }

    /**
     * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
     * already deleted) and its cleanup Job.
     *
     * <p>A run whose head has not been scheduled yet (no task namespace on its CR) answers **200
     * with an empty entry list**, so the Logs tab shows its empty state instead of an error while
     * the run is queued.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listNextflowRunLogs(
            final UUID organizationId, final UUID nextflowId, final UUID runId) {
        return listNextflowRunLogs(
                organizationId,
                nextflowId,
                runId,
                MonitoringListNextflowRunLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
     * already deleted) and its cleanup Job.
     *
     * <p>A run whose head has not been scheduled yet (no task namespace on its CR) answers **200
     * with an empty entry list**, so the Logs tab shows its empty state instead of an error while
     * the run is queued.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listNextflowRunLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final MonitoringListNextflowRunLogsOptions options) {
        return listNextflowRunLogs(
                organizationId, nextflowId, runId, options, RequestOptions.none());
    }

    /**
     * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
     * already deleted) and its cleanup Job.
     *
     * <p>A run whose head has not been scheduled yet (no task namespace on its CR) answers **200
     * with an empty entry list**, so the Logs tab shows its empty state instead of an error while
     * the run is queued.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listNextflowRunLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return listNextflowRunLogs(
                organizationId,
                nextflowId,
                runId,
                MonitoringListNextflowRunLogsOptions.none(),
                requestOptions);
    }

    /**
     * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
     * already deleted) and its cleanup Job.
     *
     * <p>A run whose head has not been scheduled yet (no task namespace on its CR) answers **200
     * with an empty entry list**, so the Logs tab shows its empty state instead of an error while
     * the run is queued.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listNextflowRunLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final MonitoringListNextflowRunLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListNextflowRunLogs(
                        organizationId, nextflowId, runId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListNextflowRunLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final MonitoringListNextflowRunLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(nextflowId, "nextflow_id");
        Objects.requireNonNull(runId, "run_id");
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
                        .addPathSegments("monitoring/nextflows")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "nextflow_id",
                                        Utils.encodePathParam(
                                                "nextflow_id", nextflowId, "simple", false)))
                        .addPathSegments("runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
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
        NextflowPodRole value11 = options.role().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("role", Utils.serializeQueryParam(value11));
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
                .returning(ResourceLogsResponse.class);
    }

    /**
     * Get org-level monitoring overview.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public ResourceMetricsResponse retrieveOverview(final UUID organizationId) {
        return retrieveOverview(
                organizationId, MonitoringRetrieveOverviewOptions.none(), RequestOptions.none());
    }

    /**
     * Get org-level monitoring overview.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceMetricsResponse retrieveOverview(
            final UUID organizationId, final MonitoringRetrieveOverviewOptions options) {
        return retrieveOverview(organizationId, options, RequestOptions.none());
    }

    /**
     * Get org-level monitoring overview.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse retrieveOverview(
            final UUID organizationId, final RequestOptions requestOptions) {
        return retrieveOverview(
                organizationId, MonitoringRetrieveOverviewOptions.none(), requestOptions);
    }

    /**
     * Get org-level monitoring overview.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse retrieveOverview(
            final UUID organizationId,
            final MonitoringRetrieveOverviewOptions options,
            final RequestOptions requestOptions) {
        return exchangeRetrieveOverview(organizationId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeRetrieveOverview(
            final UUID organizationId,
            final MonitoringRetrieveOverviewOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("monitoring/overview");
        MetricsRange value1 = options.range().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("range", Utils.serializeQueryParam(value1));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
         *
         * <p>One target covering several pods on purpose: an agent is a routing pod plus one per
         * capability, and a dashboard showing only the router would describe the part that does the
         * least. The series are named after the agent and its capabilities rather than after pods,
         * so the legend reads like the Capabilities tab.
         *
         * <p>There is deliberately no matching <code>/logs</code> route: an agent's log lines carry
         * the tool names, dispatch decisions and preamble fragments that are our machinery rather
         * than anything the person who owns the agent can act on.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param agentId the {@code agent_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listAiAgentMetrics(
                final UUID organizationId, final UUID agentId) {
            return listAiAgentMetrics(
                    organizationId,
                    agentId,
                    MonitoringListAiAgentMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
         *
         * <p>One target covering several pods on purpose: an agent is a routing pod plus one per
         * capability, and a dashboard showing only the router would describe the part that does the
         * least. The series are named after the agent and its capabilities rather than after pods,
         * so the legend reads like the Capabilities tab.
         *
         * <p>There is deliberately no matching <code>/logs</code> route: an agent's log lines carry
         * the tool names, dispatch decisions and preamble fragments that are our machinery rather
         * than anything the person who owns the agent can act on.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param agentId the {@code agent_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listAiAgentMetrics(
                final UUID organizationId,
                final UUID agentId,
                final MonitoringListAiAgentMetricsOptions options) {
            return listAiAgentMetrics(organizationId, agentId, options, RequestOptions.none());
        }

        /**
         * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
         *
         * <p>One target covering several pods on purpose: an agent is a routing pod plus one per
         * capability, and a dashboard showing only the router would describe the part that does the
         * least. The series are named after the agent and its capabilities rather than after pods,
         * so the legend reads like the Capabilities tab.
         *
         * <p>There is deliberately no matching <code>/logs</code> route: an agent's log lines carry
         * the tool names, dispatch decisions and preamble fragments that are our machinery rather
         * than anything the person who owns the agent can act on.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param agentId the {@code agent_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listAiAgentMetrics(
                final UUID organizationId,
                final UUID agentId,
                final RequestOptions requestOptions) {
            return listAiAgentMetrics(
                    organizationId,
                    agentId,
                    MonitoringListAiAgentMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for an AI agent — the routing pod and every capability it dispatches to.
         *
         * <p>One target covering several pods on purpose: an agent is a routing pod plus one per
         * capability, and a dashboard showing only the router would describe the part that does the
         * least. The series are named after the agent and its capabilities rather than after pods,
         * so the legend reads like the Capabilities tab.
         *
         * <p>There is deliberately no matching <code>/logs</code> route: an agent's log lines carry
         * the tool names, dispatch decisions and preamble fragments that are our machinery rather
         * than anything the person who owns the agent can act on.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param agentId the {@code agent_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listAiAgentMetrics(
                final UUID organizationId,
                final UUID agentId,
                final MonitoringListAiAgentMetricsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListAiAgentMetrics(organizationId, agentId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get historical logs for an Airflow environment's component pods
         * (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are out of scope —
         * see <code>MonitoringTarget::AirflowEnvironment</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listAirflowLogs(
                final UUID organizationId, final UUID instanceId) {
            return listAirflowLogs(
                    organizationId,
                    instanceId,
                    MonitoringListAirflowLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for an Airflow environment's component pods
         * (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are out of scope —
         * see <code>MonitoringTarget::AirflowEnvironment</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listAirflowLogs(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringListAirflowLogsOptions options) {
            return listAirflowLogs(organizationId, instanceId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for an Airflow environment's component pods
         * (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are out of scope —
         * see <code>MonitoringTarget::AirflowEnvironment</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listAirflowLogs(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return listAirflowLogs(
                    organizationId,
                    instanceId,
                    MonitoringListAirflowLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for an Airflow environment's component pods
         * (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are out of scope —
         * see <code>MonitoringTarget::AirflowEnvironment</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listAirflowLogs(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringListAirflowLogsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListAirflowLogs(organizationId, instanceId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted
         * to organization editors/admins — the per-event feed names who touched sensitive data
         * (mirrors <code>get_monitoring_logs</code>'s gate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BifrostEventsResponse> listBifrostEvents(final UUID organizationId) {
            return listBifrostEvents(
                    organizationId,
                    MonitoringListBifrostEventsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted
         * to organization editors/admins — the per-event feed names who touched sensitive data
         * (mirrors <code>get_monitoring_logs</code>'s gate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<BifrostEventsResponse> listBifrostEvents(
                final UUID organizationId, final MonitoringListBifrostEventsOptions options) {
            return listBifrostEvents(organizationId, options, RequestOptions.none());
        }

        /**
         * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted
         * to organization editors/admins — the per-event feed names who touched sensitive data
         * (mirrors <code>get_monitoring_logs</code>'s gate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BifrostEventsResponse> listBifrostEvents(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listBifrostEvents(
                    organizationId, MonitoringListBifrostEventsOptions.none(), requestOptions);
        }

        /**
         * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted
         * to organization editors/admins — the per-event feed names who touched sensitive data
         * (mirrors <code>get_monitoring_logs</code>'s gate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BifrostEventsResponse> listBifrostEvents(
                final UUID organizationId,
                final MonitoringListBifrostEventsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListBifrostEvents(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get Bifrost data-consumption KPI aggregates for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BifrostOverviewResponse> retrieveBifrostOverview(
                final UUID organizationId) {
            return retrieveBifrostOverview(
                    organizationId,
                    MonitoringRetrieveBifrostOverviewOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption KPI aggregates for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<BifrostOverviewResponse> retrieveBifrostOverview(
                final UUID organizationId, final MonitoringRetrieveBifrostOverviewOptions options) {
            return retrieveBifrostOverview(organizationId, options, RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption KPI aggregates for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BifrostOverviewResponse> retrieveBifrostOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveBifrostOverview(
                    organizationId,
                    MonitoringRetrieveBifrostOverviewOptions.none(),
                    requestOptions);
        }

        /**
         * Get Bifrost data-consumption KPI aggregates for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BifrostOverviewResponse> retrieveBifrostOverview(
                final UUID organizationId,
                final MonitoringRetrieveBifrostOverviewOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeRetrieveBifrostOverview(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get Bifrost data-consumption volume over time, broken down by protocol.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param metric the {@code metric} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTimeseriesResponse> listBifrostTimeseries(
                final UUID organizationId, final TimeseriesMetric metric) {
            return listBifrostTimeseries(
                    organizationId,
                    metric,
                    MonitoringListBifrostTimeseriesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption volume over time, broken down by protocol.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTimeseriesResponse> listBifrostTimeseries(
                final UUID organizationId,
                final TimeseriesMetric metric,
                final MonitoringListBifrostTimeseriesOptions options) {
            return listBifrostTimeseries(organizationId, metric, options, RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption volume over time, broken down by protocol.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTimeseriesResponse> listBifrostTimeseries(
                final UUID organizationId,
                final TimeseriesMetric metric,
                final RequestOptions requestOptions) {
            return listBifrostTimeseries(
                    organizationId,
                    metric,
                    MonitoringListBifrostTimeseriesOptions.none(),
                    requestOptions);
        }

        /**
         * Get Bifrost data-consumption volume over time, broken down by protocol.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param metric the {@code metric} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTimeseriesResponse> listBifrostTimeseries(
                final UUID organizationId,
                final TimeseriesMetric metric,
                final MonitoringListBifrostTimeseriesOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListBifrostTimeseries(organizationId, metric, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or
         * sensitivity tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events
         * carry no sensitivity tier — classification lives in Console/Vauban, not Bifrost): this
         * handler runs the <code>table</code> grouping and joins each table's tier from <code>
         * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
         * classification row as <code>"unclassified"</code> — never fabricated.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dimension the {@code dimension} required parameter
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTopResponse> retrieveBifrostTop(
                final UUID organizationId, final TopDimension dimension) {
            return retrieveBifrostTop(
                    organizationId,
                    dimension,
                    MonitoringRetrieveBifrostTopOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or
         * sensitivity tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events
         * carry no sensitivity tier — classification lives in Console/Vauban, not Bifrost): this
         * handler runs the <code>table</code> grouping and joins each table's tier from <code>
         * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
         * classification row as <code>"unclassified"</code> — never fabricated.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dimension the {@code dimension} required parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTopResponse> retrieveBifrostTop(
                final UUID organizationId,
                final TopDimension dimension,
                final MonitoringRetrieveBifrostTopOptions options) {
            return retrieveBifrostTop(organizationId, dimension, options, RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or
         * sensitivity tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events
         * carry no sensitivity tier — classification lives in Console/Vauban, not Bifrost): this
         * handler runs the <code>table</code> grouping and joins each table's tier from <code>
         * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
         * classification row as <code>"unclassified"</code> — never fabricated.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dimension the {@code dimension} required parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTopResponse> retrieveBifrostTop(
                final UUID organizationId,
                final TopDimension dimension,
                final RequestOptions requestOptions) {
            return retrieveBifrostTop(
                    organizationId,
                    dimension,
                    MonitoringRetrieveBifrostTopOptions.none(),
                    requestOptions);
        }

        /**
         * Get Bifrost data-consumption top-N breakdown by table, principal, protocol, or
         * sensitivity tier. <code>dimension=tier</code> is NOT a LogsQL grouping (Bifrost events
         * carry no sensitivity tier — classification lives in Console/Vauban, not Bifrost): this
         * handler runs the <code>table</code> grouping and joins each table's tier from <code>
         * table_classifications_service</code> at read time (ADR-0022), bucketing any table with no
         * classification row as <code>"unclassified"</code> — never fabricated.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dimension the {@code dimension} required parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BifrostTopResponse> retrieveBifrostTop(
                final UUID organizationId,
                final TopDimension dimension,
                final MonitoringRetrieveBifrostTopOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeRetrieveBifrostTop(organizationId, dimension, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listComputeDockLogs(
                final UUID organizationId, final UUID computeDockId) {
            return listComputeDockLogs(
                    organizationId,
                    computeDockId,
                    MonitoringListComputeDockLogsOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listComputeDockLogs(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringListComputeDockLogsOptions options) {
            return listComputeDockLogs(
                    organizationId, computeDockId, options, RequestOptions.none());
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listComputeDockLogs(
                final UUID organizationId,
                final UUID computeDockId,
                final RequestOptions requestOptions) {
            return listComputeDockLogs(
                    organizationId,
                    computeDockId,
                    MonitoringListComputeDockLogsOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listComputeDockLogs(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringListComputeDockLogsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListComputeDockLogs(
                            organizationId, computeDockId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listComputeDockMetrics(
                final UUID organizationId, final UUID computeDockId) {
            return listComputeDockMetrics(
                    organizationId,
                    computeDockId,
                    MonitoringListComputeDockMetricsOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listComputeDockMetrics(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringListComputeDockMetricsOptions options) {
            return listComputeDockMetrics(
                    organizationId, computeDockId, options, RequestOptions.none());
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listComputeDockMetrics(
                final UUID organizationId,
                final UUID computeDockId,
                final RequestOptions requestOptions) {
            return listComputeDockMetrics(
                    organizationId,
                    computeDockId,
                    MonitoringListComputeDockMetricsOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listComputeDockMetrics(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringListComputeDockMetricsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListComputeDockMetrics(
                            organizationId, computeDockId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * List the metric names a container app exposes.
         *
         * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
         * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or
         * has not been scraped in the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<CustomMetricNamesResponse> listContainerAppCustomMetricsNames(
                final UUID organizationId, final UUID appId) {
            return listContainerAppCustomMetricsNames(
                    organizationId,
                    appId,
                    MonitoringListContainerAppCustomMetricsNamesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * List the metric names a container app exposes.
         *
         * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
         * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or
         * has not been scraped in the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<CustomMetricNamesResponse> listContainerAppCustomMetricsNames(
                final UUID organizationId,
                final UUID appId,
                final MonitoringListContainerAppCustomMetricsNamesOptions options) {
            return listContainerAppCustomMetricsNames(
                    organizationId, appId, options, RequestOptions.none());
        }

        /**
         * List the metric names a container app exposes.
         *
         * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
         * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or
         * has not been scraped in the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomMetricNamesResponse> listContainerAppCustomMetricsNames(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return listContainerAppCustomMetricsNames(
                    organizationId,
                    appId,
                    MonitoringListContainerAppCustomMetricsNamesOptions.none(),
                    requestOptions);
        }

        /**
         * List the metric names a container app exposes.
         *
         * <p>Names come from the app's own <code>spec.metrics</code> endpoint, as collected by the
         * <code>tenant-apps</code> scrape job. Empty when the app declares no metrics endpoint or
         * has not been scraped in the window.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomMetricNamesResponse> listContainerAppCustomMetricsNames(
                final UUID organizationId,
                final UUID appId,
                final MonitoringListContainerAppCustomMetricsNamesOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListContainerAppCustomMetricsNames(
                            organizationId, appId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Run a PromQL query over a container app's own custom metrics.
         *
         * <p>This is the one place a caller-written PromQL expression reaches the metrics store
         * (ADR-0051). It cannot read anything but this app's series: the store applies <code>
         * {job="tenant-apps",namespace=…,container_app=…}</code> to every selector of the query.
         * Malformed PromQL is a 400 carrying the store's message.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param customMetricsQueryRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CustomMetricsQueryResponse> customMetricsQueryContainerApp(
                final UUID organizationId,
                final UUID appId,
                final CustomMetricsQueryRequest customMetricsQueryRequest) {
            return customMetricsQueryContainerApp(
                    organizationId, appId, customMetricsQueryRequest, RequestOptions.none());
        }

        /**
         * Run a PromQL query over a container app's own custom metrics.
         *
         * <p>This is the one place a caller-written PromQL expression reaches the metrics store
         * (ADR-0051). It cannot read anything but this app's series: the store applies <code>
         * {job="tenant-apps",namespace=…,container_app=…}</code> to every selector of the query.
         * Malformed PromQL is a 400 carrying the store's message.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param customMetricsQueryRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CustomMetricsQueryResponse> customMetricsQueryContainerApp(
                final UUID organizationId,
                final UUID appId,
                final CustomMetricsQueryRequest customMetricsQueryRequest,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeCustomMetricsQueryContainerApp(
                            organizationId, appId, customMetricsQueryRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listContainerAppLogs(
                final UUID organizationId, final UUID appId) {
            return listContainerAppLogs(
                    organizationId,
                    appId,
                    MonitoringListContainerAppLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listContainerAppLogs(
                final UUID organizationId,
                final UUID appId,
                final MonitoringListContainerAppLogsOptions options) {
            return listContainerAppLogs(organizationId, appId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listContainerAppLogs(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return listContainerAppLogs(
                    organizationId,
                    appId,
                    MonitoringListContainerAppLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listContainerAppLogs(
                final UUID organizationId,
                final UUID appId,
                final MonitoringListContainerAppLogsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListContainerAppLogs(organizationId, appId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listContainerAppMetrics(
                final UUID organizationId, final UUID appId) {
            return listContainerAppMetrics(
                    organizationId,
                    appId,
                    MonitoringListContainerAppMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listContainerAppMetrics(
                final UUID organizationId,
                final UUID appId,
                final MonitoringListContainerAppMetricsOptions options) {
            return listContainerAppMetrics(organizationId, appId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listContainerAppMetrics(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return listContainerAppMetrics(
                    organizationId,
                    appId,
                    MonitoringListContainerAppMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listContainerAppMetrics(
                final UUID organizationId,
                final UUID appId,
                final MonitoringListContainerAppMetricsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListContainerAppMetrics(organizationId, appId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppVolumesResponse> listContainerAppVolumes(
                final UUID organizationId, final UUID appId) {
            return listContainerAppVolumes(organizationId, appId, RequestOptions.none());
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
         * @return the status, headers and body
         */
        public ApiResponse<ContainerAppVolumesResponse> listContainerAppVolumes(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListContainerAppVolumes(organizationId, appId, requestOptions)
                    .sendRaw();
        }

        /**
         * Get historical logs for a Trino data dock (its whole dedicated namespace).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listDataDockLogs(
                final UUID organizationId, final UUID dataDockId) {
            return listDataDockLogs(
                    organizationId,
                    dataDockId,
                    MonitoringListDataDockLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a Trino data dock (its whole dedicated namespace).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listDataDockLogs(
                final UUID organizationId,
                final UUID dataDockId,
                final MonitoringListDataDockLogsOptions options) {
            return listDataDockLogs(organizationId, dataDockId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a Trino data dock (its whole dedicated namespace).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listDataDockLogs(
                final UUID organizationId,
                final UUID dataDockId,
                final RequestOptions requestOptions) {
            return listDataDockLogs(
                    organizationId,
                    dataDockId,
                    MonitoringListDataDockLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a Trino data dock (its whole dedicated namespace).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listDataDockLogs(
                final UUID organizationId,
                final UUID dataDockId,
                final MonitoringListDataDockLogsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListDataDockLogs(organizationId, dataDockId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get metrics for a Trino data dock.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listDataDockMetrics(
                final UUID organizationId, final UUID dataDockId) {
            return listDataDockMetrics(
                    organizationId,
                    dataDockId,
                    MonitoringListDataDockMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a Trino data dock.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listDataDockMetrics(
                final UUID organizationId,
                final UUID dataDockId,
                final MonitoringListDataDockMetricsOptions options) {
            return listDataDockMetrics(organizationId, dataDockId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a Trino data dock.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listDataDockMetrics(
                final UUID organizationId,
                final UUID dataDockId,
                final RequestOptions requestOptions) {
            return listDataDockMetrics(
                    organizationId,
                    dataDockId,
                    MonitoringListDataDockMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a Trino data dock.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listDataDockMetrics(
                final UUID organizationId,
                final UUID dataDockId,
                final MonitoringListDataDockMetricsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListDataDockMetrics(
                            organizationId, dataDockId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listDevWorkstationLogs(
                final UUID organizationId, final UUID workstationId) {
            return listDevWorkstationLogs(
                    organizationId,
                    workstationId,
                    MonitoringListDevWorkstationLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listDevWorkstationLogs(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringListDevWorkstationLogsOptions options) {
            return listDevWorkstationLogs(
                    organizationId, workstationId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listDevWorkstationLogs(
                final UUID organizationId,
                final UUID workstationId,
                final RequestOptions requestOptions) {
            return listDevWorkstationLogs(
                    organizationId,
                    workstationId,
                    MonitoringListDevWorkstationLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listDevWorkstationLogs(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringListDevWorkstationLogsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListDevWorkstationLogs(
                            organizationId, workstationId, options, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listDevWorkstationMetrics(
                final UUID organizationId, final UUID workstationId) {
            return listDevWorkstationMetrics(
                    organizationId,
                    workstationId,
                    MonitoringListDevWorkstationMetricsOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listDevWorkstationMetrics(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringListDevWorkstationMetricsOptions options) {
            return listDevWorkstationMetrics(
                    organizationId, workstationId, options, RequestOptions.none());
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listDevWorkstationMetrics(
                final UUID organizationId,
                final UUID workstationId,
                final RequestOptions requestOptions) {
            return listDevWorkstationMetrics(
                    organizationId,
                    workstationId,
                    MonitoringListDevWorkstationMetricsOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listDevWorkstationMetrics(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringListDevWorkstationMetricsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListDevWorkstationMetrics(
                            organizationId, workstationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Report on the latest template-setup-script run of a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationSetupReportResponse> retrieveDevWorkstationSetupReport(
                final UUID organizationId, final UUID workstationId) {
            return retrieveDevWorkstationSetupReport(
                    organizationId, workstationId, RequestOptions.none());
        }

        /**
         * Report on the latest template-setup-script run of a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<DevWorkstationSetupReportResponse> retrieveDevWorkstationSetupReport(
                final UUID organizationId,
                final UUID workstationId,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeRetrieveDevWorkstationSetupReport(
                            organizationId, workstationId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<GithubRunnerPoolEgressFlowsResponse> listHarborGithubRunnerEgressFlows(
                final UUID organizationId, final UUID harborId, final String name) {
            return listHarborGithubRunnerEgressFlows(
                    organizationId,
                    harborId,
                    name,
                    MonitoringListHarborGithubRunnerEgressFlowsOptions.none(),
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
        public ApiResponse<GithubRunnerPoolEgressFlowsResponse> listHarborGithubRunnerEgressFlows(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringListHarborGithubRunnerEgressFlowsOptions options) {
            return listHarborGithubRunnerEgressFlows(
                    organizationId, harborId, name, options, RequestOptions.none());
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
        public ApiResponse<GithubRunnerPoolEgressFlowsResponse> listHarborGithubRunnerEgressFlows(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return listHarborGithubRunnerEgressFlows(
                    organizationId,
                    harborId,
                    name,
                    MonitoringListHarborGithubRunnerEgressFlowsOptions.none(),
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
        public ApiResponse<GithubRunnerPoolEgressFlowsResponse> listHarborGithubRunnerEgressFlows(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringListHarborGithubRunnerEgressFlowsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListHarborGithubRunnerEgressFlows(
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
        public ApiResponse<ResourceLogsResponse> listHarborGithubRunnerLogs(
                final UUID organizationId, final UUID harborId, final String name) {
            return listHarborGithubRunnerLogs(
                    organizationId,
                    harborId,
                    name,
                    MonitoringListHarborGithubRunnerLogsOptions.none(),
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
        public ApiResponse<ResourceLogsResponse> listHarborGithubRunnerLogs(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringListHarborGithubRunnerLogsOptions options) {
            return listHarborGithubRunnerLogs(
                    organizationId, harborId, name, options, RequestOptions.none());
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
        public ApiResponse<ResourceLogsResponse> listHarborGithubRunnerLogs(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return listHarborGithubRunnerLogs(
                    organizationId,
                    harborId,
                    name,
                    MonitoringListHarborGithubRunnerLogsOptions.none(),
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
        public ApiResponse<ResourceLogsResponse> listHarborGithubRunnerLogs(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringListHarborGithubRunnerLogsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListHarborGithubRunnerLogs(
                            organizationId, harborId, name, options, requestOptions)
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
        public ApiResponse<ResourceMetricsResponse> listHarborGithubRunnerMetrics(
                final UUID organizationId, final UUID harborId, final String name) {
            return listHarborGithubRunnerMetrics(
                    organizationId,
                    harborId,
                    name,
                    MonitoringListHarborGithubRunnerMetricsOptions.none(),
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
        public ApiResponse<ResourceMetricsResponse> listHarborGithubRunnerMetrics(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringListHarborGithubRunnerMetricsOptions options) {
            return listHarborGithubRunnerMetrics(
                    organizationId, harborId, name, options, RequestOptions.none());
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
        public ApiResponse<ResourceMetricsResponse> listHarborGithubRunnerMetrics(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final RequestOptions requestOptions) {
            return listHarborGithubRunnerMetrics(
                    organizationId,
                    harborId,
                    name,
                    MonitoringListHarborGithubRunnerMetricsOptions.none(),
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
        public ApiResponse<ResourceMetricsResponse> listHarborGithubRunnerMetrics(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringListHarborGithubRunnerMetricsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListHarborGithubRunnerMetrics(
                            organizationId, harborId, name, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get historical logs for a Valkey cache (HfKeyValueCache).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listHfKeyValueCachLogs(
                final UUID organizationId, final UUID cacheId) {
            return listHfKeyValueCachLogs(
                    organizationId,
                    cacheId,
                    MonitoringListHfKeyValueCachLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a Valkey cache (HfKeyValueCache).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listHfKeyValueCachLogs(
                final UUID organizationId,
                final UUID cacheId,
                final MonitoringListHfKeyValueCachLogsOptions options) {
            return listHfKeyValueCachLogs(organizationId, cacheId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a Valkey cache (HfKeyValueCache).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listHfKeyValueCachLogs(
                final UUID organizationId,
                final UUID cacheId,
                final RequestOptions requestOptions) {
            return listHfKeyValueCachLogs(
                    organizationId,
                    cacheId,
                    MonitoringListHfKeyValueCachLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a Valkey cache (HfKeyValueCache).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listHfKeyValueCachLogs(
                final UUID organizationId,
                final UUID cacheId,
                final MonitoringListHfKeyValueCachLogsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListHfKeyValueCachLogs(
                            organizationId, cacheId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get metrics for a Valkey cache (HfKeyValueCache).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listHfKeyValueCachMetrics(
                final UUID organizationId, final UUID cacheId) {
            return listHfKeyValueCachMetrics(
                    organizationId,
                    cacheId,
                    MonitoringListHfKeyValueCachMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a Valkey cache (HfKeyValueCache).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listHfKeyValueCachMetrics(
                final UUID organizationId,
                final UUID cacheId,
                final MonitoringListHfKeyValueCachMetricsOptions options) {
            return listHfKeyValueCachMetrics(
                    organizationId, cacheId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a Valkey cache (HfKeyValueCache).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listHfKeyValueCachMetrics(
                final UUID organizationId,
                final UUID cacheId,
                final RequestOptions requestOptions) {
            return listHfKeyValueCachMetrics(
                    organizationId,
                    cacheId,
                    MonitoringListHfKeyValueCachMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a Valkey cache (HfKeyValueCache).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listHfKeyValueCachMetrics(
                final UUID organizationId,
                final UUID cacheId,
                final MonitoringListHfKeyValueCachMetricsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListHfKeyValueCachMetrics(
                            organizationId, cacheId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get historical logs for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listKafkaServiceLogs(
                final UUID organizationId, final UUID kafkaServiceId) {
            return listKafkaServiceLogs(
                    organizationId,
                    kafkaServiceId,
                    MonitoringListKafkaServiceLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listKafkaServiceLogs(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final MonitoringListKafkaServiceLogsOptions options) {
            return listKafkaServiceLogs(
                    organizationId, kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listKafkaServiceLogs(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final RequestOptions requestOptions) {
            return listKafkaServiceLogs(
                    organizationId,
                    kafkaServiceId,
                    MonitoringListKafkaServiceLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listKafkaServiceLogs(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final MonitoringListKafkaServiceLogsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListKafkaServiceLogs(
                            organizationId, kafkaServiceId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get metrics for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listKafkaServiceMetrics(
                final UUID organizationId, final UUID kafkaServiceId) {
            return listKafkaServiceMetrics(
                    organizationId,
                    kafkaServiceId,
                    MonitoringListKafkaServiceMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listKafkaServiceMetrics(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final MonitoringListKafkaServiceMetricsOptions options) {
            return listKafkaServiceMetrics(
                    organizationId, kafkaServiceId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listKafkaServiceMetrics(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final RequestOptions requestOptions) {
            return listKafkaServiceMetrics(
                    organizationId,
                    kafkaServiceId,
                    MonitoringListKafkaServiceMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listKafkaServiceMetrics(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final MonitoringListKafkaServiceMetricsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListKafkaServiceMetrics(
                            organizationId, kafkaServiceId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get org-level logs across all of the organization's namespaces.
         *
         * <p>Restricted to organization editors/admins: viewers keep the per-resource logs tabs,
         * but the org-wide view spans every namespace (including the CNPG pods) and is refused
         * outright for non-editors instead of redacted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(final UUID organizationId) {
            return listLogs(
                    organizationId, MonitoringListLogsOptions.none(), RequestOptions.none());
        }

        /**
         * Get org-level logs across all of the organization's namespaces.
         *
         * <p>Restricted to organization editors/admins: viewers keep the per-resource logs tabs,
         * but the org-wide view spans every namespace (including the CNPG pods) and is refused
         * outright for non-editors instead of redacted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId, final MonitoringListLogsOptions options) {
            return listLogs(organizationId, options, RequestOptions.none());
        }

        /**
         * Get org-level logs across all of the organization's namespaces.
         *
         * <p>Restricted to organization editors/admins: viewers keep the per-resource logs tabs,
         * but the org-wide view spans every namespace (including the CNPG pods) and is refused
         * outright for non-editors instead of redacted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId, final RequestOptions requestOptions) {
            return listLogs(organizationId, MonitoringListLogsOptions.none(), requestOptions);
        }

        /**
         * Get org-level logs across all of the organization's namespaces.
         *
         * <p>Restricted to organization editors/admins: viewers keep the per-resource logs tabs,
         * but the org-wide view spans every namespace (including the CNPG pods) and is refused
         * outright for non-editors instead of redacted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID organizationId,
                final MonitoringListLogsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListLogs(organizationId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get historical logs for a managed PostgreSQL instance.
         *
         * <p>Sensitive-line parity with the live SSE path: non-editor members get the same <code>
         * is_sensitive_postgres_log</code> redaction the streaming endpoint applies.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listManagedPostgresqlLogs(
                final UUID organizationId, final UUID instanceId) {
            return listManagedPostgresqlLogs(
                    organizationId,
                    instanceId,
                    MonitoringListManagedPostgresqlLogsOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listManagedPostgresqlLogs(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringListManagedPostgresqlLogsOptions options) {
            return listManagedPostgresqlLogs(
                    organizationId, instanceId, options, RequestOptions.none());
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listManagedPostgresqlLogs(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return listManagedPostgresqlLogs(
                    organizationId,
                    instanceId,
                    MonitoringListManagedPostgresqlLogsOptions.none(),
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
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listManagedPostgresqlLogs(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringListManagedPostgresqlLogsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListManagedPostgresqlLogs(
                            organizationId, instanceId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get metrics for a managed PostgreSQL instance.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listManagedPostgresqlMetrics(
                final UUID organizationId, final UUID instanceId) {
            return listManagedPostgresqlMetrics(
                    organizationId,
                    instanceId,
                    MonitoringListManagedPostgresqlMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a managed PostgreSQL instance.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listManagedPostgresqlMetrics(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringListManagedPostgresqlMetricsOptions options) {
            return listManagedPostgresqlMetrics(
                    organizationId, instanceId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a managed PostgreSQL instance.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listManagedPostgresqlMetrics(
                final UUID organizationId,
                final UUID instanceId,
                final RequestOptions requestOptions) {
            return listManagedPostgresqlMetrics(
                    organizationId,
                    instanceId,
                    MonitoringListManagedPostgresqlMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a managed PostgreSQL instance.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listManagedPostgresqlMetrics(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringListManagedPostgresqlMetricsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListManagedPostgresqlMetrics(
                            organizationId, instanceId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get historical logs for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listModelServingLogs(
                final UUID organizationId, final String name) {
            return listModelServingLogs(
                    organizationId,
                    name,
                    MonitoringListModelServingLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get historical logs for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listModelServingLogs(
                final UUID organizationId,
                final String name,
                final MonitoringListModelServingLogsOptions options) {
            return listModelServingLogs(organizationId, name, options, RequestOptions.none());
        }

        /**
         * Get historical logs for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listModelServingLogs(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return listModelServingLogs(
                    organizationId,
                    name,
                    MonitoringListModelServingLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get historical logs for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listModelServingLogs(
                final UUID organizationId,
                final String name,
                final MonitoringListModelServingLogsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListModelServingLogs(organizationId, name, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get metrics for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listModelServingMetrics(
                final UUID organizationId, final String name) {
            return listModelServingMetrics(
                    organizationId,
                    name,
                    MonitoringListModelServingMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listModelServingMetrics(
                final UUID organizationId,
                final String name,
                final MonitoringListModelServingMetricsOptions options) {
            return listModelServingMetrics(organizationId, name, options, RequestOptions.none());
        }

        /**
         * Get metrics for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listModelServingMetrics(
                final UUID organizationId, final String name, final RequestOptions requestOptions) {
            return listModelServingMetrics(
                    organizationId,
                    name,
                    MonitoringListModelServingMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listModelServingMetrics(
                final UUID organizationId,
                final String name,
                final MonitoringListModelServingMetricsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListModelServingMetrics(organizationId, name, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
         * already deleted) and its cleanup Job.
         *
         * <p>A run whose head has not been scheduled yet (no task namespace on its CR) answers
         * **200 with an empty entry list**, so the Logs tab shows its empty state instead of an
         * error while the run is queued.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listNextflowRunLogs(
                final UUID organizationId, final UUID nextflowId, final UUID runId) {
            return listNextflowRunLogs(
                    organizationId,
                    nextflowId,
                    runId,
                    MonitoringListNextflowRunLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
         * already deleted) and its cleanup Job.
         *
         * <p>A run whose head has not been scheduled yet (no task namespace on its CR) answers
         * **200 with an empty entry list**, so the Logs tab shows its empty state instead of an
         * error while the run is queued.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listNextflowRunLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final MonitoringListNextflowRunLogsOptions options) {
            return listNextflowRunLogs(
                    organizationId, nextflowId, runId, options, RequestOptions.none());
        }

        /**
         * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
         * already deleted) and its cleanup Job.
         *
         * <p>A run whose head has not been scheduled yet (no task namespace on its CR) answers
         * **200 with an empty entry list**, so the Logs tab shows its empty state instead of an
         * error while the run is queued.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listNextflowRunLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return listNextflowRunLogs(
                    organizationId,
                    nextflowId,
                    runId,
                    MonitoringListNextflowRunLogsOptions.none(),
                    requestOptions);
        }

        /**
         * Get the logs of one Nextflow run: its head, its task pods (including the ones Nextflow
         * already deleted) and its cleanup Job.
         *
         * <p>A run whose head has not been scheduled yet (no task namespace on its CR) answers
         * **200 with an empty entry list**, so the Logs tab shows its empty state instead of an
         * error while the run is queued.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listNextflowRunLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final MonitoringListNextflowRunLogsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListNextflowRunLogs(
                            organizationId, nextflowId, runId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Get org-level monitoring overview.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> retrieveOverview(final UUID organizationId) {
            return retrieveOverview(
                    organizationId,
                    MonitoringRetrieveOverviewOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get org-level monitoring overview.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> retrieveOverview(
                final UUID organizationId, final MonitoringRetrieveOverviewOptions options) {
            return retrieveOverview(organizationId, options, RequestOptions.none());
        }

        /**
         * Get org-level monitoring overview.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> retrieveOverview(
                final UUID organizationId, final RequestOptions requestOptions) {
            return retrieveOverview(
                    organizationId, MonitoringRetrieveOverviewOptions.none(), requestOptions);
        }

        /**
         * Get org-level monitoring overview.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> retrieveOverview(
                final UUID organizationId,
                final MonitoringRetrieveOverviewOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeRetrieveOverview(organizationId, options, requestOptions)
                    .sendRaw();
        }
    }
}
