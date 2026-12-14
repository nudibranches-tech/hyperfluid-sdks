// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.BuildRequest;
import cloud.hyperfluid.models.BuildStarted;
import cloud.hyperfluid.models.ProgressEvent;
import cloud.hyperfluid.streaming.EventStream;

import okhttp3.HttpUrl;

import java.util.Objects;
import java.util.UUID;

/**
 * The {@code yggdrasil.changes.build} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class YggdrasilChangesBuild {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public YggdrasilChangesBuild(HyperfluidHttpClient client) {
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
     * Build: the AI Tasks of the current Plan run in one run of the Builder ("Build it" first makes
     * the Plan of a contained Change); with no AI Task left, the head is built.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param changeId the {@code change_id} path parameter
     * @param buildRequest the request body
     * @return the response body
     */
    public BuildStarted create(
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
     * @return the response body
     */
    public BuildStarted create(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final BuildRequest buildRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, harborId, changeId, buildRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BuildStarted> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final BuildRequest buildRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(buildRequest, "body");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("build")
                        .build();
        return client.call("POST", url)
                .json(buildRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "502",
                        "503")
                .options(requestOptions)
                .returning(BuildStarted.class);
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
     * @return the response body
     */
    public EventStream<ProgressEvent> stream(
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
     * @return the response body
     */
    public EventStream<ProgressEvent> stream(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final BuildRequest buildRequest,
            final RequestOptions requestOptions) {
        return exchangeStream(organizationId, harborId, changeId, buildRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<EventStream<ProgressEvent>> exchangeStream(
            final UUID organizationId,
            final UUID harborId,
            final UUID changeId,
            final BuildRequest buildRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(changeId, "change_id");
        Objects.requireNonNull(buildRequest, "body");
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
                        .addPathSegments("yggdrasil/changes")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "change_id",
                                        Utils.encodePathParam(
                                                "change_id", changeId, "simple", false)))
                        .addPathSegments("build/stream")
                        .build();
        return client.call("POST", url)
                .json(buildRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningEvents(ProgressEvent.class);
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
         * @return the status, headers and body
         */
        public ApiResponse<BuildStarted> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<BuildStarted> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final BuildRequest buildRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChangesBuild.this
                    .exchangeCreate(
                            organizationId, harborId, changeId, buildRequest, requestOptions)
                    .sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<ProgressEvent>> stream(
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
         * @return the status, headers and body
         */
        public ApiResponse<EventStream<ProgressEvent>> stream(
                final UUID organizationId,
                final UUID harborId,
                final UUID changeId,
                final BuildRequest buildRequest,
                final RequestOptions requestOptions) {
            return YggdrasilChangesBuild.this
                    .exchangeStream(
                            organizationId, harborId, changeId, buildRequest, requestOptions)
                    .sendRaw();
        }
    }
}
