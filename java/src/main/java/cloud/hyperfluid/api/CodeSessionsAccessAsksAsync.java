// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AcknowledgeCodeAccessAsksRequest;
import cloud.hyperfluid.models.ApproveCodeAccessAskRequest;
import cloud.hyperfluid.models.CodeAccessAsk;
import cloud.hyperfluid.models.DenyCodeAccessAskRequest;
import cloud.hyperfluid.models.FileCodeAccessAskRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code code.sessions.access_asks} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CodeSessionsAccessAsksAsync {
    private final CodeSessionsAccessAsks sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CodeSessionsAccessAsksAsync(CodeSessionsAccessAsks sync) {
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
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeAccessAsk>> list(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeAccessAsk>> list(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, harborId, sessionId, requestOptions).sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param fileCodeAccessAskRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeAccessAsk>> create(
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
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeAccessAsk>> create(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final FileCodeAccessAskRequest fileCodeAccessAskRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(
                        organizationId,
                        harborId,
                        sessionId,
                        fileCodeAccessAskRequest,
                        requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param acknowledgeCodeAccessAsksRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> acknowledge(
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
     * @return the response body, once received
     */
    public CompletableFuture<Void> acknowledge(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final AcknowledgeCodeAccessAsksRequest acknowledgeCodeAccessAsksRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeAcknowledge(
                        organizationId,
                        harborId,
                        sessionId,
                        acknowledgeCodeAccessAsksRequest,
                        requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeAccessAsk> approve(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeAccessAsk> approve(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID askId,
            final ApproveCodeAccessAskRequest approveCodeAccessAskRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeApprove(
                        organizationId,
                        harborId,
                        sessionId,
                        askId,
                        approveCodeAccessAskRequest,
                        requestOptions)
                .sendAsync();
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeAccessAsk> deny(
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
     * @return the response body, once received
     */
    public CompletableFuture<CodeAccessAsk> deny(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final UUID askId,
            final DenyCodeAccessAskRequest denyCodeAccessAskRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeDeny(
                        organizationId,
                        harborId,
                        sessionId,
                        askId,
                        denyCodeAccessAskRequest,
                        requestOptions)
                .sendAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeAccessAsk>>> list(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeAccessAsk>>> list(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, harborId, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param fileCodeAccessAskRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeAccessAsk>>> create(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeAccessAsk>>> create(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final FileCodeAccessAskRequest fileCodeAccessAskRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(
                            organizationId,
                            harborId,
                            sessionId,
                            fileCodeAccessAskRequest,
                            requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param acknowledgeCodeAccessAsksRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> acknowledge(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> acknowledge(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final AcknowledgeCodeAccessAsksRequest acknowledgeCodeAccessAsksRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeAcknowledge(
                            organizationId,
                            harborId,
                            sessionId,
                            acknowledgeCodeAccessAsksRequest,
                            requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeAccessAsk>> approve(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeAccessAsk>> approve(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID askId,
                final ApproveCodeAccessAskRequest approveCodeAccessAskRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeApprove(
                            organizationId,
                            harborId,
                            sessionId,
                            askId,
                            approveCodeAccessAskRequest,
                            requestOptions)
                    .sendRawAsync();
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeAccessAsk>> deny(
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
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CodeAccessAsk>> deny(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final UUID askId,
                final DenyCodeAccessAskRequest denyCodeAccessAskRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeDeny(
                            organizationId,
                            harborId,
                            sessionId,
                            askId,
                            denyCodeAccessAskRequest,
                            requestOptions)
                    .sendRawAsync();
        }
    }
}
