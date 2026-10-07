// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.AsyncPage;
import cloud.hyperfluid.AsyncPaginator;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreatePipelineRequestV2;
import cloud.hyperfluid.models.CreateRefRequest;
import cloud.hyperfluid.models.GetRunResponse;
import cloud.hyperfluid.models.ListRunsResponse;
import cloud.hyperfluid.models.PipelineDetailResponse;
import cloud.hyperfluid.models.PipelineResponseData;
import cloud.hyperfluid.models.PipelineStats;
import cloud.hyperfluid.models.PipelinesPage;
import cloud.hyperfluid.models.PipelinesStats;
import cloud.hyperfluid.models.Ref;
import cloud.hyperfluid.models.RefreshCredentialsSummary;
import cloud.hyperfluid.models.ResourceLogsResponse;
import cloud.hyperfluid.models.TestImapConnectionRequest;
import cloud.hyperfluid.models.TestImapConnectionResponse;
import cloud.hyperfluid.models.UpdatePipelineConfigRequest;
import cloud.hyperfluid.models.UpdatePipelineRequest;
import cloud.hyperfluid.models.UpdateRefRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code pipelines} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class PipelinesAsync {
    private final Pipelines sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public PipelinesAsync(Pipelines sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PipelinesPage> list(final UUID organizationId) {
        return list(organizationId, PipelinesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<PipelinesPage> list(
            final UUID organizationId, final PipelinesListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PipelinesPage> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, PipelinesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PipelinesPage> list(
            final UUID organizationId,
            final PipelinesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * Iterates over every item of {@link #list}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return every item, across pages
     */
    public AsyncPaginator<PipelineResponseData> listIter(final UUID organizationId) {
        return listIter(organizationId, PipelinesListOptions.none(), RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #list}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @return every item, across pages
     */
    public AsyncPaginator<PipelineResponseData> listIter(
            final UUID organizationId, final PipelinesListOptions options) {
        return listIter(organizationId, options, RequestOptions.none());
    }

    /**
     * Iterates over every item of {@link #list}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<PipelineResponseData> listIter(
            final UUID organizationId, final RequestOptions requestOptions) {
        return listIter(organizationId, PipelinesListOptions.none(), requestOptions);
    }

    /**
     * Iterates over every item of {@link #list}, fetching further pages on demand.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters, the first page's included
     * @param requestOptions headers, timeout and retries of each call
     * @return every item, across pages
     */
    public AsyncPaginator<PipelineResponseData> listIter(
            final UUID organizationId,
            final PipelinesListOptions options,
            final RequestOptions requestOptions) {
        return new AsyncPaginator<>(() -> pageOfList(organizationId, options, requestOptions));
    }

    private CompletableFuture<AsyncPage<PipelineResponseData>> pageOfList(
            final UUID organizationId,
            final PipelinesListOptions options,
            final RequestOptions requestOptions) {
        return list(organizationId, options, requestOptions)
                .thenApply(
                        response -> {
                            List<PipelineResponseData> items = Pipelines.itemsOfList(response);
                            Long next =
                                    Pipelines.nextOfList(
                                            response, items, options.page().orElse(0L));
                            return AsyncPage.of(
                                    items,
                                    next == null
                                            ? null
                                            : () ->
                                                    pageOfList(
                                                            organizationId,
                                                            options.toBuilder().page(next).build(),
                                                            requestOptions));
                        });
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PipelinesStats> getPipelinesStats(final UUID organizationId) {
        return getPipelinesStats(
                organizationId, PipelinesGetPipelinesStatsOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<PipelinesStats> getPipelinesStats(
            final UUID organizationId, final PipelinesGetPipelinesStatsOptions options) {
        return getPipelinesStats(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PipelinesStats> getPipelinesStats(
            final UUID organizationId, final RequestOptions requestOptions) {
        return getPipelinesStats(
                organizationId, PipelinesGetPipelinesStatsOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PipelinesStats> getPipelinesStats(
            final UUID organizationId,
            final PipelinesGetPipelinesStatsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeGetPipelinesStats(organizationId, options, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-imap-connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testImapConnectionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<TestImapConnectionResponse> testImapConnection(
            final UUID organizationId, final TestImapConnectionRequest testImapConnectionRequest) {
        return testImapConnection(organizationId, testImapConnectionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-imap-connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testImapConnectionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TestImapConnectionResponse> testImapConnection(
            final UUID organizationId,
            final TestImapConnectionRequest testImapConnectionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeTestImapConnection(
                        organizationId, testImapConnectionRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PipelineDetailResponse> retrieve(
            final UUID organizationId, final UUID pipelineId) {
        return retrieve(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PipelineDetailResponse> retrieve(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, pipelineId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID pipelineId) {
        return delete(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, pipelineId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param updatePipelineRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> update(
            final UUID organizationId,
            final UUID pipelineId,
            final UpdatePipelineRequest updatePipelineRequest) {
        return update(organizationId, pipelineId, updatePipelineRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param updatePipelineRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> update(
            final UUID organizationId,
            final UUID pipelineId,
            final UpdatePipelineRequest updatePipelineRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(
                        organizationId, pipelineId, updatePipelineRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Update a SharePoint or GDrive connector's settings - site/library/folder,
     * service-account/tenant credential, destination bucket/prefix, schedule - without recreating
     * the pipeline. See <code>UpdatePipelineConfigRequest</code>'s own doc comment for what stays
     * fixed (name, harbor, extraction) and why.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param updatePipelineConfigRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateConfig(
            final UUID organizationId,
            final UUID pipelineId,
            final UpdatePipelineConfigRequest updatePipelineConfigRequest) {
        return updateConfig(
                organizationId, pipelineId, updatePipelineConfigRequest, RequestOptions.none());
    }

    /**
     * Update a SharePoint or GDrive connector's settings - site/library/folder,
     * service-account/tenant credential, destination bucket/prefix, schedule - without recreating
     * the pipeline. See <code>UpdatePipelineConfigRequest</code>'s own doc comment for what stays
     * fixed (name, harbor, extraction) and why.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param updatePipelineConfigRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateConfig(
            final UUID organizationId,
            final UUID pipelineId,
            final UpdatePipelineConfigRequest updatePipelineConfigRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateConfig(
                        organizationId, pipelineId, updatePipelineConfigRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Re-resolves S3 credentials for every S3 connection in the pipeline CRD and patches the CRD
     * <code>spec.pipelineConfig.raw</code>. Intended to be called after an org has migrated off a
     * legacy DataDock to the shared per-Org RGW (#2228) so scheduled pipeline runs pick up the new
     * credentials without operator recreating the pipeline.
     *
     * <p>Returns: - <code>200</code> with the per-connection backing sources on success - <code>404
     * </code> if neither the DB row nor the CRD for the pipeline exists - <code>409</code> if the
     * pipeline currently has a run in <code>Running</code> status — swapping creds out from under a
     * running task would corrupt the in-flight transfer
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RefreshCredentialsSummary> refreshCredentials(
            final UUID organizationId, final UUID pipelineId) {
        return refreshCredentials(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * Re-resolves S3 credentials for every S3 connection in the pipeline CRD and patches the CRD
     * <code>spec.pipelineConfig.raw</code>. Intended to be called after an org has migrated off a
     * legacy DataDock to the shared per-Org RGW (#2228) so scheduled pipeline runs pick up the new
     * credentials without operator recreating the pipeline.
     *
     * <p>Returns: - <code>200</code> with the per-connection backing sources on success - <code>404
     * </code> if neither the DB row nor the CRD for the pipeline exists - <code>409</code> if the
     * pipeline currently has a run in <code>Running</code> status — swapping creds out from under a
     * running task would corrupt the in-flight transfer
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RefreshCredentialsSummary> refreshCredentials(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return sync.exchangeRefreshCredentials(organizationId, pipelineId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<String> countPipelineRefs(
            final UUID organizationId, final UUID pipelineId) {
        return countPipelineRefs(
                organizationId,
                pipelineId,
                PipelinesCountPipelineRefsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<String> countPipelineRefs(
            final UUID organizationId,
            final UUID pipelineId,
            final PipelinesCountPipelineRefsOptions options) {
        return countPipelineRefs(organizationId, pipelineId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> countPipelineRefs(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return countPipelineRefs(
                organizationId,
                pipelineId,
                PipelinesCountPipelineRefsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> countPipelineRefs(
            final UUID organizationId,
            final UUID pipelineId,
            final PipelinesCountPipelineRefsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeCountPipelineRefs(organizationId, pipelineId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> resume(final UUID organizationId, final UUID pipelineId) {
        return resume(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> resume(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return sync.exchangeResume(organizationId, pipelineId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ListRunsResponse> listRuns(
            final UUID organizationId, final UUID pipelineId) {
        return listRuns(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListRunsResponse> listRuns(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return sync.exchangeListRuns(organizationId, pipelineId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<GetRunResponse> retrieveRun(
            final UUID organizationId, final UUID pipelineId, final UUID runId) {
        return retrieveRun(organizationId, pipelineId, runId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<GetRunResponse> retrieveRun(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveRun(organizationId, pipelineId, runId, requestOptions)
                .sendAsync();
    }

    /**
     * List the logs of one pipeline run, newest first.
     *
     * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
     * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly one
     * pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream</code> and
     * <code>limit</code> all apply. The query window defaults to the run's own span, so no <code>
     * range</code> or <code>start</code>/<code>end</code> is needed to read an old run; supplying
     * both <code>start</code> and <code>end</code> overrides it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listRunLogs(
            final UUID organizationId, final UUID pipelineId, final UUID runId) {
        return listRunLogs(
                organizationId,
                pipelineId,
                runId,
                PipelinesListRunLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * List the logs of one pipeline run, newest first.
     *
     * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
     * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly one
     * pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream</code> and
     * <code>limit</code> all apply. The query window defaults to the run's own span, so no <code>
     * range</code> or <code>start</code>/<code>end</code> is needed to read an old run; supplying
     * both <code>start</code> and <code>end</code> overrides it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listRunLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final PipelinesListRunLogsOptions options) {
        return listRunLogs(organizationId, pipelineId, runId, options, RequestOptions.none());
    }

    /**
     * List the logs of one pipeline run, newest first.
     *
     * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
     * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly one
     * pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream</code> and
     * <code>limit</code> all apply. The query window defaults to the run's own span, so no <code>
     * range</code> or <code>start</code>/<code>end</code> is needed to read an old run; supplying
     * both <code>start</code> and <code>end</code> overrides it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listRunLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return listRunLogs(
                organizationId,
                pipelineId,
                runId,
                PipelinesListRunLogsOptions.none(),
                requestOptions);
    }

    /**
     * List the logs of one pipeline run, newest first.
     *
     * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
     * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly one
     * pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream</code> and
     * <code>limit</code> all apply. The query window defaults to the run's own span, so no <code>
     * range</code> or <code>start</code>/<code>end</code> is needed to read an old run; supplying
     * both <code>start</code> and <code>end</code> overrides it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ResourceLogsResponse> listRunLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final PipelinesListRunLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListRunLogs(organizationId, pipelineId, runId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PipelineStats> getPipelineStats(
            final UUID organizationId, final UUID pipelineId) {
        return getPipelineStats(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PipelineStats> getPipelineStats(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return sync.exchangeGetPipelineStats(organizationId, pipelineId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> suspend(final UUID organizationId, final UUID pipelineId) {
        return suspend(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> suspend(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return sync.exchangeSuspend(organizationId, pipelineId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> trigger(final UUID organizationId, final UUID pipelineId) {
        return trigger(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> trigger(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return sync.exchangeTrigger(organizationId, pipelineId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/refs/list}.
     *
     * @return the response body, once received
     */
    public CompletableFuture<List<Ref>> listRefsList() {
        return listRefsList(PipelinesListRefsListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/refs/list}.
     *
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<List<Ref>> listRefsList(final PipelinesListRefsListOptions options) {
        return listRefsList(options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/refs/list}.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Ref>> listRefsList(final RequestOptions requestOptions) {
        return listRefsList(PipelinesListRefsListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/refs/list}.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Ref>> listRefsList(
            final PipelinesListRefsListOptions options, final RequestOptions requestOptions) {
        return sync.exchangeListRefsList(options, requestOptions).sendAsync();
    }

    /**
     * Registers refs in bulk, each with the status its entry names (absent means <code>pending
     * </code>).
     *
     * <p>Insert-only: a <code>(pipeline_id, pipeline_checksum, key)</code> that already exists
     * keeps the status it has and is NOT returned, so the reply is the rows actually created and a
     * <code>200 []</code> means every key was already there. This route cannot promote an existing
     * ref.
     *
     * <p>On the external router the batch must name exactly one pipeline and must not be empty —
     * that is the resource the request is authorized against — and a body that breaks either rule
     * answers 422 without reaching the authorization decision.
     *
     * @param createRefRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<List<Ref>> createManyRefs(
            final List<CreateRefRequest> createRefRequest) {
        return createManyRefs(createRefRequest, RequestOptions.none());
    }

    /**
     * Registers refs in bulk, each with the status its entry names (absent means <code>pending
     * </code>).
     *
     * <p>Insert-only: a <code>(pipeline_id, pipeline_checksum, key)</code> that already exists
     * keeps the status it has and is NOT returned, so the reply is the rows actually created and a
     * <code>200 []</code> means every key was already there. This route cannot promote an existing
     * ref.
     *
     * <p>On the external router the batch must name exactly one pipeline and must not be empty —
     * that is the resource the request is authorized against — and a body that breaks either rule
     * answers 422 without reaching the authorization decision.
     *
     * @param createRefRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<Ref>> createManyRefs(
            final List<CreateRefRequest> createRefRequest, final RequestOptions requestOptions) {
        return sync.exchangeCreateManyRefs(createRefRequest, requestOptions).sendAsync();
    }

    /**
     * {@code PUT /api/v1/refs/{key}}.
     *
     * @param key the {@code key} path parameter
     * @param updateRefRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Ref> updateRef(
            final String key, final UpdateRefRequest updateRefRequest) {
        return updateRef(key, updateRefRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/v1/refs/{key}}.
     *
     * @param key the {@code key} path parameter
     * @param updateRefRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Ref> updateRef(
            final String key,
            final UpdateRefRequest updateRefRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateRef(key, updateRefRequest, requestOptions).sendAsync();
    }

    /**
     * Creates a pipeline CRD using the new V2 API with discriminated union
     *
     * @param createPipelineRequestV2 the request body
     * @return the response body, once received
     */
    public CompletableFuture<PipelineResponseData> create(
            final CreatePipelineRequestV2 createPipelineRequestV2) {
        return create(createPipelineRequestV2, RequestOptions.none());
    }

    /**
     * Creates a pipeline CRD using the new V2 API with discriminated union
     *
     * @param createPipelineRequestV2 the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PipelineResponseData> create(
            final CreatePipelineRequestV2 createPipelineRequestV2,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(createPipelineRequestV2, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelinesPage>> list(final UUID organizationId) {
            return list(organizationId, PipelinesListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelinesPage>> list(
                final UUID organizationId, final PipelinesListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelinesPage>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, PipelinesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelinesPage>> list(
                final UUID organizationId,
                final PipelinesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelinesStats>> getPipelinesStats(
                final UUID organizationId) {
            return getPipelinesStats(
                    organizationId,
                    PipelinesGetPipelinesStatsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelinesStats>> getPipelinesStats(
                final UUID organizationId, final PipelinesGetPipelinesStatsOptions options) {
            return getPipelinesStats(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelinesStats>> getPipelinesStats(
                final UUID organizationId, final RequestOptions requestOptions) {
            return getPipelinesStats(
                    organizationId, PipelinesGetPipelinesStatsOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelinesStats>> getPipelinesStats(
                final UUID organizationId,
                final PipelinesGetPipelinesStatsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeGetPipelinesStats(organizationId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-imap-connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testImapConnectionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TestImapConnectionResponse>> testImapConnection(
                final UUID organizationId,
                final TestImapConnectionRequest testImapConnectionRequest) {
            return testImapConnection(
                    organizationId, testImapConnectionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-imap-connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testImapConnectionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TestImapConnectionResponse>> testImapConnection(
                final UUID organizationId,
                final TestImapConnectionRequest testImapConnectionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeTestImapConnection(
                            organizationId, testImapConnectionRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelineDetailResponse>> retrieve(
                final UUID organizationId, final UUID pipelineId) {
            return retrieve(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelineDetailResponse>> retrieve(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, pipelineId, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID pipelineId) {
            return delete(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, pipelineId, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param updatePipelineRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> update(
                final UUID organizationId,
                final UUID pipelineId,
                final UpdatePipelineRequest updatePipelineRequest) {
            return update(organizationId, pipelineId, updatePipelineRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param updatePipelineRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> update(
                final UUID organizationId,
                final UUID pipelineId,
                final UpdatePipelineRequest updatePipelineRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(
                            organizationId, pipelineId, updatePipelineRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Update a SharePoint or GDrive connector's settings - site/library/folder,
         * service-account/tenant credential, destination bucket/prefix, schedule - without
         * recreating the pipeline. See <code>UpdatePipelineConfigRequest</code>'s own doc comment
         * for what stays fixed (name, harbor, extraction) and why.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param updatePipelineConfigRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateConfig(
                final UUID organizationId,
                final UUID pipelineId,
                final UpdatePipelineConfigRequest updatePipelineConfigRequest) {
            return updateConfig(
                    organizationId, pipelineId, updatePipelineConfigRequest, RequestOptions.none());
        }

        /**
         * Update a SharePoint or GDrive connector's settings - site/library/folder,
         * service-account/tenant credential, destination bucket/prefix, schedule - without
         * recreating the pipeline. See <code>UpdatePipelineConfigRequest</code>'s own doc comment
         * for what stays fixed (name, harbor, extraction) and why.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param updatePipelineConfigRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateConfig(
                final UUID organizationId,
                final UUID pipelineId,
                final UpdatePipelineConfigRequest updatePipelineConfigRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateConfig(
                            organizationId, pipelineId, updatePipelineConfigRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Re-resolves S3 credentials for every S3 connection in the pipeline CRD and patches the
         * CRD <code>spec.pipelineConfig.raw</code>. Intended to be called after an org has migrated
         * off a legacy DataDock to the shared per-Org RGW (#2228) so scheduled pipeline runs pick
         * up the new credentials without operator recreating the pipeline.
         *
         * <p>Returns: - <code>200</code> with the per-connection backing sources on success -
         * <code>404</code> if neither the DB row nor the CRD for the pipeline exists - <code>409
         * </code> if the pipeline currently has a run in <code>Running</code> status — swapping
         * creds out from under a running task would corrupt the in-flight transfer
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RefreshCredentialsSummary>> refreshCredentials(
                final UUID organizationId, final UUID pipelineId) {
            return refreshCredentials(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * Re-resolves S3 credentials for every S3 connection in the pipeline CRD and patches the
         * CRD <code>spec.pipelineConfig.raw</code>. Intended to be called after an org has migrated
         * off a legacy DataDock to the shared per-Org RGW (#2228) so scheduled pipeline runs pick
         * up the new credentials without operator recreating the pipeline.
         *
         * <p>Returns: - <code>200</code> with the per-connection backing sources on success -
         * <code>404</code> if neither the DB row nor the CRD for the pipeline exists - <code>409
         * </code> if the pipeline currently has a run in <code>Running</code> status — swapping
         * creds out from under a running task would corrupt the in-flight transfer
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RefreshCredentialsSummary>> refreshCredentials(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return sync.exchangeRefreshCredentials(organizationId, pipelineId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> countPipelineRefs(
                final UUID organizationId, final UUID pipelineId) {
            return countPipelineRefs(
                    organizationId,
                    pipelineId,
                    PipelinesCountPipelineRefsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> countPipelineRefs(
                final UUID organizationId,
                final UUID pipelineId,
                final PipelinesCountPipelineRefsOptions options) {
            return countPipelineRefs(organizationId, pipelineId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> countPipelineRefs(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return countPipelineRefs(
                    organizationId,
                    pipelineId,
                    PipelinesCountPipelineRefsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/refs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> countPipelineRefs(
                final UUID organizationId,
                final UUID pipelineId,
                final PipelinesCountPipelineRefsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeCountPipelineRefs(
                            organizationId, pipelineId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> resume(
                final UUID organizationId, final UUID pipelineId) {
            return resume(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/resume}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> resume(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return sync.exchangeResume(organizationId, pipelineId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListRunsResponse>> listRuns(
                final UUID organizationId, final UUID pipelineId) {
            return listRuns(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListRunsResponse>> listRuns(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return sync.exchangeListRuns(organizationId, pipelineId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GetRunResponse>> retrieveRun(
                final UUID organizationId, final UUID pipelineId, final UUID runId) {
            return retrieveRun(organizationId, pipelineId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<GetRunResponse>> retrieveRun(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveRun(organizationId, pipelineId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * List the logs of one pipeline run, newest first.
         *
         * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
         * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly
         * one pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream
         * </code> and <code>limit</code> all apply. The query window defaults to the run's own
         * span, so no <code>range</code> or <code>start</code>/<code>end</code> is needed to read
         * an old run; supplying both <code>start</code> and <code>end</code> overrides it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listRunLogs(
                final UUID organizationId, final UUID pipelineId, final UUID runId) {
            return listRunLogs(
                    organizationId,
                    pipelineId,
                    runId,
                    PipelinesListRunLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * List the logs of one pipeline run, newest first.
         *
         * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
         * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly
         * one pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream
         * </code> and <code>limit</code> all apply. The query window defaults to the run's own
         * span, so no <code>range</code> or <code>start</code>/<code>end</code> is needed to read
         * an old run; supplying both <code>start</code> and <code>end</code> overrides it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listRunLogs(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final PipelinesListRunLogsOptions options) {
            return listRunLogs(organizationId, pipelineId, runId, options, RequestOptions.none());
        }

        /**
         * List the logs of one pipeline run, newest first.
         *
         * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
         * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly
         * one pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream
         * </code> and <code>limit</code> all apply. The query window defaults to the run's own
         * span, so no <code>range</code> or <code>start</code>/<code>end</code> is needed to read
         * an old run; supplying both <code>start</code> and <code>end</code> overrides it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listRunLogs(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return listRunLogs(
                    organizationId,
                    pipelineId,
                    runId,
                    PipelinesListRunLogsOptions.none(),
                    requestOptions);
        }

        /**
         * List the logs of one pipeline run, newest first.
         *
         * <p>Scoped to the pod that executed the run, so the <code>pod</code> query parameter is
         * accepted (the shared logs parameter set) but **ignored** — the run already pins exactly
         * one pod. <code>search</code>, <code>level</code>, <code>container</code>, <code>stream
         * </code> and <code>limit</code> all apply. The query window defaults to the run's own
         * span, so no <code>range</code> or <code>start</code>/<code>end</code> is needed to read
         * an old run; supplying both <code>start</code> and <code>end</code> overrides it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listRunLogs(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final PipelinesListRunLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListRunLogs(
                            organizationId, pipelineId, runId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelineStats>> getPipelineStats(
                final UUID organizationId, final UUID pipelineId) {
            return getPipelineStats(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelineStats>> getPipelineStats(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return sync.exchangeGetPipelineStats(organizationId, pipelineId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> suspend(
                final UUID organizationId, final UUID pipelineId) {
            return suspend(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/suspend}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> suspend(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return sync.exchangeSuspend(organizationId, pipelineId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> trigger(
                final UUID organizationId, final UUID pipelineId) {
            return trigger(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> trigger(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return sync.exchangeTrigger(organizationId, pipelineId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/refs/list}.
         *
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Ref>>> listRefsList() {
            return listRefsList(PipelinesListRefsListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/refs/list}.
         *
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Ref>>> listRefsList(
                final PipelinesListRefsListOptions options) {
            return listRefsList(options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/refs/list}.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Ref>>> listRefsList(
                final RequestOptions requestOptions) {
            return listRefsList(PipelinesListRefsListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/refs/list}.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Ref>>> listRefsList(
                final PipelinesListRefsListOptions options, final RequestOptions requestOptions) {
            return sync.exchangeListRefsList(options, requestOptions).sendRawAsync();
        }

        /**
         * Registers refs in bulk, each with the status its entry names (absent means <code>pending
         * </code>).
         *
         * <p>Insert-only: a <code>(pipeline_id, pipeline_checksum, key)</code> that already exists
         * keeps the status it has and is NOT returned, so the reply is the rows actually created
         * and a <code>200 []</code> means every key was already there. This route cannot promote an
         * existing ref.
         *
         * <p>On the external router the batch must name exactly one pipeline and must not be empty
         * — that is the resource the request is authorized against — and a body that breaks either
         * rule answers 422 without reaching the authorization decision.
         *
         * @param createRefRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Ref>>> createManyRefs(
                final List<CreateRefRequest> createRefRequest) {
            return createManyRefs(createRefRequest, RequestOptions.none());
        }

        /**
         * Registers refs in bulk, each with the status its entry names (absent means <code>pending
         * </code>).
         *
         * <p>Insert-only: a <code>(pipeline_id, pipeline_checksum, key)</code> that already exists
         * keeps the status it has and is NOT returned, so the reply is the rows actually created
         * and a <code>200 []</code> means every key was already there. This route cannot promote an
         * existing ref.
         *
         * <p>On the external router the batch must name exactly one pipeline and must not be empty
         * — that is the resource the request is authorized against — and a body that breaks either
         * rule answers 422 without reaching the authorization decision.
         *
         * @param createRefRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<Ref>>> createManyRefs(
                final List<CreateRefRequest> createRefRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateManyRefs(createRefRequest, requestOptions).sendRawAsync();
        }

        /**
         * {@code PUT /api/v1/refs/{key}}.
         *
         * @param key the {@code key} path parameter
         * @param updateRefRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Ref>> updateRef(
                final String key, final UpdateRefRequest updateRefRequest) {
            return updateRef(key, updateRefRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/v1/refs/{key}}.
         *
         * @param key the {@code key} path parameter
         * @param updateRefRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Ref>> updateRef(
                final String key,
                final UpdateRefRequest updateRefRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateRef(key, updateRefRequest, requestOptions).sendRawAsync();
        }

        /**
         * Creates a pipeline CRD using the new V2 API with discriminated union
         *
         * @param createPipelineRequestV2 the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelineResponseData>> create(
                final CreatePipelineRequestV2 createPipelineRequestV2) {
            return create(createPipelineRequestV2, RequestOptions.none());
        }

        /**
         * Creates a pipeline CRD using the new V2 API with discriminated union
         *
         * @param createPipelineRequestV2 the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelineResponseData>> create(
                final CreatePipelineRequestV2 createPipelineRequestV2,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(createPipelineRequestV2, requestOptions).sendRawAsync();
        }
    }
}
