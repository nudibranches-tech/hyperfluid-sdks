// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.RetryRequest;
import cloud.hyperfluid.models.RunTimelineView;
import cloud.hyperfluid.models.RunTranscriptView;
import cloud.hyperfluid.models.RunView;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.runs} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilRunsAsync {
    private final YggdrasilRuns sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilRunsAsync(YggdrasilRuns sync) {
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
     * Try again, with a note if need be: the note becomes a review note of a Plan revision and the
     * last paragraph of the prompt.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param retryRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<RunView> retry(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RetryRequest retryRequest) {
        return retry(organizationId, harborId, runId, retryRequest, RequestOptions.none());
    }

    /**
     * Try again, with a note if need be: the note becomes a review note of a Plan revision and the
     * last paragraph of the prompt.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param retryRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RunView> retry(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RetryRequest retryRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeRetry(organizationId, harborId, runId, retryRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Stop a run: the agent's turn is aborted and its Tasks go back to do.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RunView> stop(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return stop(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * Stop a run: the agent's turn is aborted and its Tasks go back to do.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RunView> stop(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeStop(organizationId, harborId, runId, requestOptions).sendAsync();
    }

    /**
     * Where the time and the tokens of a run went: each change of its status or stage with its
     * time, the Build of the commit it pushed and the moment its Preview was up, and the usage
     * split into fresh input, prompt cache read, prompt cache write and output, with the cost. The
     * steps of the Builder, with their duration, are the parts of the run's transcript.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RunTimelineView> retrieveTimeline(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return retrieveTimeline(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * Where the time and the tokens of a run went: each change of its status or stage with its
     * time, the Build of the commit it pushed and the moment its Preview was up, and the usage
     * split into fresh input, prompt cache read, prompt cache write and output, with the cost. The
     * steps of the Builder, with their duration, are the parts of the run's transcript.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RunTimelineView> retrieveTimeline(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveTimeline(organizationId, harborId, runId, requestOptions)
                .sendAsync();
    }

    /**
     * What the Builder did in a run, as kept (UX revision 9.9 F3): its messages, the commands it
     * ran with their output, the files it edited with their diff. Kept every 10 seconds while the
     * run works and at its end, so it reads after the workstation is gone. Empty, with no <code>
     * kept_at</code>, while nothing was kept. Answers with an <code>ETag</code>; a matching <code>
     * If-None-Match</code> gets a 304.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<RunTranscriptView> retrieveTranscript(
            final UUID organizationId, final UUID harborId, final UUID runId) {
        return retrieveTranscript(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * What the Builder did in a run, as kept (UX revision 9.9 F3): its messages, the commands it
     * ran with their output, the files it edited with their diff. Kept every 10 seconds while the
     * run works and at its end, so it reads after the workstation is gone. Empty, with no <code>
     * kept_at</code>, while nothing was kept. Answers with an <code>ETag</code>; a matching <code>
     * If-None-Match</code> gets a 304.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<RunTranscriptView> retrieveTranscript(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveTranscript(organizationId, harborId, runId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Try again, with a note if need be: the note becomes a review note of a Plan revision and
         * the last paragraph of the prompt.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param retryRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RunView>> retry(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RetryRequest retryRequest) {
            return retry(organizationId, harborId, runId, retryRequest, RequestOptions.none());
        }

        /**
         * Try again, with a note if need be: the note becomes a review note of a Plan revision and
         * the last paragraph of the prompt.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param retryRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RunView>> retry(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RetryRequest retryRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeRetry(organizationId, harborId, runId, retryRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Stop a run: the agent's turn is aborted and its Tasks go back to do.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RunView>> stop(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return stop(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * Stop a run: the agent's turn is aborted and its Tasks go back to do.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RunView>> stop(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeStop(organizationId, harborId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Where the time and the tokens of a run went: each change of its status or stage with its
         * time, the Build of the commit it pushed and the moment its Preview was up, and the usage
         * split into fresh input, prompt cache read, prompt cache write and output, with the cost.
         * The steps of the Builder, with their duration, are the parts of the run's transcript.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RunTimelineView>> retrieveTimeline(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return retrieveTimeline(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * Where the time and the tokens of a run went: each change of its status or stage with its
         * time, the Build of the commit it pushed and the moment its Preview was up, and the usage
         * split into fresh input, prompt cache read, prompt cache write and output, with the cost.
         * The steps of the Builder, with their duration, are the parts of the run's transcript.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RunTimelineView>> retrieveTimeline(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveTimeline(organizationId, harborId, runId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * What the Builder did in a run, as kept (UX revision 9.9 F3): its messages, the commands
         * it ran with their output, the files it edited with their diff. Kept every 10 seconds
         * while the run works and at its end, so it reads after the workstation is gone. Empty,
         * with no <code>kept_at</code>, while nothing was kept. Answers with an <code>ETag</code>;
         * a matching <code>If-None-Match</code> gets a 304.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RunTranscriptView>> retrieveTranscript(
                final UUID organizationId, final UUID harborId, final UUID runId) {
            return retrieveTranscript(organizationId, harborId, runId, RequestOptions.none());
        }

        /**
         * What the Builder did in a run, as kept (UX revision 9.9 F3): its messages, the commands
         * it ran with their output, the files it edited with their diff. Kept every 10 seconds
         * while the run works and at its end, so it reads after the workstation is gone. Empty,
         * with no <code>kept_at</code>, while nothing was kept. Answers with an <code>ETag</code>;
         * a matching <code>If-None-Match</code> gets a 304.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<RunTranscriptView>> retrieveTranscript(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveTranscript(organizationId, harborId, runId, requestOptions)
                    .sendRawAsync();
        }
    }
}
