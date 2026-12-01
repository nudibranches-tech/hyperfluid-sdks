// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.LogLevel;
import cloud.hyperfluid.models.LogStream;
import cloud.hyperfluid.models.LogsInclude;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.NextflowPodRole;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.ResourceMetricsResponse;
import cloud.hyperfluid.models.SearchMode;

import okhttp3.HttpUrl;

import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code monitoring} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Monitoring {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    private final MonitoringBifrost bifrost;

    private final MonitoringComputeDocks computeDocks;

    private final MonitoringContainerApps containerApps;

    private final MonitoringDataDocks dataDocks;

    private final MonitoringDevWorkstations devWorkstations;

    private final MonitoringHarbors harbors;

    private final MonitoringHfKeyValueCaches hfKeyValueCaches;

    private final MonitoringHfRabbitmqs hfRabbitmqs;

    private final MonitoringKafkaServices kafkaServices;

    private final MonitoringManagedPostgresqls managedPostgresqls;

    private final MonitoringModelServings modelServings;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Monitoring(HyperfluidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();

        this.bifrost = new MonitoringBifrost(client);

        this.computeDocks = new MonitoringComputeDocks(client);

        this.containerApps = new MonitoringContainerApps(client);

        this.dataDocks = new MonitoringDataDocks(client);

        this.devWorkstations = new MonitoringDevWorkstations(client);

        this.harbors = new MonitoringHarbors(client);

        this.hfKeyValueCaches = new MonitoringHfKeyValueCaches(client);

        this.hfRabbitmqs = new MonitoringHfRabbitmqs(client);

        this.kafkaServices = new MonitoringKafkaServices(client);

        this.managedPostgresqls = new MonitoringManagedPostgresqls(client);

        this.modelServings = new MonitoringModelServings(client);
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
     * The {@code bifrost} operations.
     *
     * @return the operations
     */
    public MonitoringBifrost bifrost() {
        return bifrost;
    }

    /**
     * The {@code compute_docks} operations.
     *
     * @return the operations
     */
    public MonitoringComputeDocks computeDocks() {
        return computeDocks;
    }

    /**
     * The {@code container_apps} operations.
     *
     * @return the operations
     */
    public MonitoringContainerApps containerApps() {
        return containerApps;
    }

    /**
     * The {@code data_docks} operations.
     *
     * @return the operations
     */
    public MonitoringDataDocks dataDocks() {
        return dataDocks;
    }

    /**
     * The {@code dev_workstations} operations.
     *
     * @return the operations
     */
    public MonitoringDevWorkstations devWorkstations() {
        return devWorkstations;
    }

    /**
     * The {@code harbors} operations.
     *
     * @return the operations
     */
    public MonitoringHarbors harbors() {
        return harbors;
    }

    /**
     * The {@code hf_key_value_caches} operations.
     *
     * @return the operations
     */
    public MonitoringHfKeyValueCaches hfKeyValueCaches() {
        return hfKeyValueCaches;
    }

    /**
     * The {@code hf_rabbitmqs} operations.
     *
     * @return the operations
     */
    public MonitoringHfRabbitmqs hfRabbitmqs() {
        return hfRabbitmqs;
    }

    /**
     * The {@code kafka_services} operations.
     *
     * @return the operations
     */
    public MonitoringKafkaServices kafkaServices() {
        return kafkaServices;
    }

    /**
     * The {@code managed_postgresqls} operations.
     *
     * @return the operations
     */
    public MonitoringManagedPostgresqls managedPostgresqls() {
        return managedPostgresqls;
    }

    /**
     * The {@code model_servings} operations.
     *
     * @return the operations
     */
    public MonitoringModelServings modelServings() {
        return modelServings;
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
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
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
        LogsInclude value11 = options.include().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("include", Utils.serializeQueryParam(value11));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "401",
                        "403",
                        "404",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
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
        LogsInclude value11 = options.include().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("include", Utils.serializeQueryParam(value11));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "401",
                        "403",
                        "404",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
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
        LogsInclude value11 = options.include().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("include", Utils.serializeQueryParam(value11));
        }
        NextflowPodRole value12 = options.role().orElse(null);
        if (value12 != null) {
            url.addQueryParameter("role", Utils.serializeQueryParam(value12));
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
        OffsetDateTime value2 = options.from().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("from", Utils.serializeQueryParam(value2));
        }
        OffsetDateTime value3 = options.to().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("to", Utils.serializeQueryParam(value3));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
    }

    /**
     * Get metrics for a scheduled query.
     *
     * <p>One panel, the query's consecutive failed scheduled runs. A query without a live schedule
     * answers 200 with an empty series: nothing pushes a streak for it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param queryId the {@code query_id} path parameter
     * @return the response body
     */
    public ResourceMetricsResponse listScheduledQueryMetrics(
            final UUID organizationId, final UUID queryId) {
        return listScheduledQueryMetrics(
                organizationId,
                queryId,
                MonitoringListScheduledQueryMetricsOptions.none(),
                RequestOptions.none());
    }

    /**
     * Get metrics for a scheduled query.
     *
     * <p>One panel, the query's consecutive failed scheduled runs. A query without a live schedule
     * answers 200 with an empty series: nothing pushes a streak for it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param queryId the {@code query_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceMetricsResponse listScheduledQueryMetrics(
            final UUID organizationId,
            final UUID queryId,
            final MonitoringListScheduledQueryMetricsOptions options) {
        return listScheduledQueryMetrics(organizationId, queryId, options, RequestOptions.none());
    }

    /**
     * Get metrics for a scheduled query.
     *
     * <p>One panel, the query's consecutive failed scheduled runs. A query without a live schedule
     * answers 200 with an empty series: nothing pushes a streak for it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param queryId the {@code query_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listScheduledQueryMetrics(
            final UUID organizationId, final UUID queryId, final RequestOptions requestOptions) {
        return listScheduledQueryMetrics(
                organizationId,
                queryId,
                MonitoringListScheduledQueryMetricsOptions.none(),
                requestOptions);
    }

    /**
     * Get metrics for a scheduled query.
     *
     * <p>One panel, the query's consecutive failed scheduled runs. A query without a live schedule
     * answers 200 with an empty series: nothing pushes a streak for it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param queryId the {@code query_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceMetricsResponse listScheduledQueryMetrics(
            final UUID organizationId,
            final UUID queryId,
            final MonitoringListScheduledQueryMetricsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListScheduledQueryMetrics(organizationId, queryId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceMetricsResponse> exchangeListScheduledQueryMetrics(
            final UUID organizationId,
            final UUID queryId,
            final MonitoringListScheduledQueryMetricsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(queryId, "query_id");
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
                        .addPathSegments("monitoring/scheduled-queries")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "query_id",
                                        Utils.encodePathParam(
                                                "query_id", queryId, "simple", false)))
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
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "401", "403", "404", "500")
                .options(requestOptions)
                .returning(ResourceMetricsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code bifrost} operations.
         *
         * @return the operations
         */
        public MonitoringBifrost.WithRawResponse bifrost() {
            return Monitoring.this.bifrost.withRawResponse();
        }

        /**
         * The {@code compute_docks} operations.
         *
         * @return the operations
         */
        public MonitoringComputeDocks.WithRawResponse computeDocks() {
            return Monitoring.this.computeDocks.withRawResponse();
        }

        /**
         * The {@code container_apps} operations.
         *
         * @return the operations
         */
        public MonitoringContainerApps.WithRawResponse containerApps() {
            return Monitoring.this.containerApps.withRawResponse();
        }

        /**
         * The {@code data_docks} operations.
         *
         * @return the operations
         */
        public MonitoringDataDocks.WithRawResponse dataDocks() {
            return Monitoring.this.dataDocks.withRawResponse();
        }

        /**
         * The {@code dev_workstations} operations.
         *
         * @return the operations
         */
        public MonitoringDevWorkstations.WithRawResponse devWorkstations() {
            return Monitoring.this.devWorkstations.withRawResponse();
        }

        /**
         * The {@code harbors} operations.
         *
         * @return the operations
         */
        public MonitoringHarbors.WithRawResponse harbors() {
            return Monitoring.this.harbors.withRawResponse();
        }

        /**
         * The {@code hf_key_value_caches} operations.
         *
         * @return the operations
         */
        public MonitoringHfKeyValueCaches.WithRawResponse hfKeyValueCaches() {
            return Monitoring.this.hfKeyValueCaches.withRawResponse();
        }

        /**
         * The {@code hf_rabbitmqs} operations.
         *
         * @return the operations
         */
        public MonitoringHfRabbitmqs.WithRawResponse hfRabbitmqs() {
            return Monitoring.this.hfRabbitmqs.withRawResponse();
        }

        /**
         * The {@code kafka_services} operations.
         *
         * @return the operations
         */
        public MonitoringKafkaServices.WithRawResponse kafkaServices() {
            return Monitoring.this.kafkaServices.withRawResponse();
        }

        /**
         * The {@code managed_postgresqls} operations.
         *
         * @return the operations
         */
        public MonitoringManagedPostgresqls.WithRawResponse managedPostgresqls() {
            return Monitoring.this.managedPostgresqls.withRawResponse();
        }

        /**
         * The {@code model_servings} operations.
         *
         * @return the operations
         */
        public MonitoringModelServings.WithRawResponse modelServings() {
            return Monitoring.this.modelServings.withRawResponse();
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

        /**
         * Get metrics for a scheduled query.
         *
         * <p>One panel, the query's consecutive failed scheduled runs. A query without a live
         * schedule answers 200 with an empty series: nothing pushes a streak for it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param queryId the {@code query_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listScheduledQueryMetrics(
                final UUID organizationId, final UUID queryId) {
            return listScheduledQueryMetrics(
                    organizationId,
                    queryId,
                    MonitoringListScheduledQueryMetricsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * Get metrics for a scheduled query.
         *
         * <p>One panel, the query's consecutive failed scheduled runs. A query without a live
         * schedule answers 200 with an empty series: nothing pushes a streak for it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param queryId the {@code query_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listScheduledQueryMetrics(
                final UUID organizationId,
                final UUID queryId,
                final MonitoringListScheduledQueryMetricsOptions options) {
            return listScheduledQueryMetrics(
                    organizationId, queryId, options, RequestOptions.none());
        }

        /**
         * Get metrics for a scheduled query.
         *
         * <p>One panel, the query's consecutive failed scheduled runs. A query without a live
         * schedule answers 200 with an empty series: nothing pushes a streak for it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param queryId the {@code query_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listScheduledQueryMetrics(
                final UUID organizationId,
                final UUID queryId,
                final RequestOptions requestOptions) {
            return listScheduledQueryMetrics(
                    organizationId,
                    queryId,
                    MonitoringListScheduledQueryMetricsOptions.none(),
                    requestOptions);
        }

        /**
         * Get metrics for a scheduled query.
         *
         * <p>One panel, the query's consecutive failed scheduled runs. A query without a live
         * schedule answers 200 with an empty series: nothing pushes a streak for it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param queryId the {@code query_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceMetricsResponse> listScheduledQueryMetrics(
                final UUID organizationId,
                final UUID queryId,
                final MonitoringListScheduledQueryMetricsOptions options,
                final RequestOptions requestOptions) {
            return Monitoring.this
                    .exchangeListScheduledQueryMetrics(
                            organizationId, queryId, options, requestOptions)
                    .sendRaw();
        }
    }
}
