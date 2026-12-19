// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AcknowledgeCodeAccessAsksRequest;
import cloud.hyperfluid.models.ApproveCodeAccessAskRequest;
import cloud.hyperfluid.models.CodeAccessAsk;
import cloud.hyperfluid.models.DenyCodeAccessAskRequest;
import cloud.hyperfluid.models.FileCodeAccessAskRequest;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code code.sessions.access_asks} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class CodeSessionsAccessAsks {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public CodeSessionsAccessAsks(HyperfluidHttpClient client) {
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
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public List<CodeAccessAsk> list(
            final UUID organizationId, final UUID harborId, final UUID sessionId) {
        return list(organizationId, harborId, sessionId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<CodeAccessAsk> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeList(organizationId, harborId, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<CodeAccessAsk>> exchangeList(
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
                        .addPathSegments("access-asks")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(new TypeReference<List<CodeAccessAsk>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param fileCodeAccessAskRequest the request body
     * @return the response body
     */
    public List<CodeAccessAsk> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final FileCodeAccessAskRequest fileCodeAccessAskRequest) {
        return create(
                organizationId,
                harborId,
                sessionId,
                fileCodeAccessAskRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param fileCodeAccessAskRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<CodeAccessAsk> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final FileCodeAccessAskRequest fileCodeAccessAskRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(
                        organizationId,
                        harborId,
                        sessionId,
                        fileCodeAccessAskRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<List<CodeAccessAsk>> exchangeCreate(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final FileCodeAccessAskRequest fileCodeAccessAskRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(fileCodeAccessAskRequest, "body");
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
                        .addPathSegments("access-asks")
                        .build();
        return client.call("POST", url)
                .json(fileCodeAccessAskRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "409")
                .options(requestOptions)
                .returning(new TypeReference<List<CodeAccessAsk>>() {});
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param acknowledgeCodeAccessAsksRequest the request body
     */
    public void acknowledge(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final AcknowledgeCodeAccessAsksRequest acknowledgeCodeAccessAsksRequest) {
        acknowledge(
                organizationId,
                harborId,
                sessionId,
                acknowledgeCodeAccessAsksRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param acknowledgeCodeAccessAsksRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void acknowledge(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final AcknowledgeCodeAccessAsksRequest acknowledgeCodeAccessAsksRequest,
            final RequestOptions requestOptions) {
        exchangeAcknowledge(
                        organizationId,
                        harborId,
                        sessionId,
                        acknowledgeCodeAccessAsksRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeAcknowledge(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final AcknowledgeCodeAccessAsksRequest acknowledgeCodeAccessAsksRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(acknowledgeCodeAccessAsksRequest, "body");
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
                        .addPathSegments("access-asks/acknowledge")
                        .build();
        return client.call("POST", url)
                .json(acknowledgeCodeAccessAsksRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param askId the {@code ask_id} path parameter
     * @param approveCodeAccessAskRequest the request body
     * @return the response body
     */
    public CodeAccessAsk approve(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID askId,
            final ApproveCodeAccessAskRequest approveCodeAccessAskRequest) {
        return approve(
                organizationId,
                harborId,
                sessionId,
                askId,
                approveCodeAccessAskRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param askId the {@code ask_id} path parameter
     * @param approveCodeAccessAskRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CodeAccessAsk approve(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID askId,
            final ApproveCodeAccessAskRequest approveCodeAccessAskRequest,
            final RequestOptions requestOptions) {
        return exchangeApprove(
                        organizationId,
                        harborId,
                        sessionId,
                        askId,
                        approveCodeAccessAskRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeAccessAsk> exchangeApprove(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID askId,
            final ApproveCodeAccessAskRequest approveCodeAccessAskRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(askId, "ask_id");
        Objects.requireNonNull(approveCodeAccessAskRequest, "body");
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
                        .addPathSegments("access-asks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "ask_id",
                                        Utils.encodePathParam("ask_id", askId, "simple", false)))
                        .addPathSegments("approve")
                        .build();
        return client.call("POST", url)
                .json(approveCodeAccessAskRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "409")
                .options(requestOptions)
                .returning(CodeAccessAsk.class);
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param askId the {@code ask_id} path parameter
     * @param denyCodeAccessAskRequest the request body
     * @return the response body
     */
    public CodeAccessAsk deny(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID askId,
            final DenyCodeAccessAskRequest denyCodeAccessAskRequest) {
        return deny(
                organizationId,
                harborId,
                sessionId,
                askId,
                denyCodeAccessAskRequest,
                RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param askId the {@code ask_id} path parameter
     * @param denyCodeAccessAskRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CodeAccessAsk deny(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID askId,
            final DenyCodeAccessAskRequest denyCodeAccessAskRequest,
            final RequestOptions requestOptions) {
        return exchangeDeny(
                        organizationId,
                        harborId,
                        sessionId,
                        askId,
                        denyCodeAccessAskRequest,
                        requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CodeAccessAsk> exchangeDeny(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID askId,
            final DenyCodeAccessAskRequest denyCodeAccessAskRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(harborId, "harbor_id");
        Objects.requireNonNull(sessionId, "session_id");
        Objects.requireNonNull(askId, "ask_id");
        Objects.requireNonNull(denyCodeAccessAskRequest, "body");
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
                        .addPathSegments("access-asks")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "ask_id",
                                        Utils.encodePathParam("ask_id", askId, "simple", false)))
                        .addPathSegments("deny")
                        .build();
        return client.call("POST", url)
                .json(denyCodeAccessAskRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(CodeAccessAsk.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeAccessAsk>> list(
                final UUID organizationId, final UUID harborId, final UUID sessionId) {
            return list(organizationId, harborId, sessionId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeAccessAsk>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return CodeSessionsAccessAsks.this
                    .exchangeList(organizationId, harborId, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param fileCodeAccessAskRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeAccessAsk>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final FileCodeAccessAskRequest fileCodeAccessAskRequest) {
            return create(
                    organizationId,
                    harborId,
                    sessionId,
                    fileCodeAccessAskRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param fileCodeAccessAskRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<CodeAccessAsk>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final FileCodeAccessAskRequest fileCodeAccessAskRequest,
                final RequestOptions requestOptions) {
            return CodeSessionsAccessAsks.this
                    .exchangeCreate(
                            organizationId,
                            harborId,
                            sessionId,
                            fileCodeAccessAskRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param acknowledgeCodeAccessAsksRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> acknowledge(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final AcknowledgeCodeAccessAsksRequest acknowledgeCodeAccessAsksRequest) {
            return acknowledge(
                    organizationId,
                    harborId,
                    sessionId,
                    acknowledgeCodeAccessAsksRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param acknowledgeCodeAccessAsksRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> acknowledge(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final AcknowledgeCodeAccessAsksRequest acknowledgeCodeAccessAsksRequest,
                final RequestOptions requestOptions) {
            return CodeSessionsAccessAsks.this
                    .exchangeAcknowledge(
                            organizationId,
                            harborId,
                            sessionId,
                            acknowledgeCodeAccessAsksRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param askId the {@code ask_id} path parameter
         * @param approveCodeAccessAskRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CodeAccessAsk> approve(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID askId,
                final ApproveCodeAccessAskRequest approveCodeAccessAskRequest) {
            return approve(
                    organizationId,
                    harborId,
                    sessionId,
                    askId,
                    approveCodeAccessAskRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param askId the {@code ask_id} path parameter
         * @param approveCodeAccessAskRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CodeAccessAsk> approve(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID askId,
                final ApproveCodeAccessAskRequest approveCodeAccessAskRequest,
                final RequestOptions requestOptions) {
            return CodeSessionsAccessAsks.this
                    .exchangeApprove(
                            organizationId,
                            harborId,
                            sessionId,
                            askId,
                            approveCodeAccessAskRequest,
                            requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param askId the {@code ask_id} path parameter
         * @param denyCodeAccessAskRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CodeAccessAsk> deny(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID askId,
                final DenyCodeAccessAskRequest denyCodeAccessAskRequest) {
            return deny(
                    organizationId,
                    harborId,
                    sessionId,
                    askId,
                    denyCodeAccessAskRequest,
                    RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param askId the {@code ask_id} path parameter
         * @param denyCodeAccessAskRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CodeAccessAsk> deny(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID askId,
                final DenyCodeAccessAskRequest denyCodeAccessAskRequest,
                final RequestOptions requestOptions) {
            return CodeSessionsAccessAsks.this
                    .exchangeDeny(
                            organizationId,
                            harborId,
                            sessionId,
                            askId,
                            denyCodeAccessAskRequest,
                            requestOptions)
                    .sendRaw();
        }
    }
}
