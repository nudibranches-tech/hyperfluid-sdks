// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.RetryRequest;
import cloud.hyperfluid.models.RunTimelineView;
import cloud.hyperfluid.models.RunTranscriptView;
import cloud.hyperfluid.models.RunView;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.runs} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class YggdrasilRuns {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilRuns(HyperfluidHttpClient client) {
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
     * Try again, with a note if need be: the note becomes a review note of a Plan revision and the
     * last paragraph of the prompt.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param retryRequest the request body
     * @return the response body
     */
    public RunView retry(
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
     * @return the response body
     */
    public RunView retry(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RetryRequest retryRequest,
            final RequestOptions requestOptions) {
        return exchangeRetry(organizationId, harborId, runId, retryRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RunView> exchangeRetry(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RetryRequest retryRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(runId, "run_id");
        Objects.requireNonNull(retryRequest, "body");
        HttpUrl url =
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("retry")
                        .build();
        return client.call("POST", url)
                .json(retryRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "422")
                .options(requestOptions)
                .returning(RunView.class);
    }

    /**
     * Stop a run: the agent's turn is aborted and its Tasks go back to do.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @return the response body
     */
    public RunView stop(final UUID organizationId, final UUID harborId, final UUID runId) {
        return stop(organizationId, harborId, runId, RequestOptions.none());
    }

    /**
     * Stop a run: the agent's turn is aborted and its Tasks go back to do.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param runId the {@code run_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public RunView stop(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeStop(organizationId, harborId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RunView> exchangeStop(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(runId, "run_id");
        HttpUrl url =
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("stop")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(RunView.class);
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
     * @return the response body
     */
    public RunTimelineView retrieveTimeline(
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
     * @return the response body
     */
    public RunTimelineView retrieveTimeline(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveTimeline(organizationId, harborId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RunTimelineView> exchangeRetrieveTimeline(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(runId, "run_id");
        HttpUrl url =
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("timeline")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(RunTimelineView.class);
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
     * @return the response body
     */
    public RunTranscriptView retrieveTranscript(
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
     * @return the response body
     */
    public RunTranscriptView retrieveTranscript(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveTranscript(organizationId, harborId, runId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<RunTranscriptView> exchangeRetrieveTranscript(
            final UUID organizationId,
            final UUID harborId,
            final UUID runId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(runId, "run_id");
        HttpUrl url =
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
                        .addPathSegments("harbors")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "harbor_id",
                                        Utils.encodePathParam(
                                                "harbor_id", harborId, "simple", false)))
                        .addPathSegments("yggdrasil/runs")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "run_id",
                                        Utils.encodePathParam("run_id", runId, "simple", false)))
                        .addPathSegments("transcript")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(RunTranscriptView.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<RunView> retry(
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
         * @return the status, headers and body
         */
        public ApiResponse<RunView> retry(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RetryRequest retryRequest,
                final RequestOptions requestOptions) {
            return YggdrasilRuns.this
                    .exchangeRetry(organizationId, harborId, runId, retryRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * Stop a run: the agent's turn is aborted and its Tasks go back to do.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param runId the {@code run_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<RunView> stop(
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
         * @return the status, headers and body
         */
        public ApiResponse<RunView> stop(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return YggdrasilRuns.this
                    .exchangeStop(organizationId, harborId, runId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RunTimelineView> retrieveTimeline(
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
         * @return the status, headers and body
         */
        public ApiResponse<RunTimelineView> retrieveTimeline(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return YggdrasilRuns.this
                    .exchangeRetrieveTimeline(organizationId, harborId, runId, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<RunTranscriptView> retrieveTranscript(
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
         * @return the status, headers and body
         */
        public ApiResponse<RunTranscriptView> retrieveTranscript(
                final UUID organizationId,
                final UUID harborId,
                final UUID runId,
                final RequestOptions requestOptions) {
            return YggdrasilRuns.this
                    .exchangeRetrieveTranscript(organizationId, harborId, runId, requestOptions)
                    .sendRaw();
        }
    }
}
