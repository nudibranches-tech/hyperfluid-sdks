// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateNextflowCrdRequestBody;
import cloud.hyperfluid.models.LaunchNextflowRunRequestBody;
import cloud.hyperfluid.models.NextflowCrdResponse;
import cloud.hyperfluid.models.NextflowDefaultsResponse;
import cloud.hyperfluid.models.NextflowResponse;
import cloud.hyperfluid.models.NextflowRunDetailResponse;
import cloud.hyperfluid.models.NextflowRunResponse;
import cloud.hyperfluid.models.NextflowRunTaskResponse;
import cloud.hyperfluid.models.PatchNextflowCrdRequestBody;
import cloud.hyperfluid.streaming.EventStream;
import cloud.hyperfluid.streaming.SseEvent;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code nextflow} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class NextflowAsync {
    private final Nextflow sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public NextflowAsync(Nextflow sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<NextflowResponse>> list(
            final UUID organizationId, final UUID harborId) {
        return list(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<NextflowResponse>> list(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createNextflowCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<NextflowResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateNextflowCrdRequestBody createNextflowCrdRequestBody) {
        return createCrd(
                organizationId, harborId, createNextflowCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param createNextflowCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NextflowResponse> createCrd(
            final UUID organizationId,
            final UUID harborId,
            final CreateNextflowCrdRequestBody createNextflowCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateCrd(
                        organizationId, harborId, createNextflowCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<NextflowDefaultsResponse> listDefaults(
            final UUID organizationId, final UUID harborId) {
        return listDefaults(organizationId, harborId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NextflowDefaultsResponse> listDefaults(
            final UUID organizationId, final UUID harborId, final RequestOptions requestOptions) {
        return sync.exchangeListDefaults(organizationId, harborId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<NextflowResponse> retrieve(
            final UUID organizationId, final UUID nextflowId) {
        return retrieve(organizationId, nextflowId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NextflowResponse> retrieve(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, nextflowId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<NextflowCrdResponse> retrieveCrd(
            final UUID organizationId, final UUID nextflowId) {
        return retrieveCrd(organizationId, nextflowId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NextflowCrdResponse> retrieveCrd(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveCrd(organizationId, nextflowId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(final UUID organizationId, final UUID nextflowId) {
        return deleteCrd(organizationId, nextflowId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteCrd(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        return sync.exchangeDeleteCrd(organizationId, nextflowId, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param patchNextflowCrdRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID nextflowId,
            final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody) {
        return updateCrd(
                organizationId, nextflowId, patchNextflowCrdRequestBody, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param patchNextflowCrdRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> updateCrd(
            final UUID organizationId,
            final UUID nextflowId,
            final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdateCrd(
                        organizationId, nextflowId, patchNextflowCrdRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<NextflowRunResponse>> listRuns(
            final UUID organizationId, final UUID nextflowId) {
        return listRuns(organizationId, nextflowId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<NextflowRunResponse>> listRuns(
            final UUID organizationId, final UUID nextflowId, final RequestOptions requestOptions) {
        return sync.exchangeListRuns(organizationId, nextflowId, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param launchNextflowRunRequestBody the request body
     * @return the response body, once received
     */
    public CompletableFuture<NextflowRunResponse> createRun(
            final UUID organizationId,
            final UUID nextflowId,
            final LaunchNextflowRunRequestBody launchNextflowRunRequestBody) {
        return createRun(
                organizationId, nextflowId, launchNextflowRunRequestBody, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param launchNextflowRunRequestBody the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NextflowRunResponse> createRun(
            final UUID organizationId,
            final UUID nextflowId,
            final LaunchNextflowRunRequestBody launchNextflowRunRequestBody,
            final RequestOptions requestOptions) {
        return sync.exchangeCreateRun(
                        organizationId, nextflowId, launchNextflowRunRequestBody, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<NextflowRunDetailResponse> retrieveRun(
            final UUID organizationId, final UUID nextflowId, final UUID runId) {
        return retrieveRun(organizationId, nextflowId, runId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<NextflowRunDetailResponse> retrieveRun(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveRun(organizationId, nextflowId, runId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteRun(
            final UUID organizationId, final UUID nextflowId, final UUID runId) {
        return deleteRun(organizationId, nextflowId, runId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteRun(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteRun(organizationId, nextflowId, runId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> cancelRun(
            final UUID organizationId, final UUID nextflowId, final UUID runId) {
        return cancelRun(organizationId, nextflowId, runId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> cancelRun(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeCancelRun(organizationId, nextflowId, runId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listRunLogs(
            final UUID organizationId, final UUID nextflowId, final UUID runId) {
        return listRunLogs(
                organizationId,
                nextflowId,
                runId,
                NextflowListRunLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listRunLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final NextflowListRunLogsOptions options) {
        return listRunLogs(organizationId, nextflowId, runId, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listRunLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return listRunLogs(
                organizationId,
                nextflowId,
                runId,
                NextflowListRunLogsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listRunLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final NextflowListRunLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListRunLogs(organizationId, nextflowId, runId, options, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<NextflowRunTaskResponse>> listRunTasks(
            final UUID organizationId, final UUID nextflowId, final UUID runId) {
        return listRunTasks(organizationId, nextflowId, runId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<NextflowRunTaskResponse>> listRunTasks(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeListRunTasks(organizationId, nextflowId, runId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listRunTaskLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final String podName) {
        return listRunTaskLogs(
                organizationId,
                nextflowId,
                runId,
                podName,
                NextflowListRunTaskLogsOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param options the optional parameters
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listRunTaskLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final String podName,
            final NextflowListRunTaskLogsOptions options) {
        return listRunTaskLogs(
                organizationId, nextflowId, runId, podName, options, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listRunTaskLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final String podName,
            final RequestOptions requestOptions) {
        return listRunTaskLogs(
                organizationId,
                nextflowId,
                runId,
                podName,
                NextflowListRunTaskLogsOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param nextflowId the {@code nextflow_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param podName the {@code pod_name} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<SseEvent>> listRunTaskLogs(
            final UUID organizationId,
            final UUID nextflowId,
            final UUID runId,
            final String podName,
            final NextflowListRunTaskLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListRunTaskLogs(
                        organizationId, nextflowId, runId, podName, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextflowResponse>>> list(
                final UUID organizationId, final UUID harborId) {
            return list(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextflowResponse>>> list(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createNextflowCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateNextflowCrdRequestBody createNextflowCrdRequestBody) {
            return createCrd(
                    organizationId, harborId, createNextflowCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param createNextflowCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowResponse>> createCrd(
                final UUID organizationId,
                final UUID harborId,
                final CreateNextflowCrdRequestBody createNextflowCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateCrd(
                            organizationId, harborId, createNextflowCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowDefaultsResponse>> listDefaults(
                final UUID organizationId, final UUID harborId) {
            return listDefaults(organizationId, harborId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/nextflows/defaults}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowDefaultsResponse>> listDefaults(
                final UUID organizationId,
                final UUID harborId,
                final RequestOptions requestOptions) {
            return sync.exchangeListDefaults(organizationId, harborId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowResponse>> retrieve(
                final UUID organizationId, final UUID nextflowId) {
            return retrieve(organizationId, nextflowId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowResponse>> retrieve(
                final UUID organizationId,
                final UUID nextflowId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, nextflowId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowCrdResponse>> retrieveCrd(
                final UUID organizationId, final UUID nextflowId) {
            return retrieveCrd(organizationId, nextflowId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowCrdResponse>> retrieveCrd(
                final UUID organizationId,
                final UUID nextflowId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveCrd(organizationId, nextflowId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId, final UUID nextflowId) {
            return deleteCrd(organizationId, nextflowId, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteCrd(
                final UUID organizationId,
                final UUID nextflowId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteCrd(organizationId, nextflowId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param patchNextflowCrdRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID nextflowId,
                final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody) {
            return updateCrd(
                    organizationId, nextflowId, patchNextflowCrdRequestBody, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/crd}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param patchNextflowCrdRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> updateCrd(
                final UUID organizationId,
                final UUID nextflowId,
                final PatchNextflowCrdRequestBody patchNextflowCrdRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdateCrd(
                            organizationId, nextflowId, patchNextflowCrdRequestBody, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextflowRunResponse>>> listRuns(
                final UUID organizationId, final UUID nextflowId) {
            return listRuns(organizationId, nextflowId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextflowRunResponse>>> listRuns(
                final UUID organizationId,
                final UUID nextflowId,
                final RequestOptions requestOptions) {
            return sync.exchangeListRuns(organizationId, nextflowId, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param launchNextflowRunRequestBody the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowRunResponse>> createRun(
                final UUID organizationId,
                final UUID nextflowId,
                final LaunchNextflowRunRequestBody launchNextflowRunRequestBody) {
            return createRun(
                    organizationId,
                    nextflowId,
                    launchNextflowRunRequestBody,
                    RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param launchNextflowRunRequestBody the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowRunResponse>> createRun(
                final UUID organizationId,
                final UUID nextflowId,
                final LaunchNextflowRunRequestBody launchNextflowRunRequestBody,
                final RequestOptions requestOptions) {
            return sync.exchangeCreateRun(
                            organizationId,
                            nextflowId,
                            launchNextflowRunRequestBody,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowRunDetailResponse>> retrieveRun(
                final UUID organizationId, final UUID nextflowId, final UUID runId) {
            return retrieveRun(organizationId, nextflowId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<NextflowRunDetailResponse>> retrieveRun(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveRun(organizationId, nextflowId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteRun(
                final UUID organizationId, final UUID nextflowId, final UUID runId) {
            return deleteRun(organizationId, nextflowId, runId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> deleteRun(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteRun(organizationId, nextflowId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> cancelRun(
                final UUID organizationId, final UUID nextflowId, final UUID runId) {
            return cancelRun(organizationId, nextflowId, runId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/cancel}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> cancelRun(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeCancelRun(organizationId, nextflowId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listRunLogs(
                final UUID organizationId, final UUID nextflowId, final UUID runId) {
            return listRunLogs(
                    organizationId,
                    nextflowId,
                    runId,
                    NextflowListRunLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listRunLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final NextflowListRunLogsOptions options) {
            return listRunLogs(organizationId, nextflowId, runId, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listRunLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return listRunLogs(
                    organizationId,
                    nextflowId,
                    runId,
                    NextflowListRunLogsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listRunLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final NextflowListRunLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListRunLogs(
                            organizationId, nextflowId, runId, options, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextflowRunTaskResponse>>> listRunTasks(
                final UUID organizationId, final UUID nextflowId, final UUID runId) {
            return listRunTasks(organizationId, nextflowId, runId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NextflowRunTaskResponse>>> listRunTasks(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeListRunTasks(organizationId, nextflowId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listRunTaskLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final String podName) {
            return listRunTaskLogs(
                    organizationId,
                    nextflowId,
                    runId,
                    podName,
                    NextflowListRunTaskLogsOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param options the optional parameters
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listRunTaskLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final String podName,
                final NextflowListRunTaskLogsOptions options) {
            return listRunTaskLogs(
                    organizationId, nextflowId, runId, podName, options, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listRunTaskLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final String podName,
                final RequestOptions requestOptions) {
            return listRunTaskLogs(
                    organizationId,
                    nextflowId,
                    runId,
                    podName,
                    NextflowListRunTaskLogsOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/nextflows/{nextflow_id}/runs/{run_id}/tasks/{pod_name}/logs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param nextflowId the {@code nextflow_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param podName the {@code pod_name} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<SseEvent>>> listRunTaskLogs(
                final UUID organizationId,
                final UUID nextflowId,
                final UUID runId,
                final String podName,
                final NextflowListRunTaskLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListRunTaskLogs(
                            organizationId, nextflowId, runId, podName, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
