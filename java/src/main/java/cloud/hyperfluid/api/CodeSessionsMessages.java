// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.CodeMessage;
import cloud.hyperfluid.models.CodeSendMessageRequest;
import cloud.hyperfluid.models.CodeSendMessageResponse;
import cloud.hyperfluid.streaming.BinaryResponse;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code code.sessions.messages} operations, blocking. {@link #withRawResponse()} has the same
 * methods returning the status and headers along with the body.
 */
public final class CodeSessionsMessages {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CodeSessionsMessages(HyperfluidHttpClient client) {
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public List<CodeMessage> list(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return list(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<CodeMessage> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<CodeMessage>> exchangeList(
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
                        .addPathSegments("messages")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(new TypeReference<List<CodeMessage>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param codeSendMessageRequest the request body
     * @return the response body
     */
    public CodeSendMessageResponse create(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSendMessageRequest codeSendMessageRequest) {
        return create(
                organizationId, harborId, sessionId, codeSendMessageRequest, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param codeSendMessageRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CodeSendMessageResponse create(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSendMessageRequest codeSendMessageRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId, harborId, sessionId, codeSendMessageRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeSendMessageResponse> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final CodeSendMessageRequest codeSendMessageRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(codeSendMessageRequest, "body");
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
                        .addPathSegments("messages")
                        .build();
        return client.call("POST", url)
                .json(codeSendMessageRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(CodeSendMessageResponse.class);
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages/{mid}/parts/{pid}/content}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param mid the {@code mid} path parameter
     * @param pid the {@code pid} path parameter
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrievePartContent(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String mid,
            final String pid) {
        return retrievePartContent(
                organizationId, harborId, sessionId, mid, pid, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages/{mid}/parts/{pid}/content}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param mid the {@code mid} path parameter
     * @param pid the {@code pid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it
     */
    public BinaryResponse retrievePartContent(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String mid,
            final String pid,
            final RequestOptions requestOptions) {
        return exchangeRetrievePartContent(
                        organizationId, harborId, sessionId, mid, pid, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<BinaryResponse> exchangeRetrievePartContent(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String mid,
            final String pid,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(mid, "mid");
        Objects.requireNonNull(pid, "pid");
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
                        .addPathSegments("messages")
                        .addPathSegment(Utils.pathSegment("mid", mid))
                        .addPathSegments("parts")
                        .addPathSegment(Utils.pathSegment("pid", pid))
                        .addPathSegments("content")
                        .build();
        return client.call("GET", url)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "413",
                        "429")
                .options(requestOptions)
                .returningBinary();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeMessage>> list(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return list(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeMessage>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessionsMessages.this
                    .exchangeList(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param codeSendMessageRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CodeSendMessageResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSendMessageRequest codeSendMessageRequest) {
            return create(
                    organizationId,
                    harborId,
                    sessionId,
                    codeSendMessageRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param codeSendMessageRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CodeSendMessageResponse> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final CodeSendMessageRequest codeSendMessageRequest,
                final RequestOptions requestOptions) {
            return CodeSessionsMessages.this
                    .exchangeCreate(
                            organizationId,
                            harborId,
                            sessionId,
                            codeSendMessageRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages/{mid}/parts/{pid}/content}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param mid the {@code mid} path parameter
         * @param pid the {@code pid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> retrievePartContent(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String mid,
                final String pid) {
            return retrievePartContent(
                    organizationId, harborId, sessionId, mid, pid, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages/{mid}/parts/{pid}/content}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param mid the {@code mid} path parameter
         * @param pid the {@code pid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<BinaryResponse> retrievePartContent(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String mid,
                final String pid,
                final RequestOptions requestOptions) {
            return CodeSessionsMessages.this
                    .exchangeRetrievePartContent(
                            organizationId, harborId, sessionId, mid, pid, requestOptions)
                    .sendRaw();
        }
    }
}
