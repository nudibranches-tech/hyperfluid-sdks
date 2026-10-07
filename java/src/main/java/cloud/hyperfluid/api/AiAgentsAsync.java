// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.models.AiAgentCapabilitiesResponse;
import cloud.hyperfluid.models.AiAgentMailStatsResponse;
import cloud.hyperfluid.models.AiAgentMemoryResponse;
import cloud.hyperfluid.models.AiAgentResponse;
import cloud.hyperfluid.models.AiAgentSessionTurnsResponse;
import cloud.hyperfluid.models.AiAgentSessionsResponse;
import cloud.hyperfluid.models.AskAiAgentRequest;
import cloud.hyperfluid.models.AskAiAgentResponse;
import cloud.hyperfluid.models.CreateAiAgentRequest;
import cloud.hyperfluid.models.UpdateAiAgentRequest;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * The {@code ai_agents} operations, without blocking: each method returns a {@link
 * CompletableFuture}. Obtained from {@code client.async()}.
 */
public final class AiAgentsAsync {
    private final AiAgents sync;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code sync}.
     *
     * @param sync the blocking operations
     */
    public AiAgentsAsync(AiAgents sync) {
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
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<List<AiAgentResponse>> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<List<AiAgentResponse>> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeList(organizationId, requestOptions).sendAsync();
    }

    /**
     * Create an agent, or one of its capabilities.
     *
     * <p>A capability is an agent too: it names its router in <code>subagent_of</code> and what it
     * answers in <code>speciality</code>, and omits everything the platform decides about that
     * capability — its preamble, its tool subset, and the name it is known by, all filled in here
     * (see <code>compose_from_catalogue</code>) so that no client carries a copy of a prompt and
     * two clients cannot create the same capability differently.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createAiAgentRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentResponse> create(
            final UUID organizationId, final CreateAiAgentRequest createAiAgentRequest) {
        return create(organizationId, createAiAgentRequest, RequestOptions.none());
    }

    /**
     * Create an agent, or one of its capabilities.
     *
     * <p>A capability is an agent too: it names its router in <code>subagent_of</code> and what it
     * answers in <code>speciality</code>, and omits everything the platform decides about that
     * capability — its preamble, its tool subset, and the name it is known by, all filled in here
     * (see <code>compose_from_catalogue</code>) so that no client carries a copy of a prompt and
     * two clients cannot create the same capability differently.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param createAiAgentRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentResponse> create(
            final UUID organizationId,
            final CreateAiAgentRequest createAiAgentRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeCreate(organizationId, createAiAgentRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/capabilities}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentCapabilitiesResponse> listCapabilities(
            final UUID organizationId) {
        return listCapabilities(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/capabilities}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentCapabilitiesResponse> listCapabilities(
            final UUID organizationId, final RequestOptions requestOptions) {
        return sync.exchangeListCapabilities(organizationId, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentResponse> retrieve(final UUID organizationId, final UUID id) {
        return retrieve(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentResponse> retrieve(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieve(organizationId, id, requestOptions).sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(final UUID organizationId, final UUID id) {
        return delete(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<Void> delete(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeDelete(organizationId, id, requestOptions).sendAsync();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param updateAiAgentRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentResponse> update(
            final UUID organizationId,
            final UUID id,
            final UpdateAiAgentRequest updateAiAgentRequest) {
        return update(organizationId, id, updateAiAgentRequest, RequestOptions.none());
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param updateAiAgentRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentResponse> update(
            final UUID organizationId,
            final UUID id,
            final UpdateAiAgentRequest updateAiAgentRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeUpdate(organizationId, id, updateAiAgentRequest, requestOptions)
                .sendAsync();
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/ask}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param askAiAgentRequest the request body
     * @return the response body, once received
     */
    public CompletableFuture<AskAiAgentResponse> ask(
            final UUID organizationId, final UUID id, final AskAiAgentRequest askAiAgentRequest) {
        return ask(organizationId, id, askAiAgentRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/ask}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param askAiAgentRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AskAiAgentResponse> ask(
            final UUID organizationId,
            final UUID id,
            final AskAiAgentRequest askAiAgentRequest,
            final RequestOptions requestOptions) {
        return sync.exchangeAsk(organizationId, id, askAiAgentRequest, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/mail-stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentMailStatsResponse> listMailStats(
            final UUID organizationId, final UUID id) {
        return listMailStats(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/mail-stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentMailStatsResponse> listMailStats(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListMailStats(organizationId, id, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/memory}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentMemoryResponse> retrieveMemory(
            final UUID organizationId, final UUID id) {
        return retrieveMemory(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/memory}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentMemoryResponse> retrieveMemory(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeRetrieveMemory(organizationId, id, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentSessionsResponse> listSessions(
            final UUID organizationId, final UUID id) {
        return listSessions(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentSessionsResponse> listSessions(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return sync.exchangeListSessions(organizationId, id, requestOptions).sendAsync();
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<AiAgentSessionTurnsResponse> retrieveSession(
            final UUID organizationId, final UUID id, final UUID sessionId) {
        return retrieveSession(organizationId, id, sessionId, RequestOptions.none());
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
    public CompletableFuture<AiAgentSessionTurnsResponse> retrieveSession(
            final UUID organizationId,
            final UUID id,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeRetrieveSession(organizationId, id, sessionId, requestOptions)
                .sendAsync();
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body, once received
     */
    public CompletableFuture<Void> deleteSession(
            final UUID organizationId, final UUID id, final UUID sessionId) {
        return deleteSession(organizationId, id, sessionId, RequestOptions.none());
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
    public CompletableFuture<Void> deleteSession(
            final UUID organizationId,
            final UUID id,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return sync.exchangeDeleteSession(organizationId, id, sessionId, requestOptions)
                .sendAsync();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AiAgentResponse>>> list(
                final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<List<AiAgentResponse>>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeList(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * Create an agent, or one of its capabilities.
         *
         * <p>A capability is an agent too: it names its router in <code>subagent_of</code> and what
         * it answers in <code>speciality</code>, and omits everything the platform decides about
         * that capability — its preamble, its tool subset, and the name it is known by, all filled
         * in here (see <code>compose_from_catalogue</code>) so that no client carries a copy of a
         * prompt and two clients cannot create the same capability differently.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createAiAgentRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentResponse>> create(
                final UUID organizationId, final CreateAiAgentRequest createAiAgentRequest) {
            return create(organizationId, createAiAgentRequest, RequestOptions.none());
        }

        /**
         * Create an agent, or one of its capabilities.
         *
         * <p>A capability is an agent too: it names its router in <code>subagent_of</code> and what
         * it answers in <code>speciality</code>, and omits everything the platform decides about
         * that capability — its preamble, its tool subset, and the name it is known by, all filled
         * in here (see <code>compose_from_catalogue</code>) so that no client carries a copy of a
         * prompt and two clients cannot create the same capability differently.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param createAiAgentRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentResponse>> create(
                final UUID organizationId,
                final CreateAiAgentRequest createAiAgentRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeCreate(organizationId, createAiAgentRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/capabilities}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentCapabilitiesResponse>> listCapabilities(
                final UUID organizationId) {
            return listCapabilities(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/capabilities}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentCapabilitiesResponse>> listCapabilities(
                final UUID organizationId, final RequestOptions requestOptions) {
            return sync.exchangeListCapabilities(organizationId, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentResponse>> retrieve(
                final UUID organizationId, final UUID id) {
            return retrieve(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentResponse>> retrieve(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieve(organizationId, id, requestOptions).sendRawAsync();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID id) {
            return delete(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<Void>> delete(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeDelete(organizationId, id, requestOptions).sendRawAsync();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param updateAiAgentRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentResponse>> update(
                final UUID organizationId,
                final UUID id,
                final UpdateAiAgentRequest updateAiAgentRequest) {
            return update(organizationId, id, updateAiAgentRequest, RequestOptions.none());
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param updateAiAgentRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentResponse>> update(
                final UUID organizationId,
                final UUID id,
                final UpdateAiAgentRequest updateAiAgentRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeUpdate(organizationId, id, updateAiAgentRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/ask}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param askAiAgentRequest the request body
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AskAiAgentResponse>> ask(
                final UUID organizationId,
                final UUID id,
                final AskAiAgentRequest askAiAgentRequest) {
            return ask(organizationId, id, askAiAgentRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/ask}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param askAiAgentRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AskAiAgentResponse>> ask(
                final UUID organizationId,
                final UUID id,
                final AskAiAgentRequest askAiAgentRequest,
                final RequestOptions requestOptions) {
            return sync.exchangeAsk(organizationId, id, askAiAgentRequest, requestOptions)
                    .sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/mail-stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentMailStatsResponse>> listMailStats(
                final UUID organizationId, final UUID id) {
            return listMailStats(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/mail-stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentMailStatsResponse>> listMailStats(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListMailStats(organizationId, id, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/memory}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentMemoryResponse>> retrieveMemory(
                final UUID organizationId, final UUID id) {
            return retrieveMemory(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/memory}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentMemoryResponse>> retrieveMemory(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeRetrieveMemory(organizationId, id, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentSessionsResponse>> listSessions(
                final UUID organizationId, final UUID id) {
            return listSessions(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentSessionsResponse>> listSessions(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return sync.exchangeListSessions(organizationId, id, requestOptions).sendRawAsync();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body, once received
         */
        public CompletableFuture<ApiResponse<AiAgentSessionTurnsResponse>> retrieveSession(
                final UUID organizationId, final UUID id, final UUID sessionId) {
            return retrieveSession(organizationId, id, sessionId, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<AiAgentSessionTurnsResponse>> retrieveSession(
                final UUID organizationId,
                final UUID id,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeRetrieveSession(organizationId, id, sessionId, requestOptions)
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
        public CompletableFuture<ApiResponse<Void>> deleteSession(
                final UUID organizationId, final UUID id, final UUID sessionId) {
            return deleteSession(organizationId, id, sessionId, RequestOptions.none());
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
        public CompletableFuture<ApiResponse<Void>> deleteSession(
                final UUID organizationId,
                final UUID id,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return sync.exchangeDeleteSession(organizationId, id, sessionId, requestOptions)
                    .sendRawAsync();
        }
    }
}
