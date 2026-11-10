// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.NormalizedMessage;
import cloud.hyperfluid.models.PostMessageRequest;
import cloud.hyperfluid.streaming.BinaryResponse;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_agent_chat.sessions.messages} operations, without blocking: each
 * method returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsAgentChatSessionsMessagesAsync {
    private final DevWorkstationsAgentChatSessionsMessages sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsAgentChatSessionsMessagesAsync(
            DevWorkstationsAgentChatSessionsMessages sync) {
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
     * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<NormalizedMessage>> list(final UUID id, final String sid) {
        return list(id, sid, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<NormalizedMessage>> list(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        return sync.exchangeList(id, sid, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param postMessageRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> create(
            final UUID id, final String sid, final PostMessageRequest postMessageRequest) {
        return create(id, sid, postMessageRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param postMessageRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> create(
            final UUID id,
            final String sid,
            final PostMessageRequest postMessageRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(id, sid, postMessageRequest, requestOptions).sendAsync();
    }

    /**
     * {@code GET
     * /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param mid the {@code mid} path parameter
     * @param pid the {@code pid} path parameter
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> retrievePartContent(
            final UUID id, final String sid, final String mid, final String pid) {
        return retrievePartContent(id, sid, mid, pid, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param mid the {@code mid} path parameter
     * @param pid the {@code pid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, streamed as it arrives: close it, once received
     */
    public CompletableFuture<BinaryResponse> retrievePartContent(
            final UUID id,
            final String sid,
            final String mid,
            final String pid,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrievePartContent(id, sid, mid, pid, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NormalizedMessage>>> list(
                final UUID id, final String sid) {
            return list(id, sid, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<NormalizedMessage>>> list(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return sync.exchangeList(id, sid, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param postMessageRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> create(
                final UUID id, final String sid, final PostMessageRequest postMessageRequest) {
            return create(id, sid, postMessageRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param postMessageRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> create(
                final UUID id,
                final String sid,
                final PostMessageRequest postMessageRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(id, sid, postMessageRequest, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET
         * /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param mid the {@code mid} path parameter
         * @param pid the {@code pid} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> retrievePartContent(
                final UUID id, final String sid, final String mid, final String pid) {
            return retrievePartContent(id, sid, mid, pid, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param mid the {@code mid} path parameter
         * @param pid the {@code pid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<BinaryResponse>> retrievePartContent(
                final UUID id,
                final String sid,
                final String mid,
                final String pid,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrievePartContent(id, sid, mid, pid, requestOptions)
                    .sendRawAsync();
        }
    }
}
