// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.BuildRequest;
import cloud.hyperfluid.models.BuildStarted;
import cloud.hyperfluid.models.ProgressEvent;
import cloud.hyperfluid.streaming.EventStream;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code yggdrasil.changes.build} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class YggdrasilChangesBuildAsync {
    private final YggdrasilChangesBuild sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public YggdrasilChangesBuildAsync(YggdrasilChangesBuild sync) {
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
     * Build: the AI Tasks of the current Plan run in one run of the Builder ("Build it" first makes
     * the Plan of a contained Change); with no AI Task left, the head is built.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param buildRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<BuildStarted> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final BuildRequest buildRequest) {
        return create(organizationId, harborId, changeId, buildRequest, RequestOptions.none());
    }

    /**
     * Build: the AI Tasks of the current Plan run in one run of the Builder ("Build it" first makes
     * the Plan of a contained Change); with no AI Task left, the head is built.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param buildRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<BuildStarted> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final BuildRequest buildRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, harborId, changeId, buildRequest, requestOptions)
                .sendAsync();
    }

    /**
     * Start the Builder as <code>POST .../changes/{change_id}/build</code> does, step by step:
     * <code>steps</code>, a <code>step</code> as each begins (the plan when there is none yet, then
     * the Builder), <code>started</code>, then <code>done</code>, or <code>failed</code> with the
     * refusal of the step under way.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param buildRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<ProgressEvent>> stream(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final BuildRequest buildRequest) {
        return stream(organizationId, harborId, changeId, buildRequest, RequestOptions.none());
    }

    /**
     * Start the Builder as <code>POST .../changes/{change_id}/build</code> does, step by step:
     * <code>steps</code>, a <code>step</code> as each begins (the plan when there is none yet, then
     * the Builder), <code>started</code>, then <code>done</code>, or <code>failed</code> with the
     * refusal of the step under way.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param buildRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<EventStream<ProgressEvent>> stream(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final BuildRequest buildRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeStream(organizationId, harborId, changeId, buildRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * Build: the AI Tasks of the current Plan run in one run of the Builder ("Build it" first
         * makes the Plan of a contained Change); with no AI Task left, the head is built.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param buildRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuildStarted>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final BuildRequest buildRequest) {
            return create(organizationId, harborId, changeId, buildRequest, RequestOptions.none());
        }

        /**
         * Build: the AI Tasks of the current Plan run in one run of the Builder ("Build it" first
         * makes the Plan of a contained Change); with no AI Task left, the head is built.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param buildRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BuildStarted>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final BuildRequest buildRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId, harborId, changeId, buildRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * Start the Builder as <code>POST .../changes/{change_id}/build</code> does, step by step:
         * <code>steps</code>, a <code>step</code> as each begins (the plan when there is none yet,
         * then the Builder), <code>started</code>, then <code>done</code>, or <code>failed</code>
         * with the refusal of the step under way.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param buildRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<ProgressEvent>>> stream(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final BuildRequest buildRequest) {
            return stream(organizationId, harborId, changeId, buildRequest, RequestOptions.none());
        }

        /**
         * Start the Builder as <code>POST .../changes/{change_id}/build</code> does, step by step:
         * <code>steps</code>, a <code>step</code> as each begins (the plan when there is none yet,
         * then the Builder), <code>started</code>, then <code>done</code>, or <code>failed</code>
         * with the refusal of the step under way.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param changeId the {@code change_id} path parameter
         * @param buildRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<EventStream<ProgressEvent>>> stream(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final BuildRequest buildRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeStream(
                            organizationId, harborId, changeId, buildRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
