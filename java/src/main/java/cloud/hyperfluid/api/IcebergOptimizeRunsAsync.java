// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.IcebergOptimizeRun;
import cloud.hyperfluid.models.ResourceLogsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_optimize.runs} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergOptimizeRunsAsync {
    private final IcebergOptimizeRuns sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergOptimizeRunsAsync(IcebergOptimizeRuns sync) {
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
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeRun> retrieve(
            final UUID dataContainerId, final UUID runId) {
        return retrieve(dataContainerId, runId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeRun> retrieve(
            final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(dataContainerId, runId, requestOptions).sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID dataContainerId, final UUID runId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID dataContainerId,
            final UUID runId,
            final IcebergOptimizeRunsListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(dataContainerId, runId, options, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeRun>> retrieve(
                final UUID dataContainerId, final UUID runId) {
            return retrieve(dataContainerId, runId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeRun>> retrieve(
                final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(dataContainerId, runId, requestOptions).sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID dataContainerId,
                final UUID runId,
                final IcebergOptimizeRunsListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(dataContainerId, runId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
