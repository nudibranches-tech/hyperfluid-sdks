// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.IcebergOptimizeConfig;
import cloud.hyperfluid.models.IcebergOptimizeRun;
import cloud.hyperfluid.models.IcebergOptimizeSummary;
import cloud.hyperfluid.models.LogLevel;
import cloud.hyperfluid.models.LogStream;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.OptimizeStatusAck;
import cloud.hyperfluid.models.RegisterOptimizeRunRequest;
import cloud.hyperfluid.models.RegisterOptimizeRunResponse;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.SearchMode;
import cloud.hyperfluid.models.UpdateOptimizeRunStatusRequest;
import cloud.hyperfluid.models.UpsertOptimizeConfigRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code iceberg_optimize} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class IcebergOptimize {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergOptimize(HyperfluidHttpClient client) {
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
     * The runner announcing itself before it touches a table.
     *
     * <p>This is what makes a SCHEDULED run visible: nothing else creates a row for it. It also
     * hands the runner back the snapshot each table was left at by the last successful run, which
     * is what <code>skip_unchanged</code> compares against.
     *
     * @param optimizeName the {@code optimize_name} path parameter
     * @param registerOptimizeRunRequest the request body
     * @return the response body
     */
    public RegisterOptimizeRunResponse createRun(
            final String optimizeName,
            final RegisterOptimizeRunRequest registerOptimizeRunRequest) {
        return createRun(optimizeName, registerOptimizeRunRequest, RequestOptions.none());
    }

    /**
     * The runner announcing itself before it touches a table.
     *
     * <p>This is what makes a SCHEDULED run visible: nothing else creates a row for it. It also
     * hands the runner back the snapshot each table was left at by the last successful run, which
     * is what <code>skip_unchanged</code> compares against.
     *
     * @param optimizeName the {@code optimize_name} path parameter
     * @param registerOptimizeRunRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RegisterOptimizeRunResponse createRun(
            final String optimizeName,
            final RegisterOptimizeRunRequest registerOptimizeRunRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateRun(optimizeName, registerOptimizeRunRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RegisterOptimizeRunResponse> exchangeCreateRun(
            final String optimizeName,
            final RegisterOptimizeRunRequest registerOptimizeRunRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(optimizeName, "optimize_name");
        Objects.requireNonNull(registerOptimizeRunRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/internal/iceberg-optimize")
                        .addPathSegment(Utils.pathSegment("optimize_name", optimizeName))
                        .addPathSegments("runs")
                        .build();
        return client.call("POST", url)
                .json(registerOptimizeRunRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(RegisterOptimizeRunResponse.class);
    }

    /**
     * A runner report for ONE run.
     *
     * <p>Writes are ignored once the row is terminal, so a pod that comes back after the reaper
     * settled its run cannot rewrite the outcome. That case answers 200 with <code>updated: false
     * </code> rather than an error: the runner has nothing to retry.
     *
     * @param optimizeName the {@code optimize_name} path parameter
     * @param runId the {@code run_id} path parameter
     * @param updateOptimizeRunStatusRequest the request body
     * @return the response body
     */
    public OptimizeStatusAck updateRunStatus(
            final String optimizeName,
            final UUID runId,
            final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest) {
        return updateRunStatus(
                optimizeName, runId, updateOptimizeRunStatusRequest, RequestOptions.none());
    }

    /**
     * A runner report for ONE run.
     *
     * <p>Writes are ignored once the row is terminal, so a pod that comes back after the reaper
     * settled its run cannot rewrite the outcome. That case answers 200 with <code>updated: false
     * </code> rather than an error: the runner has nothing to retry.
     *
     * @param optimizeName the {@code optimize_name} path parameter
     * @param runId the {@code run_id} path parameter
     * @param updateOptimizeRunStatusRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OptimizeStatusAck updateRunStatus(
            final String optimizeName,
            final UUID runId,
            final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateRunStatus(
                        optimizeName, runId, updateOptimizeRunStatusRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<OptimizeStatusAck> exchangeUpdateRunStatus(
            final String optimizeName,
            final UUID runId,
            final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(optimizeName, "optimize_name");
        Objects.requireNonNull(runId, "run_id");
        Objects.requireNonNull(updateOptimizeRunStatusRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/internal/iceberg-optimize")
                        .addPathSegment(Utils.pathSegment("optimize_name", optimizeName))
                        .addPathSegments("runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("status")
                        .build();
        return client.call("PATCH", url)
                .json(updateOptimizeRunStatusRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(OptimizeStatusAck.class);
    }

    /**
     * DEPRECATED — the run-less callback a pre-registration runner sends.
     *
     * <p>Kept only so a Job already in flight across an upgrade can still report instead of being
     * reaped. It resolves to the newest run of this config that is still <code>running</code>, and
     * does nothing when there is none — which is the honest answer: without a run id there is no
     * row such a report belongs to. Delete once no cluster runs an optimizer image older than the
     * registration endpoint.
     *
     * @param optimizeName the {@code optimize_name} path parameter
     * @param updateOptimizeRunStatusRequest the request body
     * @return the response body
     */
    public OptimizeStatusAck updateStatus(
            final String optimizeName,
            final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest) {
        return updateStatus(optimizeName, updateOptimizeRunStatusRequest, RequestOptions.none());
    }

    /**
     * DEPRECATED — the run-less callback a pre-registration runner sends.
     *
     * <p>Kept only so a Job already in flight across an upgrade can still report instead of being
     * reaped. It resolves to the newest run of this config that is still <code>running</code>, and
     * does nothing when there is none — which is the honest answer: without a run id there is no
     * row such a report belongs to. Delete once no cluster runs an optimizer image older than the
     * registration endpoint.
     *
     * @param optimizeName the {@code optimize_name} path parameter
     * @param updateOptimizeRunStatusRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public OptimizeStatusAck updateStatus(
            final String optimizeName,
            final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateStatus(optimizeName, updateOptimizeRunStatusRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<OptimizeStatusAck> exchangeUpdateStatus(
            final String optimizeName,
            final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(optimizeName, "optimize_name");
        Objects.requireNonNull(updateOptimizeRunStatusRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/internal/iceberg-optimize")
                        .addPathSegment(Utils.pathSegment("optimize_name", optimizeName))
                        .addPathSegments("status")
                        .build();
        return client.call("PATCH", url)
                .json(updateOptimizeRunStatusRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(OptimizeStatusAck.class);
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body
     */
    public IcebergOptimizeConfig retrieveDataContainerOptimize(final UUID dataContainerId) {
        return retrieveDataContainerOptimize(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergOptimizeConfig retrieveDataContainerOptimize(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return exchangeRetrieveDataContainerOptimize(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IcebergOptimizeConfig> exchangeRetrieveDataContainerOptimize(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("optimize")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(IcebergOptimizeConfig.class);
    }

    /**
     * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param upsertOptimizeConfigRequest the request body
     * @return the response body
     */
    public IcebergOptimizeConfig updateDataContainerOptimize(
            final UUID dataContainerId,
            final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest) {
        return updateDataContainerOptimize(
                dataContainerId, upsertOptimizeConfigRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param upsertOptimizeConfigRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergOptimizeConfig updateDataContainerOptimize(
            final UUID dataContainerId,
            final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDataContainerOptimize(
                        dataContainerId, upsertOptimizeConfigRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<IcebergOptimizeConfig> exchangeUpdateDataContainerOptimize(
            final UUID dataContainerId,
            final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(upsertOptimizeConfigRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("optimize")
                        .build();
        return client.call("PUT", url)
                .json(upsertOptimizeConfigRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(IcebergOptimizeConfig.class);
    }

    /**
     * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     */
    public void deleteDataContainerOptimize(final UUID dataContainerId) {
        deleteDataContainerOptimize(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteDataContainerOptimize(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        exchangeDeleteDataContainerOptimize(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDataContainerOptimize(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("optimize")
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body
     */
    public List<IcebergOptimizeRun> listDataContainerOptimizeHistory(final UUID dataContainerId) {
        return listDataContainerOptimizeHistory(
                dataContainerId,
                IcebergOptimizeListDataContainerOptimizeHistoryOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<IcebergOptimizeRun> listDataContainerOptimizeHistory(
            final UUID dataContainerId,
            final IcebergOptimizeListDataContainerOptimizeHistoryOptions options) {
        return listDataContainerOptimizeHistory(dataContainerId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<IcebergOptimizeRun> listDataContainerOptimizeHistory(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return listDataContainerOptimizeHistory(
                dataContainerId,
                IcebergOptimizeListDataContainerOptimizeHistoryOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<IcebergOptimizeRun> listDataContainerOptimizeHistory(
            final UUID dataContainerId,
            final IcebergOptimizeListDataContainerOptimizeHistoryOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDataContainerOptimizeHistory(dataContainerId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<IcebergOptimizeRun>>
            exchangeListDataContainerOptimizeHistory(
                    final UUID dataContainerId,
                    final IcebergOptimizeListDataContainerOptimizeHistoryOptions options,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("optimize/history");
        Long value1 = options.limit().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value1));
        }
        Long value2 = options.offset().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("offset", Utils.serializeQueryParam(value2));
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<IcebergOptimizeRun>>() {});
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public IcebergOptimizeRun retrieveDataContainerOptimizeRun(
            final UUID dataContainerId, final UUID runId) {
        return retrieveDataContainerOptimizeRun(dataContainerId, runId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergOptimizeRun retrieveDataContainerOptimizeRun(
            final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
        return exchangeRetrieveDataContainerOptimizeRun(dataContainerId, runId, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<IcebergOptimizeRun> exchangeRetrieveDataContainerOptimizeRun(
            final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(runId, "run_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("optimize/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(IcebergOptimizeRun.class);
    }

    /**
     * The logs of one maintenance run, read from the collected pod stream (ADR-0020), newest first.
     *
     * <p>A run is exactly one pod, whose name it recorded when it registered, so this route
     * resolves <code>run → pod</code> and hands off to <code>MonitoringService::resource_logs
     * </code> like every other <code>/logs</code> route. The <code>pod</code> query parameter is
     * accepted (the shared logs parameter set) but ignored — the run already pins one pod.
     *
     * <p>The query window defaults to the run's own span, so no <code>range</code> or <code>start
     * </code>/<code>end</code> is needed to read an old run; supplying both overrides it.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public ResourceLogsResponse listDataContainerOptimizeRunLogs(
            final UUID dataContainerId, final UUID runId) {
        return listDataContainerOptimizeRunLogs(
                dataContainerId,
                runId,
                IcebergOptimizeListDataContainerOptimizeRunLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * The logs of one maintenance run, read from the collected pod stream (ADR-0020), newest first.
     *
     * <p>A run is exactly one pod, whose name it recorded when it registered, so this route
     * resolves <code>run → pod</code> and hands off to <code>MonitoringService::resource_logs
     * </code> like every other <code>/logs</code> route. The <code>pod</code> query parameter is
     * accepted (the shared logs parameter set) but ignored — the run already pins one pod.
     *
     * <p>The query window defaults to the run's own span, so no <code>range</code> or <code>start
     * </code>/<code>end</code> is needed to read an old run; supplying both overrides it.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public ResourceLogsResponse listDataContainerOptimizeRunLogs(
            final UUID dataContainerId,
            final UUID runId,
            final IcebergOptimizeListDataContainerOptimizeRunLogsOptions options) {
        return listDataContainerOptimizeRunLogs(
                dataContainerId, runId, options, RequestOptions.none());
    }

    /**
     * The logs of one maintenance run, read from the collected pod stream (ADR-0020), newest first.
     *
     * <p>A run is exactly one pod, whose name it recorded when it registered, so this route
     * resolves <code>run → pod</code> and hands off to <code>MonitoringService::resource_logs
     * </code> like every other <code>/logs</code> route. The <code>pod</code> query parameter is
     * accepted (the shared logs parameter set) but ignored — the run already pins one pod.
     *
     * <p>The query window defaults to the run's own span, so no <code>range</code> or <code>start
     * </code>/<code>end</code> is needed to read an old run; supplying both overrides it.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listDataContainerOptimizeRunLogs(
            final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
        return listDataContainerOptimizeRunLogs(
                dataContainerId,
                runId,
                IcebergOptimizeListDataContainerOptimizeRunLogsOptions.none(),
                requestOptions);
    }

    /**
     * The logs of one maintenance run, read from the collected pod stream (ADR-0020), newest first.
     *
     * <p>A run is exactly one pod, whose name it recorded when it registered, so this route
     * resolves <code>run → pod</code> and hands off to <code>MonitoringService::resource_logs
     * </code> like every other <code>/logs</code> route. The <code>pod</code> query parameter is
     * accepted (the shared logs parameter set) but ignored — the run already pins one pod.
     *
     * <p>The query window defaults to the run's own span, so no <code>range</code> or <code>start
     * </code>/<code>end</code> is needed to read an old run; supplying both overrides it.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public ResourceLogsResponse listDataContainerOptimizeRunLogs(
            final UUID dataContainerId,
            final UUID runId,
            final IcebergOptimizeListDataContainerOptimizeRunLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDataContainerOptimizeRunLogs(
                        dataContainerId, runId, options, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListDataContainerOptimizeRunLogs(
            final UUID dataContainerId,
            final UUID runId,
            final IcebergOptimizeListDataContainerOptimizeRunLogsOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        Objects.requireNonNull(runId, "run_id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("optimize/runs")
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
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "500")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /**
     * Rolling outcome of this catalog's maintenance.
     *
     * <p>Read from the runs the console recorded, not from the metrics store: the runner is a batch
     * pod that is gone by the time anyone looks, so what it did is reported to us and kept rather
     * than scraped.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body
     */
    public IcebergOptimizeSummary retrieveDataContainerOptimizeSummary(final UUID dataContainerId) {
        return retrieveDataContainerOptimizeSummary(dataContainerId, RequestOptions.none());
    }

    /**
     * Rolling outcome of this catalog's maintenance.
     *
     * <p>Read from the runs the console recorded, not from the metrics store: the runner is a batch
     * pod that is gone by the time anyone looks, so what it did is reported to us and kept rather
     * than scraped.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergOptimizeSummary retrieveDataContainerOptimizeSummary(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return exchangeRetrieveDataContainerOptimizeSummary(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IcebergOptimizeSummary>
            exchangeRetrieveDataContainerOptimizeSummary(
                    final UUID dataContainerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("optimize/summary")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(IcebergOptimizeSummary.class);
    }

    /**
     * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body
     */
    public IcebergOptimizeRun optimizeTriggerDataContainer(final UUID dataContainerId) {
        return optimizeTriggerDataContainer(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergOptimizeRun optimizeTriggerDataContainer(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return exchangeOptimizeTriggerDataContainer(dataContainerId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IcebergOptimizeRun> exchangeOptimizeTriggerDataContainer(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        Objects.requireNonNull(dataContainerId, "data_container_id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v1/data-containers")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "data_container_id",
                                        Utils.encodePathParam(
                                                "data_container_id",
                                                dataContainerId,
                                                "simple",
                                                false)))
                        .addPathSegments("optimize/trigger")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(IcebergOptimizeRun.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The runner announcing itself before it touches a table.
         *
         * <p>This is what makes a SCHEDULED run visible: nothing else creates a row for it. It also
         * hands the runner back the snapshot each table was left at by the last successful run,
         * which is what <code>skip_unchanged</code> compares against.
         *
         * @param optimizeName the {@code optimize_name} path parameter
         * @param registerOptimizeRunRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<RegisterOptimizeRunResponse> createRun(
                final String optimizeName,
                final RegisterOptimizeRunRequest registerOptimizeRunRequest) {
            return createRun(optimizeName, registerOptimizeRunRequest, RequestOptions.none());
        }

        /**
         * The runner announcing itself before it touches a table.
         *
         * <p>This is what makes a SCHEDULED run visible: nothing else creates a row for it. It also
         * hands the runner back the snapshot each table was left at by the last successful run,
         * which is what <code>skip_unchanged</code> compares against.
         *
         * @param optimizeName the {@code optimize_name} path parameter
         * @param registerOptimizeRunRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<RegisterOptimizeRunResponse> createRun(
                final String optimizeName,
                final RegisterOptimizeRunRequest registerOptimizeRunRequest,
                final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeCreateRun(optimizeName, registerOptimizeRunRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * A runner report for ONE run.
         *
         * <p>Writes are ignored once the row is terminal, so a pod that comes back after the reaper
         * settled its run cannot rewrite the outcome. That case answers 200 with <code>
         * updated: false</code> rather than an error: the runner has nothing to retry.
         *
         * @param optimizeName the {@code optimize_name} path parameter
         * @param runId the {@code run_id} path parameter
         * @param updateOptimizeRunStatusRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<OptimizeStatusAck> updateRunStatus(
                final String optimizeName,
                final UUID runId,
                final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest) {
            return updateRunStatus(
                    optimizeName, runId, updateOptimizeRunStatusRequest, RequestOptions.none());
        }

        /**
         * A runner report for ONE run.
         *
         * <p>Writes are ignored once the row is terminal, so a pod that comes back after the reaper
         * settled its run cannot rewrite the outcome. That case answers 200 with <code>
         * updated: false</code> rather than an error: the runner has nothing to retry.
         *
         * @param optimizeName the {@code optimize_name} path parameter
         * @param runId the {@code run_id} path parameter
         * @param updateOptimizeRunStatusRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OptimizeStatusAck> updateRunStatus(
                final String optimizeName,
                final UUID runId,
                final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest,
                final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeUpdateRunStatus(
                            optimizeName, runId, updateOptimizeRunStatusRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * DEPRECATED — the run-less callback a pre-registration runner sends.
         *
         * <p>Kept only so a Job already in flight across an upgrade can still report instead of
         * being reaped. It resolves to the newest run of this config that is still <code>running
         * </code>, and does nothing when there is none — which is the honest answer: without a run
         * id there is no row such a report belongs to. Delete once no cluster runs an optimizer
         * image older than the registration endpoint.
         *
         * @param optimizeName the {@code optimize_name} path parameter
         * @param updateOptimizeRunStatusRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<OptimizeStatusAck> updateStatus(
                final String optimizeName,
                final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest) {
            return updateStatus(
                    optimizeName, updateOptimizeRunStatusRequest, RequestOptions.none());
        }

        /**
         * DEPRECATED — the run-less callback a pre-registration runner sends.
         *
         * <p>Kept only so a Job already in flight across an upgrade can still report instead of
         * being reaped. It resolves to the newest run of this config that is still <code>running
         * </code>, and does nothing when there is none — which is the honest answer: without a run
         * id there is no row such a report belongs to. Delete once no cluster runs an optimizer
         * image older than the registration endpoint.
         *
         * @param optimizeName the {@code optimize_name} path parameter
         * @param updateOptimizeRunStatusRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<OptimizeStatusAck> updateStatus(
                final String optimizeName,
                final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest,
                final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeUpdateStatus(
                            optimizeName, updateOptimizeRunStatusRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeConfig> retrieveDataContainerOptimize(
                final UUID dataContainerId) {
            return retrieveDataContainerOptimize(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeConfig> retrieveDataContainerOptimize(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeRetrieveDataContainerOptimize(dataContainerId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param upsertOptimizeConfigRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeConfig> updateDataContainerOptimize(
                final UUID dataContainerId,
                final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest) {
            return updateDataContainerOptimize(
                    dataContainerId, upsertOptimizeConfigRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param upsertOptimizeConfigRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeConfig> updateDataContainerOptimize(
                final UUID dataContainerId,
                final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
                final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeUpdateDataContainerOptimize(
                            dataContainerId, upsertOptimizeConfigRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainerOptimize(final UUID dataContainerId) {
            return deleteDataContainerOptimize(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDataContainerOptimize(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeDeleteDataContainerOptimize(dataContainerId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<IcebergOptimizeRun>> listDataContainerOptimizeHistory(
                final UUID dataContainerId) {
            return listDataContainerOptimizeHistory(
                    dataContainerId,
                    IcebergOptimizeListDataContainerOptimizeHistoryOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<IcebergOptimizeRun>> listDataContainerOptimizeHistory(
                final UUID dataContainerId,
                final IcebergOptimizeListDataContainerOptimizeHistoryOptions options) {
            return listDataContainerOptimizeHistory(
                    dataContainerId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<IcebergOptimizeRun>> listDataContainerOptimizeHistory(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return listDataContainerOptimizeHistory(
                    dataContainerId,
                    IcebergOptimizeListDataContainerOptimizeHistoryOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<IcebergOptimizeRun>> listDataContainerOptimizeHistory(
                final UUID dataContainerId,
                final IcebergOptimizeListDataContainerOptimizeHistoryOptions options,
                final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeListDataContainerOptimizeHistory(
                            dataContainerId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeRun> retrieveDataContainerOptimizeRun(
                final UUID dataContainerId, final UUID runId) {
            return retrieveDataContainerOptimizeRun(dataContainerId, runId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeRun> retrieveDataContainerOptimizeRun(
                final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeRetrieveDataContainerOptimizeRun(
                            dataContainerId, runId, requestOptions)
                    .sendRaw();
        }

        /**
         * The logs of one maintenance run, read from the collected pod stream (ADR-0020), newest
         * first.
         *
         * <p>A run is exactly one pod, whose name it recorded when it registered, so this route
         * resolves <code>run → pod</code> and hands off to <code>MonitoringService::resource_logs
         * </code> like every other <code>/logs</code> route. The <code>pod</code> query parameter
         * is accepted (the shared logs parameter set) but ignored — the run already pins one pod.
         *
         * <p>The query window defaults to the run's own span, so no <code>range</code> or <code>
         * start</code>/<code>end</code> is needed to read an old run; supplying both overrides it.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listDataContainerOptimizeRunLogs(
                final UUID dataContainerId, final UUID runId) {
            return listDataContainerOptimizeRunLogs(
                    dataContainerId,
                    runId,
                    IcebergOptimizeListDataContainerOptimizeRunLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * The logs of one maintenance run, read from the collected pod stream (ADR-0020), newest
         * first.
         *
         * <p>A run is exactly one pod, whose name it recorded when it registered, so this route
         * resolves <code>run → pod</code> and hands off to <code>MonitoringService::resource_logs
         * </code> like every other <code>/logs</code> route. The <code>pod</code> query parameter
         * is accepted (the shared logs parameter set) but ignored — the run already pins one pod.
         *
         * <p>The query window defaults to the run's own span, so no <code>range</code> or <code>
         * start</code>/<code>end</code> is needed to read an old run; supplying both overrides it.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listDataContainerOptimizeRunLogs(
                final UUID dataContainerId,
                final UUID runId,
                final IcebergOptimizeListDataContainerOptimizeRunLogsOptions options) {
            return listDataContainerOptimizeRunLogs(
                    dataContainerId, runId, options, RequestOptions.none());
        }

        /**
         * The logs of one maintenance run, read from the collected pod stream (ADR-0020), newest
         * first.
         *
         * <p>A run is exactly one pod, whose name it recorded when it registered, so this route
         * resolves <code>run → pod</code> and hands off to <code>MonitoringService::resource_logs
         * </code> like every other <code>/logs</code> route. The <code>pod</code> query parameter
         * is accepted (the shared logs parameter set) but ignored — the run already pins one pod.
         *
         * <p>The query window defaults to the run's own span, so no <code>range</code> or <code>
         * start</code>/<code>end</code> is needed to read an old run; supplying both overrides it.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listDataContainerOptimizeRunLogs(
                final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
            return listDataContainerOptimizeRunLogs(
                    dataContainerId,
                    runId,
                    IcebergOptimizeListDataContainerOptimizeRunLogsOptions.none(),
                    requestOptions);
        }

        /**
         * The logs of one maintenance run, read from the collected pod stream (ADR-0020), newest
         * first.
         *
         * <p>A run is exactly one pod, whose name it recorded when it registered, so this route
         * resolves <code>run → pod</code> and hands off to <code>MonitoringService::resource_logs
         * </code> like every other <code>/logs</code> route. The <code>pod</code> query parameter
         * is accepted (the shared logs parameter set) but ignored — the run already pins one pod.
         *
         * <p>The query window defaults to the run's own span, so no <code>range</code> or <code>
         * start</code>/<code>end</code> is needed to read an old run; supplying both overrides it.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<ResourceLogsResponse> listDataContainerOptimizeRunLogs(
                final UUID dataContainerId,
                final UUID runId,
                final IcebergOptimizeListDataContainerOptimizeRunLogsOptions options,
                final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeListDataContainerOptimizeRunLogs(
                            dataContainerId, runId, options, requestOptions)
                    .sendRaw();
        }

        /**
         * Rolling outcome of this catalog's maintenance.
         *
         * <p>Read from the runs the console recorded, not from the metrics store: the runner is a
         * batch pod that is gone by the time anyone looks, so what it did is reported to us and
         * kept rather than scraped.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeSummary> retrieveDataContainerOptimizeSummary(
                final UUID dataContainerId) {
            return retrieveDataContainerOptimizeSummary(dataContainerId, RequestOptions.none());
        }

        /**
         * Rolling outcome of this catalog's maintenance.
         *
         * <p>Read from the runs the console recorded, not from the metrics store: the runner is a
         * batch pod that is gone by the time anyone looks, so what it did is reported to us and
         * kept rather than scraped.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeSummary> retrieveDataContainerOptimizeSummary(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeRetrieveDataContainerOptimizeSummary(dataContainerId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeRun> optimizeTriggerDataContainer(
                final UUID dataContainerId) {
            return optimizeTriggerDataContainer(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeRun> optimizeTriggerDataContainer(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return IcebergOptimize.this
                    .exchangeOptimizeTriggerDataContainer(dataContainerId, requestOptions)
                    .sendRaw();
        }
    }
}
