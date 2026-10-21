// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CreateSessionRequest;
import cloud.hyperfluid.models.CreateSessionResponse;
import cloud.hyperfluid.models.PermissionReplyRequest;
import cloud.hyperfluid.models.SessionSummary;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_agent_chat.sessions} operations, without blocking: each method
 * returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsAgentChatSessionsAsync {
    private final DevWorkstationsAgentChatSessions sync;
    private final WithRawResponse withRawResponse;

    private final DevWorkstationsAgentChatSessionsMessagesAsync messages;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsAgentChatSessionsAsync(DevWorkstationsAgentChatSessions sync) {
        this.sync = sync;
        this.withRawResponse = new WithRawResponse();

        this.messages = new DevWorkstationsAgentChatSessionsMessagesAsync(sync.messages());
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
     * The {@code messages} operations.
     *
     * @return the operations
     */
    public DevWorkstationsAgentChatSessionsMessagesAsync messages() {
        return messages;
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<SessionSummary>> list(final UUID id) {
        return list(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<SessionSummary>> list(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeList(id, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @param createSessionRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<CreateSessionResponse> create(
            final UUID id, final CreateSessionRequest createSessionRequest) {
        return create(id, createSessionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @param createSessionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<CreateSessionResponse> create(
            final UUID id,
            final CreateSessionRequest createSessionRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(id, createSessionRequest, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID id, final String sid) {
        return delete(id, sid, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        return sync.exchangeDelete(id, sid, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> abort(final UUID id, final String sid) {
        return abort(id, sid, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> abort(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        return sync.exchangeAbort(id, sid, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> compact(final UUID id, final String sid) {
        return compact(id, sid, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> compact(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        return sync.exchangeCompact(id, sid, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param rid the {@code rid} path parameter
     * @param permissionReplyRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> replyPermission(
            final UUID id,
            final String sid,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest) {
        return replyPermission(id, sid, rid, permissionReplyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param rid the {@code rid} path parameter
     * @param permissionReplyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> replyPermission(
            final UUID id,
            final String sid,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeReplyPermission(id, sid, rid, permissionReplyRequest, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * The {@code messages} operations.
         *
         * @return the operations
         */
        public DevWorkstationsAgentChatSessionsMessagesAsync.WithRawResponse messages() {
            return DevWorkstationsAgentChatSessionsAsync.this.messages.withRawResponse();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SessionSummary>>> list(final UUID id) {
            return list(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<SessionSummary>>> list(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeList(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @param createSessionRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreateSessionResponse>> create(
                final UUID id, final CreateSessionRequest createSessionRequest) {
            return create(id, createSessionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @param createSessionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<CreateSessionResponse>> create(
                final UUID id,
                final CreateSessionRequest createSessionRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(id, createSessionRequest, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(final UUID id, final String sid) {
            return delete(id, sid, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return sync.exchangeDelete(id, sid, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> abort(final UUID id, final String sid) {
            return abort(id, sid, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> abort(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return sync.exchangeAbort(id, sid, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> compact(final UUID id, final String sid) {
            return compact(id, sid, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> compact(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return sync.exchangeCompact(id, sid, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param rid the {@code rid} path parameter
         * @param permissionReplyRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> replyPermission(
                final UUID id,
                final String sid,
                final String rid,
                final PermissionReplyRequest permissionReplyRequest) {
            return replyPermission(id, sid, rid, permissionReplyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param rid the {@code rid} path parameter
         * @param permissionReplyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> replyPermission(
                final UUID id,
                final String sid,
                final String rid,
                final PermissionReplyRequest permissionReplyRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeReplyPermission(
                            id, sid, rid, permissionReplyRequest, requestOptions)
                    .sendRawAsync();
        }
    }
}
