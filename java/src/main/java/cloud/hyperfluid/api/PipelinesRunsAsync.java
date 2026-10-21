// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.GetRunResponse;
import cloud.hyperfluid.models.ListRunsResponse;
import cloud.hyperfluid.models.ResourceLogsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code pipelines.runs} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class PipelinesRunsAsync {
    private final PipelinesRuns sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public PipelinesRunsAsync(PipelinesRuns sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<ListRunsResponse> list(
            final UUID organizationId, final UUID pipelineId) {
        return list(organizationId, pipelineId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<ListRunsResponse> list(
            final UUID organizationId, final UUID pipelineId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, pipelineId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param pipelineId the {@code pipeline_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<GetRunResponse> retrieve(
            final UUID organizationId, final UUID pipelineId, final UUID runId) {
        return retrieve(organizationId, pipelineId, runId, RequestOptions.none());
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
    public CompletableFuture<GetRunResponse> retrieve(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, pipelineId, runId, requestOptions).sendAsync();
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
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId, final UUID pipelineId, final UUID runId) {
        return listLogs(
                organizationId,
                pipelineId,
                runId,
                PipelinesRunsListLogsOptions.none(),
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
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final PipelinesRunsListLogsOptions options) {
        return listLogs(organizationId, pipelineId, runId, options, RequestOptions.none());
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
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return listLogs(
                organizationId,
                pipelineId,
                runId,
                PipelinesRunsListLogsOptions.none(),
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
    public CompletableFuture<ResourceLogsResponse> listLogs(
            final UUID organizationId,
            final UUID pipelineId,
            final UUID runId,
            final PipelinesRunsListLogsOptions options,
            final RequestOptions requestOptions) {
        return sync.exchangeListLogs(organizationId, pipelineId, runId, options, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListRunsResponse>> list(
                final UUID organizationId, final UUID pipelineId) {
            return list(organizationId, pipelineId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param pipelineId the {@code pipeline_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<ListRunsResponse>> list(
                final UUID organizationId,
                final UUID pipelineId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, pipelineId, requestOptions).sendRawAsync();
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
        public CompletableFuture<ApiResponse<GetRunResponse>> retrieve(
                final UUID organizationId, final UUID pipelineId, final UUID runId) {
            return retrieve(organizationId, pipelineId, runId, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<GetRunResponse>> retrieve(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, pipelineId, runId, requestOptions)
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
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId, final UUID pipelineId, final UUID runId) {
            return listLogs(
                    organizationId,
                    pipelineId,
                    runId,
                    PipelinesRunsListLogsOptions.none(),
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
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final PipelinesRunsListLogsOptions options) {
            return listLogs(organizationId, pipelineId, runId, options, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return listLogs(
                    organizationId,
                    pipelineId,
                    runId,
                    PipelinesRunsListLogsOptions.none(),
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
        public CompletableFuture<ApiResponse<ResourceLogsResponse>> listLogs(
                final UUID organizationId,
                final UUID pipelineId,
                final UUID runId,
                final PipelinesRunsListLogsOptions options,
                final RequestOptions requestOptions) {
            return sync.exchangeListLogs(organizationId, pipelineId, runId, options, requestOptions)
                    .sendRawAsync();
        }
    }
}
