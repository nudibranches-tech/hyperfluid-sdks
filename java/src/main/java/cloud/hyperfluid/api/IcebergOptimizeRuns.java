// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.IcebergOptimizeRun;
import cloud.hyperfluid.models.LogLevel;
import cloud.hyperfluid.models.LogStream;
import cloud.hyperfluid.models.LogsInclude;
import cloud.hyperfluid.models.MetricsRange;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.SearchMode;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code iceberg_optimize.runs} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class IcebergOptimizeRuns {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public IcebergOptimizeRuns(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public IcebergOptimizeRun retrieve(final UUID dataContainerId, final UUID runId) {
        return retrieve(dataContainerId, runId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public IcebergOptimizeRun retrieve(
            final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
        return exchangeRetrieve(dataContainerId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<IcebergOptimizeRun> exchangeRetrieve(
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
    public ResourceLogsResponse listLogs(final UUID dataContainerId, final UUID runId) {
        return listLogs(
                dataContainerId,
                runId,
                IcebergOptimizeRunsListLogsOptions.none(),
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
    public ResourceLogsResponse listLogs(
            final UUID dataContainerId,
            final UUID runId,
            final IcebergOptimizeRunsListLogsOptions options) {
        return listLogs(dataContainerId, runId, options, RequestOptions.none());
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
    public ResourceLogsResponse listLogs(
            final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
        return listLogs(
                dataContainerId, runId, IcebergOptimizeRunsListLogsOptions.none(), requestOptions);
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
    public ResourceLogsResponse listLogs(
            final UUID dataContainerId,
            final UUID runId,
            final IcebergOptimizeRunsListLogsOptions options,
            final RequestOptions requestOptions) {
        return exchangeListLogs(dataContainerId, runId, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<ResourceLogsResponse> exchangeListLogs(
            final UUID dataContainerId,
            final UUID runId,
            final IcebergOptimizeRunsListLogsOptions options,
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
        LogsInclude value11 = options.include().orElse(null);
        if (value11 != null) {
            url.addQueryParameter("include", Utils.serializeQueryParam(value11));
        }
        return client.call("GET", url.build())
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "500",
                        "503",
                        "504")
                .options(requestOptions)
                .returning(ResourceLogsResponse.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeRun> retrieve(
                final UUID dataContainerId, final UUID runId) {
            return retrieve(dataContainerId, runId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<IcebergOptimizeRun> retrieve(
                final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
            return IcebergOptimizeRuns.this
                    .exchangeRetrieve(dataContainerId, runId, requestOptions)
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
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID dataContainerId, final UUID runId) {
            return listLogs(
                    dataContainerId,
                    runId,
                    IcebergOptimizeRunsListLogsOptions.none(),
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
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID dataContainerId,
                final UUID runId,
                final IcebergOptimizeRunsListLogsOptions options) {
            return listLogs(dataContainerId, runId, options, RequestOptions.none());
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
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
            return listLogs(
                    dataContainerId,
                    runId,
                    IcebergOptimizeRunsListLogsOptions.none(),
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
        public ApiResponse<ResourceLogsResponse> listLogs(
                final UUID dataContainerId,
                final UUID runId,
                final IcebergOptimizeRunsListLogsOptions options,
                final RequestOptions requestOptions) {
            return IcebergOptimizeRuns.this
                    .exchangeListLogs(dataContainerId, runId, options, requestOptions)
                    .sendRaw();
        }
    }
}
