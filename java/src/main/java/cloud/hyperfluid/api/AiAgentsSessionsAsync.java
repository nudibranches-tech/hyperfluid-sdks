// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AiAgentSessionTurnsResponse;
import cloud.hyperfluid.models.AiAgentSessionsResponse;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ai_agents.sessions} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AiAgentsSessionsAsync {
    private final AiAgentsSessions sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AiAgentsSessionsAsync(AiAgentsSessions sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentSessionsResponse> list(
            final UUID organizationId, final UUID id) {
        return list(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentSessionsResponse> list(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, id, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentSessionTurnsResponse> retrieve(
            final UUID organizationId, final UUID id, final UUID sessionId) {
        return retrieve(organizationId, id, sessionId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentSessionTurnsResponse> retrieve(
            final UUID organizationId,
            final UUID id,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, id, sessionId, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID id, final UUID sessionId) {
        return delete(organizationId, id, sessionId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId,
            final UUID id,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, id, sessionId, requestOptions).sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentSessionsResponse>> list(
                final UUID organizationId, final UUID id) {
            return list(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentSessionsResponse>> list(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, id, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentSessionTurnsResponse>> retrieve(
                final UUID organizationId, final UUID id, final UUID sessionId) {
            return retrieve(organizationId, id, sessionId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentSessionTurnsResponse>> retrieve(
                final UUID organizationId,
                final UUID id,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, id, sessionId, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID id, final UUID sessionId) {
            return delete(organizationId, id, sessionId, RequestOptions.none());
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId,
                final UUID id,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, id, sessionId, requestOptions)
                    .sendRawAsync();
        }
    }
}
