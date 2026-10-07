// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.AsyncPaginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.BifrostEventDto;
import cloud.hyperfluid.models.BifrostEventsResponse;
import cloud.hyperfluid.models.BifrostOverviewResponse;
import cloud.hyperfluid.models.BifrostTimeseriesResponse;
import cloud.hyperfluid.models.BifrostTopResponse;
import cloud.hyperfluid.models.ContainerAppVolumesResponse;
import cloud.hyperfluid.models.CustomMetricNamesResponse;
import cloud.hyperfluid.models.CustomMetricsQueryRequest;
import cloud.hyperfluid.models.CustomMetricsQueryResponse;
import cloud.hyperfluid.models.DevWorkstationSetupReportResponse;
import cloud.hyperfluid.models.GithubRunnerPoolEgressFlowsResponse;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;
import cloud.hyperfluid.models.TimeseriesMetric;
import cloud.hyperfluid.models.TopDimension;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code monitoring} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class MonitoringAsync {
    private final Monitoring sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public MonitoringAsync(Monitoring sync) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listAiAgentMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listAiAgentMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listAiAgentMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listAiAgentMetrics(
            final UUID organizationId,
            final UUID agentId,
            final MonitoringListAiAgentMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListAiAgentMetrics(organizationId, agentId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get historical logs for an Airflow environment's component pods
     * (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are out of scope — see
     * <code>MonitoringTarget::AirflowEnvironment</code>.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listAirflowLogs(
            final UUID organizationId, final UUID instanceId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listAirflowLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listAirflowLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listAirflowLogs(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListAirflowLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListAirflowLogs(organizationId, instanceId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted to
     * organization editors/admins — the per-event feed names who touched sensitive data (mirrors
     * <code>get_monitoring_logs</code>'s gate).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BifrostEventsResponse> listBifrostEvents(final UUID organizationId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<BifrostEventsResponse> listBifrostEvents(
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
     * @return the response body, once received
     */
    public CompletableFuture<BifrostEventsResponse> listBifrostEvents(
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
     * @return the response body, once received
     */
    public CompletableFuture<BifrostEventsResponse> listBifrostEvents(
            final UUID organizationId,
            final MonitoringListBifrostEventsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListBifrostEvents(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Iterates over every item of {@link #listBifrostEvents}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return every item, across pages
     */
    public AsyncPaginator<BifrostEventDto> listBifrostEventsIter(final UUID organizationId) {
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
    public AsyncPaginator<BifrostEventDto> listBifrostEventsIter(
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
    public AsyncPaginator<BifrostEventDto> listBifrostEventsIter(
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
    public AsyncPaginator<BifrostEventDto> listBifrostEventsIter(
            final UUID organizationId,
            final MonitoringListBifrostEventsOptions options,
            final RequestOptions requestOptions) {
        return new AsyncPaginator<>(
                () -> pageOfListBifrostEvents(organizationId, options, requestOptions));
    }

    private CompletableFuture<AsyncPage<BifrostEventDto>> pageOfListBifrostEvents(
            final UUID organizationId,
            final MonitoringListBifrostEventsOptions options,
            final RequestOptions requestOptions) {
        return listBifrostEvents(organizationId, options, requestOptions)
                .thenApply(
                        response -> {
                            List<BifrostEventDto> items =
                                    Monitoring.itemsOfListBifrostEvents(response);
                            String next =
                                    Monitoring.nextOfListBifrostEvents(
                                            response, items, options.cursor().orElse(null));
                            return AsyncPage.of(
                                    items,
                                    next == null
                                            ? null
                                            : () ->
                                                    pageOfListBifrostEvents(
                                                            organizationId,
                                                            options.toBuilder()
                                                                    .cursor(next)
                                                                    .build(),
                                                            requestOptions));
                        });
    }

    /**
     * Get Bifrost data-consumption KPI aggregates for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<BifrostOverviewResponse> retrieveBifrostOverview(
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
     * @return the response body, once received
     */
    public CompletableFuture<BifrostOverviewResponse> retrieveBifrostOverview(
            final UUID organizationId, final MonitoringRetrieveBifrostOverviewOptions options) {
        return retrieveBifrostOverview(organizationId, options, RequestOptions.none());
    }

    /**
     * Get Bifrost data-consumption KPI aggregates for an organization.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BifrostOverviewResponse> retrieveBifrostOverview(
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
     * @return the response body, once received
     */
    public CompletableFuture<BifrostOverviewResponse> retrieveBifrostOverview(
            final UUID organizationId,
            final MonitoringRetrieveBifrostOverviewOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveBifrostOverview(organizationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get Bifrost data-consumption volume over time, broken down by protocol.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param metric the {@code metric} required parameter
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTimeseriesResponse> listBifrostTimeseries(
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
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTimeseriesResponse> listBifrostTimeseries(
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
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTimeseriesResponse> listBifrostTimeseries(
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
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTimeseriesResponse> listBifrostTimeseries(
            final UUID organizationId,
            final TimeseriesMetric metric,
            final MonitoringListBifrostTimeseriesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListBifrostTimeseries(organizationId, metric, options, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTopResponse> retrieveBifrostTop(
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
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTopResponse> retrieveBifrostTop(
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
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTopResponse> retrieveBifrostTop(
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
     * @return the response body, once received
     */
    public CompletableFuture<BifrostTopResponse> retrieveBifrostTop(
            final UUID organizationId,
            final TopDimension dimension,
            final MonitoringRetrieveBifrostTopOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveBifrostTop(organizationId, dimension, options, requestOptions)
                .sendAsync();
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
    public CompletableFuture<ResourceLogsResponse> listComputeDockLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listComputeDockLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listComputeDockLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listComputeDockLogs(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringListComputeDockLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListComputeDockLogs(
                        organizationId, computeDockId, options, requestOptions)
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
    public CompletableFuture<ResourceMetricsResponse> listComputeDockMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listComputeDockMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listComputeDockMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listComputeDockMetrics(
            final UUID organizationId,
            final UUID computeDockId,
            final MonitoringListComputeDockMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListComputeDockMetrics(
                        organizationId, computeDockId, options, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomMetricNamesResponse> listContainerAppCustomMetricsNames(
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomMetricNamesResponse> listContainerAppCustomMetricsNames(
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomMetricNamesResponse> listContainerAppCustomMetricsNames(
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomMetricNamesResponse> listContainerAppCustomMetricsNames(
            final UUID organizationId,
            final UUID appId,
            final MonitoringListContainerAppCustomMetricsNamesOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListContainerAppCustomMetricsNames(
                        organizationId, appId, options, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomMetricsQueryResponse> customMetricsQueryContainerApp(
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
     * @return the response body, once received
     */
    public CompletableFuture<CustomMetricsQueryResponse> customMetricsQueryContainerApp(
            final UUID organizationId,
            final UUID appId,
            final CustomMetricsQueryRequest customMetricsQueryRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCustomMetricsQueryContainerApp(
                        organizationId, appId, customMetricsQueryRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Get historical logs for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listContainerAppLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listContainerAppLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listContainerAppLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listContainerAppLogs(
            final UUID organizationId,
            final UUID appId,
            final MonitoringListContainerAppLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListContainerAppLogs(organizationId, appId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get metrics for a container app deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param appId the {@code app_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listContainerAppMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listContainerAppMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listContainerAppMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listContainerAppMetrics(
            final UUID organizationId,
            final UUID appId,
            final MonitoringListContainerAppMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListContainerAppMetrics(organizationId, appId, options, requestOptions)
                .sendAsync();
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
    public CompletableFuture<ContainerAppVolumesResponse> listContainerAppVolumes(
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
     * @return the response body, once received
     */
    public CompletableFuture<ContainerAppVolumesResponse> listContainerAppVolumes(
            final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
        return sync.exchangeListContainerAppVolumes(organizationId, appId, requestOptions)
                .sendAsync();
    }

    /**
     * Get historical logs for a Trino data dock (its whole dedicated namespace).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listDataDockLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listDataDockLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listDataDockLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listDataDockLogs(
            final UUID organizationId,
            final UUID dataDockId,
            final MonitoringListDataDockLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDataDockLogs(organizationId, dataDockId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get metrics for a Trino data dock.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param dataDockId the {@code data_dock_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listDataDockMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listDataDockMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listDataDockMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listDataDockMetrics(
            final UUID organizationId,
            final UUID dataDockId,
            final MonitoringListDataDockMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDataDockMetrics(organizationId, dataDockId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get historical logs for a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listDevWorkstationLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listDevWorkstationLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listDevWorkstationLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listDevWorkstationLogs(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringListDevWorkstationLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationLogs(
                        organizationId, workstationId, options, requestOptions)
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
    public CompletableFuture<ResourceMetricsResponse> listDevWorkstationMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listDevWorkstationMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listDevWorkstationMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listDevWorkstationMetrics(
            final UUID organizationId,
            final UUID workstationId,
            final MonitoringListDevWorkstationMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDevWorkstationMetrics(
                        organizationId, workstationId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Report on the latest template-setup-script run of a dev workstation.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param workstationId the {@code workstation_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationSetupReportResponse> retrieveDevWorkstationSetupReport(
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
     * @return the response body, once received
     */
    public CompletableFuture<DevWorkstationSetupReportResponse> retrieveDevWorkstationSetupReport(
            final UUID organizationId,
            final UUID workstationId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDevWorkstationSetupReport(
                        organizationId, workstationId, requestOptions)
                .sendAsync();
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
    public CompletableFuture<GithubRunnerPoolEgressFlowsResponse> listHarborGithubRunnerEgressFlows(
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
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerPoolEgressFlowsResponse> listHarborGithubRunnerEgressFlows(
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
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerPoolEgressFlowsResponse> listHarborGithubRunnerEgressFlows(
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
     * @return the response body, once received
     */
    public CompletableFuture<GithubRunnerPoolEgressFlowsResponse> listHarborGithubRunnerEgressFlows(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringListHarborGithubRunnerEgressFlowsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListHarborGithubRunnerEgressFlows(
                        organizationId, harborId, name, options, requestOptions)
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
    public CompletableFuture<ResourceLogsResponse> listHarborGithubRunnerLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listHarborGithubRunnerLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listHarborGithubRunnerLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listHarborGithubRunnerLogs(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringListHarborGithubRunnerLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListHarborGithubRunnerLogs(
                        organizationId, harborId, name, options, requestOptions)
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
    public CompletableFuture<ResourceMetricsResponse> listHarborGithubRunnerMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listHarborGithubRunnerMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listHarborGithubRunnerMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listHarborGithubRunnerMetrics(
            final UUID organizationId,
            final UUID harborId,
            final String name,
            final MonitoringListHarborGithubRunnerMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListHarborGithubRunnerMetrics(
                        organizationId, harborId, name, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get historical logs for a Valkey cache (HfKeyValueCache).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listHfKeyValueCachLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listHfKeyValueCachLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listHfKeyValueCachLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listHfKeyValueCachLogs(
            final UUID organizationId,
            final UUID cacheId,
            final MonitoringListHfKeyValueCachLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListHfKeyValueCachLogs(organizationId, cacheId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get metrics for a Valkey cache (HfKeyValueCache).
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param cacheId the {@code cache_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listHfKeyValueCachMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listHfKeyValueCachMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listHfKeyValueCachMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listHfKeyValueCachMetrics(
            final UUID organizationId,
            final UUID cacheId,
            final MonitoringListHfKeyValueCachMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListHfKeyValueCachMetrics(
                        organizationId, cacheId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get historical logs for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listKafkaServiceLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listKafkaServiceLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listKafkaServiceLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listKafkaServiceLogs(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final MonitoringListKafkaServiceLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListKafkaServiceLogs(
                        organizationId, kafkaServiceId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get metrics for a Kafka service.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param kafkaServiceId the {@code kafka_service_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listKafkaServiceMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listKafkaServiceMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listKafkaServiceMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listKafkaServiceMetrics(
            final UUID organizationId,
            final UUID kafkaServiceId,
            final MonitoringListKafkaServiceMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListKafkaServiceMetrics(
                        organizationId, kafkaServiceId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get org-level logs across all of the organization's namespaces.
     *
     * <p>Restricted to organization editors/admins: viewers keep the per-resource logs tabs, but
     * the org-wide view spans every namespace (including the CNPG pods) and is refused outright for
     * non-editors instead of redacted.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(final UUID organizationId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final MonitoringListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, options, requestOptions).sendAsync();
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
    public CompletableFuture<ResourceLogsResponse> listManagedPostgresqlLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listManagedPostgresqlLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listManagedPostgresqlLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listManagedPostgresqlLogs(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListManagedPostgresqlLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListManagedPostgresqlLogs(
                        organizationId, instanceId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get metrics for a managed PostgreSQL instance.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param instanceId the {@code instance_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listManagedPostgresqlMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listManagedPostgresqlMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listManagedPostgresqlMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listManagedPostgresqlMetrics(
            final UUID organizationId,
            final UUID instanceId,
            final MonitoringListManagedPostgresqlMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListManagedPostgresqlMetrics(
                        organizationId, instanceId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get historical logs for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listModelServingLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listModelServingLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listModelServingLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listModelServingLogs(
            final UUID organizationId,
            final String name,
            final MonitoringListModelServingLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListModelServingLogs(organizationId, name, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get metrics for a model serving deployment.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param name the {@code name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listModelServingMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listModelServingMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listModelServingMetrics(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> listModelServingMetrics(
            final UUID organizationId,
            final String name,
            final MonitoringListModelServingMetricsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListModelServingMetrics(organizationId, name, options, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listNextflowRunLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listNextflowRunLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listNextflowRunLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listNextflowRunLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final MonitoringListNextflowRunLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListNextflowRunLogs(
                        organizationId, nextflowId, runId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Get org-level monitoring overview.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> retrieveOverview(final UUID organizationId) {
        return retrieveOverview(
                organizationId, MonitoringRetrieveOverviewOptions.none(), RequestOptions.none());
    }

    /**
     * Get org-level monitoring overview.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> retrieveOverview(
            final UUID organizationId, final MonitoringRetrieveOverviewOptions options) {
        return retrieveOverview(organizationId, options, RequestOptions.none());
    }

    /**
     * Get org-level monitoring overview.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> retrieveOverview(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceMetricsResponse> retrieveOverview(
            final UUID organizationId,
            final MonitoringRetrieveOverviewOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveOverview(organizationId, options, requestOptions).sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listAiAgentMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listAiAgentMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listAiAgentMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listAiAgentMetrics(
                final UUID organizationId,
                final UUID agentId,
                final MonitoringListAiAgentMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListAiAgentMetrics(organizationId, agentId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get historical logs for an Airflow environment's component pods
         * (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are out of scope —
         * see <code>MonitoringTarget::AirflowEnvironment</code>.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listAirflowLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listAirflowLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listAirflowLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listAirflowLogs(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringListAirflowLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListAirflowLogs(organizationId, instanceId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get the Bifrost data-consumption audit event feed (paginated, newest first). Restricted
         * to organization editors/admins — the per-event feed names who touched sensitive data
         * (mirrors <code>get_monitoring_logs</code>'s gate).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostEventsResponse>> listBifrostEvents(
                final UUID organizationId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostEventsResponse>> listBifrostEvents(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostEventsResponse>> listBifrostEvents(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostEventsResponse>> listBifrostEvents(
                final UUID organizationId,
                final MonitoringListBifrostEventsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListBifrostEvents(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get Bifrost data-consumption KPI aggregates for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostOverviewResponse>> retrieveBifrostOverview(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostOverviewResponse>> retrieveBifrostOverview(
                final UUID organizationId, final MonitoringRetrieveBifrostOverviewOptions options) {
            return retrieveBifrostOverview(organizationId, options, RequestOptions.none());
        }

        /**
         * Get Bifrost data-consumption KPI aggregates for an organization.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostOverviewResponse>> retrieveBifrostOverview(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostOverviewResponse>> retrieveBifrostOverview(
                final UUID organizationId,
                final MonitoringRetrieveBifrostOverviewOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveBifrostOverview(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get Bifrost data-consumption volume over time, broken down by protocol.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param metric the {@code metric} required parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTimeseriesResponse>> listBifrostTimeseries(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTimeseriesResponse>> listBifrostTimeseries(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTimeseriesResponse>> listBifrostTimeseries(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTimeseriesResponse>> listBifrostTimeseries(
                final UUID organizationId,
                final TimeseriesMetric metric,
                final MonitoringListBifrostTimeseriesOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListBifrostTimeseries(
                            organizationId, metric, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTopResponse>> retrieveBifrostTop(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTopResponse>> retrieveBifrostTop(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTopResponse>> retrieveBifrostTop(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BifrostTopResponse>> retrieveBifrostTop(
                final UUID organizationId,
                final TopDimension dimension,
                final MonitoringRetrieveBifrostTopOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveBifrostTop(
                            organizationId, dimension, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listComputeDockLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listComputeDockLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listComputeDockLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listComputeDockLogs(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringListComputeDockLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListComputeDockLogs(
                            organizationId, computeDockId, options, requestOptions)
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
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listComputeDockMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listComputeDockMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listComputeDockMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listComputeDockMetrics(
                final UUID organizationId,
                final UUID computeDockId,
                final MonitoringListComputeDockMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListComputeDockMetrics(
                            organizationId, computeDockId, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomMetricNamesResponse>>
                listContainerAppCustomMetricsNames(final UUID organizationId, final UUID appId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomMetricNamesResponse>>
                listContainerAppCustomMetricsNames(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomMetricNamesResponse>>
                listContainerAppCustomMetricsNames(
                        final UUID organizationId,
                        final UUID appId,
                        final RequestOptions requestOptions) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomMetricNamesResponse>>
                listContainerAppCustomMetricsNames(
                        final UUID organizationId,
                        final UUID appId,
                        final MonitoringListContainerAppCustomMetricsNamesOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListContainerAppCustomMetricsNames(
                            organizationId, appId, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomMetricsQueryResponse>>
                customMetricsQueryContainerApp(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CustomMetricsQueryResponse>>
                customMetricsQueryContainerApp(
                        final UUID organizationId,
                        final UUID appId,
                        final CustomMetricsQueryRequest customMetricsQueryRequest,
                        final RequestOptions requestOptions) {
            return sync.exchangeCustomMetricsQueryContainerApp(
                            organizationId, appId, customMetricsQueryRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get historical logs for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listContainerAppLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listContainerAppLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listContainerAppLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listContainerAppLogs(
                final UUID organizationId,
                final UUID appId,
                final MonitoringListContainerAppLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListContainerAppLogs(organizationId, appId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a container app deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param appId the {@code app_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listContainerAppMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listContainerAppMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listContainerAppMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listContainerAppMetrics(
                final UUID organizationId,
                final UUID appId,
                final MonitoringListContainerAppMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListContainerAppMetrics(
                            organizationId, appId, options, requestOptions)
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
        public CompletableFuture<ApiResponse<ContainerAppVolumesResponse>> listContainerAppVolumes(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ContainerAppVolumesResponse>> listContainerAppVolumes(
                final UUID organizationId, final UUID appId, final RequestOptions requestOptions) {
            return sync.exchangeListContainerAppVolumes(organizationId, appId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get historical logs for a Trino data dock (its whole dedicated namespace).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listDataDockLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listDataDockLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listDataDockLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listDataDockLogs(
                final UUID organizationId,
                final UUID dataDockId,
                final MonitoringListDataDockLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDataDockLogs(
                            organizationId, dataDockId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a Trino data dock.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param dataDockId the {@code data_dock_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listDataDockMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listDataDockMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listDataDockMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listDataDockMetrics(
                final UUID organizationId,
                final UUID dataDockId,
                final MonitoringListDataDockMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDataDockMetrics(
                            organizationId, dataDockId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get historical logs for a dev workstation.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param workstationId the {@code workstation_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listDevWorkstationLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listDevWorkstationLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listDevWorkstationLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listDevWorkstationLogs(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringListDevWorkstationLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationLogs(
                            organizationId, workstationId, options, requestOptions)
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
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listDevWorkstationMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listDevWorkstationMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listDevWorkstationMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listDevWorkstationMetrics(
                final UUID organizationId,
                final UUID workstationId,
                final MonitoringListDevWorkstationMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListDevWorkstationMetrics(
                            organizationId, workstationId, options, requestOptions)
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
                retrieveDevWorkstationSetupReport(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<DevWorkstationSetupReportResponse>>
                retrieveDevWorkstationSetupReport(
                        final UUID organizationId,
                        final UUID workstationId,
                        final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDevWorkstationSetupReport(
                            organizationId, workstationId, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerPoolEgressFlowsResponse>>
                listHarborGithubRunnerEgressFlows(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerPoolEgressFlowsResponse>>
                listHarborGithubRunnerEgressFlows(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerPoolEgressFlowsResponse>>
                listHarborGithubRunnerEgressFlows(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GithubRunnerPoolEgressFlowsResponse>>
                listHarborGithubRunnerEgressFlows(
                        final UUID organizationId,
                        final UUID harborId,
                        final String name,
                        final MonitoringListHarborGithubRunnerEgressFlowsOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListHarborGithubRunnerEgressFlows(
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
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listHarborGithubRunnerLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listHarborGithubRunnerLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listHarborGithubRunnerLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listHarborGithubRunnerLogs(
                final UUID organizationId,
                final UUID harborId,
                final String name,
                final MonitoringListHarborGithubRunnerLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListHarborGithubRunnerLogs(
                            organizationId, harborId, name, options, requestOptions)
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
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>>
                listHarborGithubRunnerMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>>
                listHarborGithubRunnerMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>>
                listHarborGithubRunnerMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>>
                listHarborGithubRunnerMetrics(
                        final UUID organizationId,
                        final UUID harborId,
                        final String name,
                        final MonitoringListHarborGithubRunnerMetricsOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListHarborGithubRunnerMetrics(
                            organizationId, harborId, name, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get historical logs for a Valkey cache (HfKeyValueCache).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listHfKeyValueCachLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listHfKeyValueCachLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listHfKeyValueCachLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listHfKeyValueCachLogs(
                final UUID organizationId,
                final UUID cacheId,
                final MonitoringListHfKeyValueCachLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListHfKeyValueCachLogs(
                            organizationId, cacheId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a Valkey cache (HfKeyValueCache).
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param cacheId the {@code cache_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listHfKeyValueCachMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listHfKeyValueCachMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listHfKeyValueCachMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listHfKeyValueCachMetrics(
                final UUID organizationId,
                final UUID cacheId,
                final MonitoringListHfKeyValueCachMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListHfKeyValueCachMetrics(
                            organizationId, cacheId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get historical logs for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listKafkaServiceLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listKafkaServiceLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listKafkaServiceLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listKafkaServiceLogs(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final MonitoringListKafkaServiceLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListKafkaServiceLogs(
                            organizationId, kafkaServiceId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a Kafka service.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param kafkaServiceId the {@code kafka_service_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listKafkaServiceMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listKafkaServiceMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listKafkaServiceMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listKafkaServiceMetrics(
                final UUID organizationId,
                final UUID kafkaServiceId,
                final MonitoringListKafkaServiceMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListKafkaServiceMetrics(
                            organizationId, kafkaServiceId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get org-level logs across all of the organization's namespaces.
         *
         * <p>Restricted to organization editors/admins: viewers keep the per-resource logs tabs,
         * but the org-wide view spans every namespace (including the CNPG pods) and is refused
         * outright for non-editors instead of redacted.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final MonitoringListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, options, requestOptions).sendRawAsync();
        }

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
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listManagedPostgresqlLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listManagedPostgresqlLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listManagedPostgresqlLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listManagedPostgresqlLogs(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringListManagedPostgresqlLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListManagedPostgresqlLogs(
                            organizationId, instanceId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a managed PostgreSQL instance.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param instanceId the {@code instance_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listManagedPostgresqlMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listManagedPostgresqlMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listManagedPostgresqlMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listManagedPostgresqlMetrics(
                final UUID organizationId,
                final UUID instanceId,
                final MonitoringListManagedPostgresqlMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListManagedPostgresqlMetrics(
                            organizationId, instanceId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get historical logs for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listModelServingLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listModelServingLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listModelServingLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listModelServingLogs(
                final UUID organizationId,
                final String name,
                final MonitoringListModelServingLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListModelServingLogs(organizationId, name, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get metrics for a model serving deployment.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param name the {@code name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listModelServingMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listModelServingMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listModelServingMetrics(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> listModelServingMetrics(
                final UUID organizationId,
                final String name,
                final MonitoringListModelServingMetricsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListModelServingMetrics(
                            organizationId, name, options, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listNextflowRunLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listNextflowRunLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listNextflowRunLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listNextflowRunLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final MonitoringListNextflowRunLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListNextflowRunLogs(
                            organizationId, nextflowId, runId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Get org-level monitoring overview.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> retrieveOverview(
                final UUID organizationId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> retrieveOverview(
                final UUID organizationId, final MonitoringRetrieveOverviewOptions options) {
            return retrieveOverview(organizationId, options, RequestOptions.none());
        }

        /**
         * Get org-level monitoring overview.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> retrieveOverview(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceMetricsResponse>> retrieveOverview(
                final UUID organizationId,
                final MonitoringRetrieveOverviewOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveOverview(organizationId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
