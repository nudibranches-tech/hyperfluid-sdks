// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.PendingQuestion;
import cloud.hyperfluid.models.QuestionReplyRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code dev_workstations_agent_chat.questions} operations, without blocking: each method
 * returns a {@link CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class DevWorkstationsAgentChatQuestionsAsync {
    private final DevWorkstationsAgentChatQuestions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public DevWorkstationsAgentChatQuestionsAsync(DevWorkstationsAgentChatQuestions sync) {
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
     * {@code GET /api/dev/workstations/{id}/agent/questions}.
     *
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<PendingQuestion>> list(final UUID id) {
        return list(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/questions}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<PendingQuestion>> list(
            final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeList(id, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> reject(final UUID id, final String rid) {
        return reject(id, rid, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> reject(
            final UUID id, final String rid, final RequestOptions requestOptions) {
        return sync.exchangeReject(id, rid, requestOptions).sendAsync();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @param questionReplyRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<Void> reply(
            final UUID id, final String rid, final QuestionReplyRequest questionReplyRequest) {
        return reply(id, rid, questionReplyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @param questionReplyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> reply(
            final UUID id,
            final String rid,
            final QuestionReplyRequest questionReplyRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeReply(id, rid, questionReplyRequest, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/questions}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PendingQuestion>>> list(final UUID id) {
            return list(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/questions}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<PendingQuestion>>> list(
                final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeList(id, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> reject(final UUID id, final String rid) {
            return reject(id, rid, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> reject(
                final UUID id, final String rid, final RequestOptions requestOptions) {
            return sync.exchangeReject(id, rid, requestOptions).sendRawAsync();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @param questionReplyRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> reply(
                final UUID id, final String rid, final QuestionReplyRequest questionReplyRequest) {
            return reply(id, rid, questionReplyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @param questionReplyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> reply(
                final UUID id,
                final String rid,
                final QuestionReplyRequest questionReplyRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeReply(id, rid, questionReplyRequest, requestOptions).sendRawAsync();
        }
    }
}
