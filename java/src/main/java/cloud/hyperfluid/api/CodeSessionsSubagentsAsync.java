// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.CodeMessage;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code code.sessions.subagents} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class CodeSessionsSubagentsAsync {
    private final CodeSessionsSubagents sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public CodeSessionsSubagentsAsync(CodeSessionsSubagents sync) {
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
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param subagentId the {@code subagent_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> abort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String subagentId) {
        return abort(organizationId, harborId, sessionId, subagentId, RequestOptions.none());
    }

    /**
     * {@code POST
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param subagentId the {@code subagent_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> abort(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String subagentId,
            final RequestOptions requestOptions) {
        return sync.exchangeAbort(organizationId, harborId, sessionId, subagentId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param subagentId the {@code subagent_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeMessage>> listMessages(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String subagentId) {
        return listMessages(organizationId, harborId, sessionId, subagentId, RequestOptions.none());
    }

    /**
     * {@code GET
     * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param harborId the {@code harbor_id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param subagentId the {@code subagent_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<CodeMessage>> listMessages(
            final UUID organizationId,
            final UUID harborId,
            final UUID sessionId,
            final String subagentId,
            final RequestOptions requestOptions) {
        return sync.exchangeListMessages(
                        organizationId, harborId, sessionId, subagentId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param subagentId the {@code subagent_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> abort(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String subagentId) {
            return abort(organizationId, harborId, sessionId, subagentId, RequestOptions.none());
        }

        /**
         * {@code POST
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param subagentId the {@code subagent_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> abort(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String subagentId,
                final RequestOptions requestOptions) {
            return sync.exchangeAbort(
                            organizationId, harborId, sessionId, subagentId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param subagentId the {@code subagent_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeMessage>>> listMessages(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String subagentId) {
            return listMessages(
                    organizationId, harborId, sessionId, subagentId, RequestOptions.none());
        }

        /**
         * {@code GET
         * /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param harborId the {@code harbor_id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param subagentId the {@code subagent_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<CodeMessage>>> listMessages(
                final UUID organizationId,
                final UUID harborId,
                final UUID sessionId,
                final String subagentId,
                final RequestOptions requestOptions) {
            return sync.exchangeListMessages(
                            organizationId, harborId, sessionId, subagentId, requestOptions)
                    .sendRawAsync();
        }
    }
}
