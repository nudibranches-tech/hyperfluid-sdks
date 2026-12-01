// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CodeEditQueuedMessageRequest;
import cloud.hyperfluid.models.CodeQueuedMessage;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code code.sessions.queue} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class CodeSessionsQueue {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CodeSessionsQueue(HyperfluidHttpClient client) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public List<CodeQueuedMessage> list(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return list(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<CodeQueuedMessage> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<CodeQueuedMessage>> exchangeList(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("queue")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<CodeQueuedMessage>>() {});
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param queueId the {@code queue_id} path parameter
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID queueId) {
        delete(organizationId, harborId, sessionId, queueId, RequestOptions.none());
    }

    /**
     * {@code DELETE
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param queueId the {@code queue_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID queueId,
            final RequestOptions requestOptions) {
        exchangeDelete(organizationId, harborId, sessionId, queueId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID queueId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(queueId, "queue_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("queue")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "queue_id",
                                        Utils.encodePathParam(
                                                "queue_id", queueId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param queueId the {@code queue_id} path parameter
     * @param codeEditQueuedMessageRequest the request body
     */
    public void update(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID queueId,
            final CodeEditQueuedMessageRequest codeEditQueuedMessageRequest) {
        update(
                organizationId,
                harborId,
                sessionId,
                queueId,
                codeEditQueuedMessageRequest,
                RequestOptions.none());
    }

    /**
     * {@code PATCH
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param queueId the {@code queue_id} path parameter
     * @param codeEditQueuedMessageRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void update(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID queueId,
            final CodeEditQueuedMessageRequest codeEditQueuedMessageRequest,
            final RequestOptions requestOptions) {
        exchangeUpdate(
                        organizationId,
                        harborId,
                        sessionId,
                        queueId,
                        codeEditQueuedMessageRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeUpdate(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID queueId,
            final CodeEditQueuedMessageRequest codeEditQueuedMessageRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(queueId, "queue_id");
        Objects.requireNonNull(codeEditQueuedMessageRequest, "body");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("queue")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "queue_id",
                                        Utils.encodePathParam(
                                                "queue_id", queueId, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(codeEditQueuedMessageRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/next}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param queueId the {@code queue_id} path parameter
     */
    public void next(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID queueId) {
        next(organizationId, harborId, sessionId, queueId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/next}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param queueId the {@code queue_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void next(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID queueId,
            final RequestOptions requestOptions) {
        exchangeNext(organizationId, harborId, sessionId, queueId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeNext(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID queueId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(queueId, "queue_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("queue")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "queue_id",
                                        Utils.encodePathParam(
                                                "queue_id", queueId, "simple", false)))
                        .addPathSegments("next")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/steer}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param queueId the {@code queue_id} path parameter
     */
    public void steer(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID queueId) {
        steer(organizationId, harborId, sessionId, queueId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/steer}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param queueId the {@code queue_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void steer(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID queueId,
            final RequestOptions requestOptions) {
        exchangeSteer(organizationId, harborId, sessionId, queueId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeSteer(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID queueId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(queueId, "queue_id");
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
                        .addPathSegments("code/sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .addPathSegments("queue")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "queue_id",
                                        Utils.encodePathParam(
                                                "queue_id", queueId, "simple", false)))
                        .addPathSegments("steer")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeQueuedMessage>> list(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return list(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeQueuedMessage>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessionsQueue.this
                    .exchangeList(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param queueId the {@code queue_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID queueId) {
            return delete(organizationId, harborId, sessionId, queueId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param queueId the {@code queue_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID queueId,
                final RequestOptions requestOptions) {
            return CodeSessionsQueue.this
                    .exchangeDelete(organizationId, harborId, sessionId, queueId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param queueId the {@code queue_id} path parameter
         * @param codeEditQueuedMessageRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID queueId,
                final CodeEditQueuedMessageRequest codeEditQueuedMessageRequest) {
            return update(
                    organizationId,
                    harborId,
                    sessionId,
                    queueId,
                    codeEditQueuedMessageRequest,
                    RequestOptions.none());
        }

        /**
         * {@code PATCH
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param queueId the {@code queue_id} path parameter
         * @param codeEditQueuedMessageRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> update(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID queueId,
                final CodeEditQueuedMessageRequest codeEditQueuedMessageRequest,
                final RequestOptions requestOptions) {
            return CodeSessionsQueue.this
                    .exchangeUpdate(
                            organizationId,
                            harborId,
                            sessionId,
                            queueId,
                            codeEditQueuedMessageRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/next}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param queueId the {@code queue_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> next(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID queueId) {
            return next(organizationId, harborId, sessionId, queueId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/next}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param queueId the {@code queue_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> next(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID queueId,
                final RequestOptions requestOptions) {
            return CodeSessionsQueue.this
                    .exchangeNext(organizationId, harborId, sessionId, queueId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/steer}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param queueId the {@code queue_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> steer(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID queueId) {
            return steer(organizationId, harborId, sessionId, queueId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/queue/{queue_id}/steer}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param queueId the {@code queue_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> steer(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID queueId,
                final RequestOptions requestOptions) {
            return CodeSessionsQueue.this
                    .exchangeSteer(organizationId, harborId, sessionId, queueId, requestOptions)
                    .sendRaw();
        }
    }
}
