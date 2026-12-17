// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CountRefRequest;
import cloud.hyperfluid.models.CreatePipelineRequestV2;
import cloud.hyperfluid.models.CreateRefRequest;
import cloud.hyperfluid.models.PipelineDetailResponse;
import cloud.hyperfluid.models.PipelineEditableConfig;
import cloud.hyperfluid.models.PipelineResponseData;
import cloud.hyperfluid.models.PipelinesPage;
import cloud.hyperfluid.models.Ref;
import cloud.hyperfluid.models.RefreshCredentialsSummary;
import cloud.hyperfluid.models.SetPipelineOffPeakRequest;
import cloud.hyperfluid.models.TestImapConnectionRequest;
import cloud.hyperfluid.models.TestImapConnectionResponse;
import cloud.hyperfluid.models.TestS3ConnectionRequest;
import cloud.hyperfluid.models.TestS3ConnectionResponse;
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

    private final PipelinesRunsAsync runs;

    private final PipelinesStatsApiAsync stats;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public PipelinesAsync(Pipelines sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.runs = new PipelinesRunsAsync(sync.runs());

        this.stats = new PipelinesStatsApiAsync(sync.stats());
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
     * The {@code runs} operations.
     *
     * @return the operations
     */
    public PipelinesRunsAsync runs() {
        return runs;
    }

    /**
     * The {@code stats} operations.
     *
     * @return the operations
     */
    public PipelinesStatsApiAsync stats() {
        return stats;
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the page, once received
     */
    public CompletableFuture<PipelinesListAsyncPage> list(final UUID organizationId) {
        return list(organizationId, PipelinesListOptions.none(), RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @return the page, once received
     */
    public CompletableFuture<PipelinesListAsyncPage> list(
            final UUID organizationId, final PipelinesListOptions options) {
        return list(organizationId, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<PipelinesListAsyncPage> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return list(organizationId, PipelinesListOptions.none(), requestOptions);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page, once received
     */
    public CompletableFuture<PipelinesListAsyncPage> list(
            final UUID organizationId,
            final PipelinesListOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, options, requestOptions)
                .sendAsync()
                .thenApply(
                        response -> pageOfList(response, organizationId, options, requestOptions));
    }

    private PipelinesListAsyncPage pageOfList(
            PipelinesPage response,
            final UUID organizationId,
            final PipelinesListOptions options,
            final RequestOptions requestOptions) {
        List<PipelineResponseData> items = Pipelines.itemsOfList(response);
        Long next = Pipelines.nextOfList(response, items, options.page().orElse(0L));
        return new PipelinesListAsyncPage(
                response,
                items,
                next == null
                        ? null
                        : () ->
                                list(
                                        organizationId,
                                        options.toBuilder().page(next).build(),
                                        requestOptions));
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
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-s3-connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testS3ConnectionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<TestS3ConnectionResponse> testS3Connection(
            final UUID organizationId, final TestS3ConnectionRequest testS3ConnectionRequest) {
        return testS3Connection(organizationId, testS3ConnectionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-s3-connection}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param testS3ConnectionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<TestS3ConnectionResponse> testS3Connection(
            final UUID organizationId,
            final TestS3ConnectionRequest testS3ConnectionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeTestS3Connection(
                        organizationId, testS3ConnectionRequest, requestOptions)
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
     * The settings of a pipeline as its edit form reads them, rebuilt from its stored definition. A
     * key stored inline is never returned: its field is listed in <code>literal_credentials</code>,
     * and an edit leaving it blank keeps it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<PipelineEditableConfig> retrieveConfig(
            final UUID organizationId, final UUID pipelineId) {
        return retrieveConfig(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * The settings of a pipeline as its edit form reads them, rebuilt from its stored definition. A
     * key stored inline is never returned: its field is listed in <code>literal_credentials</code>,
     * and an edit leaving it blank keeps it.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<PipelineEditableConfig> retrieveConfig(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveConfig(organizationId, pipelineId, requestOptions).sendAsync();
    }

    /**
     * Update a pipeline's settings without recreating it: every setting it was created with, or
     * only its schedule. See <code>UpdatePipelineConfigRequest</code>'s own doc comment for what
     * stays fixed (name, environment, schedule kind).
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
     * Update a pipeline's settings without recreating it: every setting it was created with, or
     * only its schedule. See <code>UpdatePipelineConfigRequest</code>'s own doc comment for what
     * stays fixed (name, environment, schedule kind).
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
     * Restrict a pipeline to the platform's off-peak windows, or lift the restriction (ADR-0084
     * D17).
     *
     * <p>A separate route rather than a field of the pipeline PATCH: that body is applied as
     * stated, so an omitted field there means "automatic", and a client that only suspends a
     * pipeline must not clear this setting.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param setPipelineOffPeakRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOffPeak(
            final UUID organizationId,
            final UUID pipelineId,
            final SetPipelineOffPeakRequest setPipelineOffPeakRequest) {
        return updateOffPeak(
                organizationId, pipelineId, setPipelineOffPeakRequest, RequestOptions.none());
    }

    /**
     * Restrict a pipeline to the platform's off-peak windows, or lift the restriction (ADR-0084
     * D17).
     *
     * <p>A separate route rather than a field of the pipeline PATCH: that body is applied as
     * stated, so an omitted field there means "automatic", and a client that only suspends a
     * pipeline must not clear this setting.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param setPipelineOffPeakRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateOffPeak(
            final UUID organizationId,
            final UUID pipelineId,
            final SetPipelineOffPeakRequest setPipelineOffPeakRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateOffPeak(
                        organizationId, pipelineId, setPipelineOffPeakRequest, requestOptions)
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
     * running task would corrupt the in-flight transfer - <code>409</code> if the pipeline's CR
     * runs outside its environment's namespace, where no refresh can reach it; deleting the
     * pipeline and creating it again can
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
     * running task would corrupt the in-flight transfer - <code>409</code> if the pipeline's CR
     * runs outside its environment's namespace, where no refresh can reach it; deleting the
     * pipeline and creating it again can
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
        return trigger(
                organizationId, pipelineId, PipelinesTriggerOptions.none(), RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<Void> trigger(
            final UUID organizationId,
            final UUID pipelineId,
            final PipelinesTriggerOptions options) {
        return trigger(organizationId, pipelineId, options, RequestOptions.none());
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
        return trigger(organizationId, pipelineId, PipelinesTriggerOptions.none(), requestOptions);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> trigger(
            final UUID organizationId,
            final UUID pipelineId,
            final PipelinesTriggerOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeTrigger(organizationId, pipelineId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/refs/count}.
     *
     * @param countRefRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<String> countRefs(final CountRefRequest countRefRequest) {
        return countRefs(countRefRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/refs/count}.
     *
     * @param countRefRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<String> countRefs(
            final CountRefRequest countRefRequest, final RequestOptions requestOptions) {
        return sync.exchangeCountRefs(countRefRequest, requestOptions).sendAsync();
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
         * The {@code runs} operations.
         *
         * @return the operations
         */
        public PipelinesRunsAsync.WithRawResponse runs() {
            return PipelinesAsync.this.runs.withRawResponse();
        }

        /**
         * The {@code stats} operations.
         *
         * @return the operations
         */
        public PipelinesStatsApiAsync.WithRawResponse stats() {
            return PipelinesAsync.this.stats.withRawResponse();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PipelinesListAsyncPage>> list(
                final UUID organizationId) {
            return list(organizationId, PipelinesListOptions.none(), RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PipelinesListAsyncPage>> list(
                final UUID organizationId, final PipelinesListOptions options) {
            return list(organizationId, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PipelinesListAsyncPage>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return list(organizationId, PipelinesListOptions.none(), requestOptions);
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page, once received
         */
        public CompletableFuture<ApiResponse<PipelinesListAsyncPage>> list(
                final UUID organizationId,
                final PipelinesListOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, options, requestOptions)
                    .sendRawAsync()
                    .thenApply(
                            response ->
                                    new ApiResponse<>(
                                            response.statusCode(),
                                            response.headers(),
                                            pageOfList(
                                                    response.body(),
                                                    organizationId,
                                                    options,
                                                    requestOptions)));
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
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-s3-connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testS3ConnectionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TestS3ConnectionResponse>> testS3Connection(
                final UUID organizationId, final TestS3ConnectionRequest testS3ConnectionRequest) {
            return testS3Connection(organizationId, testS3ConnectionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/test-s3-connection}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param testS3ConnectionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<TestS3ConnectionResponse>> testS3Connection(
                final UUID organizationId,
                final TestS3ConnectionRequest testS3ConnectionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeTestS3Connection(
                            organizationId, testS3ConnectionRequest, requestOptions)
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
         * The settings of a pipeline as its edit form reads them, rebuilt from its stored
         * definition. A key stored inline is never returned: its field is listed in <code>
         * literal_credentials</code>, and an edit leaving it blank keeps it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelineEditableConfig>> retrieveConfig(
                final UUID organizationId, final UUID pipelineId) {
            return retrieveConfig(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * The settings of a pipeline as its edit form reads them, rebuilt from its stored
         * definition. A key stored inline is never returned: its field is listed in <code>
         * literal_credentials</code>, and an edit leaving it blank keeps it.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<PipelineEditableConfig>> retrieveConfig(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveConfig(organizationId, pipelineId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Update a pipeline's settings without recreating it: every setting it was created with, or
         * only its schedule. See <code>UpdatePipelineConfigRequest</code>'s own doc comment for
         * what stays fixed (name, environment, schedule kind).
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
         * Update a pipeline's settings without recreating it: every setting it was created with, or
         * only its schedule. See <code>UpdatePipelineConfigRequest</code>'s own doc comment for
         * what stays fixed (name, environment, schedule kind).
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
         * Restrict a pipeline to the platform's off-peak windows, or lift the restriction (ADR-0084
         * D17).
         *
         * <p>A separate route rather than a field of the pipeline PATCH: that body is applied as
         * stated, so an omitted field there means "automatic", and a client that only suspends a
         * pipeline must not clear this setting.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param setPipelineOffPeakRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOffPeak(
                final UUID organizationId,
                final UUID pipelineId,
                final SetPipelineOffPeakRequest setPipelineOffPeakRequest) {
            return updateOffPeak(
                    organizationId, pipelineId, setPipelineOffPeakRequest, RequestOptions.none());
        }

        /**
         * Restrict a pipeline to the platform's off-peak windows, or lift the restriction (ADR-0084
         * D17).
         *
         * <p>A separate route rather than a field of the pipeline PATCH: that body is applied as
         * stated, so an omitted field there means "automatic", and a client that only suspends a
         * pipeline must not clear this setting.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param setPipelineOffPeakRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateOffPeak(
                final UUID organizationId,
                final UUID pipelineId,
                final SetPipelineOffPeakRequest setPipelineOffPeakRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateOffPeak(
                            organizationId, pipelineId, setPipelineOffPeakRequest, requestOptions)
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
         * creds out from under a running task would corrupt the in-flight transfer - <code>409
         * </code> if the pipeline's CR runs outside its environment's namespace, where no refresh
         * can reach it; deleting the pipeline and creating it again can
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
         * creds out from under a running task would corrupt the in-flight transfer - <code>409
         * </code> if the pipeline's CR runs outside its environment's namespace, where no refresh
         * can reach it; deleting the pipeline and creating it again can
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
            return trigger(
                    organizationId,
                    pipelineId,
                    PipelinesTriggerOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> trigger(
                final UUID organizationId,
                final UUID pipelineId,
                final PipelinesTriggerOptions options) {
            return trigger(organizationId, pipelineId, options, RequestOptions.none());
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
            return trigger(
                    organizationId, pipelineId, PipelinesTriggerOptions.none(), requestOptions);
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/trigger}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> trigger(
                final UUID organizationId,
                final UUID pipelineId,
                final PipelinesTriggerOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeTrigger(organizationId, pipelineId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/refs/count}.
         *
         * @param countRefRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> countRefs(
                final CountRefRequest countRefRequest) {
            return countRefs(countRefRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/refs/count}.
         *
         * @param countRefRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<String>> countRefs(
                final CountRefRequest countRefRequest, final RequestOptions requestOptions) {
            return sync.exchangeCountRefs(countRefRequest, requestOptions).sendRawAsync();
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
