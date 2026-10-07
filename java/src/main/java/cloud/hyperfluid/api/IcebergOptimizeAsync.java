// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.IcebergOptimizeConfig;
import cloud.hyperfluid.models.IcebergOptimizeRun;
import cloud.hyperfluid.models.IcebergOptimizeSummary;
import cloud.hyperfluid.models.OptimizeStatusAck;
import cloud.hyperfluid.models.RegisterOptimizeRunRequest;
import cloud.hyperfluid.models.RegisterOptimizeRunResponse;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.UpdateOptimizeRunStatusRequest;
import cloud.hyperfluid.models.UpsertOptimizeConfigRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code iceberg_optimize} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class IcebergOptimizeAsync {
    private final IcebergOptimize sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public IcebergOptimizeAsync(IcebergOptimize sync) {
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
     * The runner announcing itself before it touches a table.
     *
     * <p>This is what makes a SCHEDULED run visible: nothing else creates a row for it. It also
     * hands the runner back the snapshot each table was left at by the last successful run, which
     * is what <code>skip_unchanged</code> compares against.
     *
     * @param optimizeName the {@code optimize_name} path parameter
     * @param registerOptimizeRunRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<RegisterOptimizeRunResponse> createRun(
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
     * @return the response body, once received
     */
    public CompletableFuture<RegisterOptimizeRunResponse> createRun(
            final String optimizeName,
            final RegisterOptimizeRunRequest registerOptimizeRunRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateRun(optimizeName, registerOptimizeRunRequest, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<OptimizeStatusAck> updateRunStatus(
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
     * @return the response body, once received
     */
    public CompletableFuture<OptimizeStatusAck> updateRunStatus(
            final String optimizeName,
            final UUID runId,
            final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateRunStatus(
                        optimizeName, runId, updateOptimizeRunStatusRequest, requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<OptimizeStatusAck> updateStatus(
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
     * @return the response body, once received
     */
    public CompletableFuture<OptimizeStatusAck> updateStatus(
            final String optimizeName,
            final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateStatus(
                        optimizeName, updateOptimizeRunStatusRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeConfig> retrieveDataContainerOptimize(
            final UUID dataContainerId) {
        return retrieveDataContainerOptimize(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeConfig> retrieveDataContainerOptimize(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDataContainerOptimize(dataContainerId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param upsertOptimizeConfigRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeConfig> updateDataContainerOptimize(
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
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeConfig> updateDataContainerOptimize(
            final UUID dataContainerId,
            final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateDataContainerOptimize(
                        dataContainerId, upsertOptimizeConfigRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerOptimize(final UUID dataContainerId) {
        return deleteDataContainerOptimize(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteDataContainerOptimize(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteDataContainerOptimize(dataContainerId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<IcebergOptimizeRun>> listDataContainerOptimizeHistory(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<IcebergOptimizeRun>> listDataContainerOptimizeHistory(
            final UUID dataContainerId,
            final IcebergOptimizeListDataContainerOptimizeHistoryOptions options) {
        return listDataContainerOptimizeHistory(dataContainerId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<IcebergOptimizeRun>> listDataContainerOptimizeHistory(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<IcebergOptimizeRun>> listDataContainerOptimizeHistory(
            final UUID dataContainerId,
            final IcebergOptimizeListDataContainerOptimizeHistoryOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDataContainerOptimizeHistory(
                        dataContainerId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeRun> retrieveDataContainerOptimizeRun(
            final UUID dataContainerId, final UUID runId) {
        return retrieveDataContainerOptimizeRun(dataContainerId, runId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeRun> retrieveDataContainerOptimizeRun(
            final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDataContainerOptimizeRun(dataContainerId, runId, requestOptions)
                .sendAsync();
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
    public CompletableFuture<ResourceLogsResponse> listDataContainerOptimizeRunLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listDataContainerOptimizeRunLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listDataContainerOptimizeRunLogs(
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
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listDataContainerOptimizeRunLogs(
            final UUID dataContainerId,
            final UUID runId,
            final IcebergOptimizeListDataContainerOptimizeRunLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListDataContainerOptimizeRunLogs(
                        dataContainerId, runId, options, requestOptions)
                .sendAsync();
    }

    /**
     * Rolling outcome of this catalog's maintenance.
     *
     * <p>Read from the runs the console recorded, not from the metrics store: the runner is a batch
     * pod that is gone by the time anyone looks, so what it did is reported to us and kept rather
     * than scraped.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeSummary> retrieveDataContainerOptimizeSummary(
            final UUID dataContainerId) {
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
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeSummary> retrieveDataContainerOptimizeSummary(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveDataContainerOptimizeSummary(dataContainerId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeRun> optimizeTriggerDataContainer(
            final UUID dataContainerId) {
        return optimizeTriggerDataContainer(dataContainerId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
     *
     * @param dataContainerId the {@code data_container_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<IcebergOptimizeRun> optimizeTriggerDataContainer(
            final UUID dataContainerId, final RequestOptions requestOptions) {
        return sync.exchangeOptimizeTriggerDataContainer(dataContainerId, requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegisterOptimizeRunResponse>> createRun(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RegisterOptimizeRunResponse>> createRun(
                final String optimizeName,
                final RegisterOptimizeRunRequest registerOptimizeRunRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateRun(optimizeName, registerOptimizeRunRequest, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OptimizeStatusAck>> updateRunStatus(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OptimizeStatusAck>> updateRunStatus(
                final String optimizeName,
                final UUID runId,
                final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateRunStatus(
                            optimizeName, runId, updateOptimizeRunStatusRequest, requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OptimizeStatusAck>> updateStatus(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<OptimizeStatusAck>> updateStatus(
                final String optimizeName,
                final UpdateOptimizeRunStatusRequest updateOptimizeRunStatusRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateStatus(
                            optimizeName, updateOptimizeRunStatusRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeConfig>> retrieveDataContainerOptimize(
                final UUID dataContainerId) {
            return retrieveDataContainerOptimize(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeConfig>> retrieveDataContainerOptimize(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDataContainerOptimize(dataContainerId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param upsertOptimizeConfigRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeConfig>> updateDataContainerOptimize(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeConfig>> updateDataContainerOptimize(
                final UUID dataContainerId,
                final UpsertOptimizeConfigRequest upsertOptimizeConfigRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateDataContainerOptimize(
                            dataContainerId, upsertOptimizeConfigRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerOptimize(
                final UUID dataContainerId) {
            return deleteDataContainerOptimize(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/data-containers/{data_container_id}/optimize}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteDataContainerOptimize(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeDeleteDataContainerOptimize(dataContainerId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/history}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<IcebergOptimizeRun>>>
                listDataContainerOptimizeHistory(final UUID dataContainerId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<IcebergOptimizeRun>>>
                listDataContainerOptimizeHistory(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<IcebergOptimizeRun>>>
                listDataContainerOptimizeHistory(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<IcebergOptimizeRun>>>
                listDataContainerOptimizeHistory(
                        final UUID dataContainerId,
                        final IcebergOptimizeListDataContainerOptimizeHistoryOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListDataContainerOptimizeHistory(
                            dataContainerId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeRun>> retrieveDataContainerOptimizeRun(
                final UUID dataContainerId, final UUID runId) {
            return retrieveDataContainerOptimizeRun(dataContainerId, runId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeRun>> retrieveDataContainerOptimizeRun(
                final UUID dataContainerId, final UUID runId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDataContainerOptimizeRun(
                            dataContainerId, runId, requestOptions)
                    .sendRawAsync();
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
        public CompletableFuture<ApiResponse<ResourceLogsResponse>>
                listDataContainerOptimizeRunLogs(final UUID dataContainerId, final UUID runId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>>
                listDataContainerOptimizeRunLogs(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>>
                listDataContainerOptimizeRunLogs(
                        final UUID dataContainerId,
                        final UUID runId,
                        final RequestOptions requestOptions) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>>
                listDataContainerOptimizeRunLogs(
                        final UUID dataContainerId,
                        final UUID runId,
                        final IcebergOptimizeListDataContainerOptimizeRunLogsOptions options,
                        final RequestOptions requestOptions) {
            return sync.exchangeListDataContainerOptimizeRunLogs(
                            dataContainerId, runId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Rolling outcome of this catalog's maintenance.
         *
         * <p>Read from the runs the console recorded, not from the metrics store: the runner is a
         * batch pod that is gone by the time anyone looks, so what it did is reported to us and
         * kept rather than scraped.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeSummary>>
                retrieveDataContainerOptimizeSummary(final UUID dataContainerId) {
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeSummary>>
                retrieveDataContainerOptimizeSummary(
                        final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveDataContainerOptimizeSummary(
                            dataContainerId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeRun>> optimizeTriggerDataContainer(
                final UUID dataContainerId) {
            return optimizeTriggerDataContainer(dataContainerId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/data-containers/{data_container_id}/optimize/trigger}.
         *
         * @param dataContainerId the {@code data_container_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<IcebergOptimizeRun>> optimizeTriggerDataContainer(
                final UUID dataContainerId, final RequestOptions requestOptions) {
            return sync.exchangeOptimizeTriggerDataContainer(dataContainerId, requestOptions)
                    .sendRawAsync();
        }
    }
}
