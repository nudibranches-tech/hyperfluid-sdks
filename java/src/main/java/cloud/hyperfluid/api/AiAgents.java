// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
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

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code ai_agents} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class AiAgents {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public AiAgents(HyperfluidHttpClient client) {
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
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public List<AiAgentResponse> list(final UUID organizationId) {
        return list(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AiAgentResponse> list(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeList(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AiAgentResponse>> exchangeList(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("ai-agents")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "500")
                .options(requestOptions)
                .returning(new TypeReference<List<AiAgentResponse>>() {});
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
     * @return the response body
     */
    public AiAgentResponse create(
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
     * @return the response body
     */
    public AiAgentResponse create(
            final UUID organizationId,
            final CreateAiAgentRequest createAiAgentRequest,
            final RequestOptions requestOptions) {
        return exchangeCreate(organizationId, createAiAgentRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentResponse> exchangeCreate(
            final UUID organizationId,
            final CreateAiAgentRequest createAiAgentRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(createAiAgentRequest, "body");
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
                        .addPathSegments("ai-agents")
                        .build();
        return client.call("POST", url)
                .json(createAiAgentRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "500")
                .options(requestOptions)
                .returning(AiAgentResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/capabilities}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @return the response body
     */
    public AiAgentCapabilitiesResponse listCapabilities(final UUID organizationId) {
        return listCapabilities(organizationId, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/capabilities}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentCapabilitiesResponse listCapabilities(
            final UUID organizationId, final RequestOptions requestOptions) {
        return exchangeListCapabilities(organizationId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentCapabilitiesResponse> exchangeListCapabilities(
            final UUID organizationId, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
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
                        .addPathSegments("ai-agents/capabilities")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returning(AiAgentCapabilitiesResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AiAgentResponse retrieve(final UUID organizationId, final UUID id) {
        return retrieve(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentResponse retrieve(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeRetrieve(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentResponse> exchangeRetrieve(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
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
                        .addPathSegments("ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "500")
                .options(requestOptions)
                .returning(AiAgentResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     */
    public void delete(final UUID organizationId, final UUID id) {
        delete(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void delete(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        exchangeDelete(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDelete(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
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
                        .addPathSegments("ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param updateAiAgentRequest the request body
     * @return the response body
     */
    public AiAgentResponse update(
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
     * @return the response body
     */
    public AiAgentResponse update(
            final UUID organizationId,
            final UUID id,
            final UpdateAiAgentRequest updateAiAgentRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdate(organizationId, id, updateAiAgentRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentResponse> exchangeUpdate(
            final UUID organizationId,
            final UUID id,
            final UpdateAiAgentRequest updateAiAgentRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updateAiAgentRequest, "body");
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
                        .addPathSegments("ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .build();
        return client.call("PATCH", url)
                .json(updateAiAgentRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "500")
                .options(requestOptions)
                .returning(AiAgentResponse.class);
    }

    /**
     * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/ask}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param askAiAgentRequest the request body
     * @return the response body
     */
    public AskAiAgentResponse ask(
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
     * @return the response body
     */
    public AskAiAgentResponse ask(
            final UUID organizationId,
            final UUID id,
            final AskAiAgentRequest askAiAgentRequest,
            final RequestOptions requestOptions) {
        return exchangeAsk(organizationId, id, askAiAgentRequest, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AskAiAgentResponse> exchangeAsk(
            final UUID organizationId,
            final UUID id,
            final AskAiAgentRequest askAiAgentRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(askAiAgentRequest, "body");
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
                        .addPathSegments("ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("ask")
                        .build();
        return client.call("POST", url)
                .json(askAiAgentRequest)
                .errors(
                        cloud.hyperfluid.models.ApiErrorBody.class,
                        "400",
                        "403",
                        "404",
                        "409",
                        "502")
                .options(requestOptions)
                .returning(AskAiAgentResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/mail-stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AiAgentMailStatsResponse listMailStats(final UUID organizationId, final UUID id) {
        return listMailStats(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/mail-stats}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentMailStatsResponse listMailStats(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeListMailStats(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentMailStatsResponse> exchangeListMailStats(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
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
                        .addPathSegments("ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("mail-stats")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returning(AiAgentMailStatsResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/memory}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AiAgentMemoryResponse retrieveMemory(final UUID organizationId, final UUID id) {
        return retrieveMemory(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/memory}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentMemoryResponse retrieveMemory(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeRetrieveMemory(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentMemoryResponse> exchangeRetrieveMemory(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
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
                        .addPathSegments("ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("memory")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "500")
                .options(requestOptions)
                .returning(AiAgentMemoryResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AiAgentSessionsResponse listSessions(final UUID organizationId, final UUID id) {
        return listSessions(organizationId, id, RequestOptions.none());
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AiAgentSessionsResponse listSessions(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        return exchangeListSessions(organizationId, id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentSessionsResponse> exchangeListSessions(
            final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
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
                        .addPathSegments("ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("sessions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409", "503")
                .options(requestOptions)
                .returning(AiAgentSessionsResponse.class);
    }

    /**
     * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @return the response body
     */
    public AiAgentSessionTurnsResponse retrieveSession(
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
     * @return the response body
     */
    public AiAgentSessionTurnsResponse retrieveSession(
            final UUID organizationId,
            final UUID id,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        return exchangeRetrieveSession(organizationId, id, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AiAgentSessionTurnsResponse> exchangeRetrieveSession(
            final UUID organizationId,
            final UUID id,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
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
                        .addPathSegments("ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returning(AiAgentSessionTurnsResponse.class);
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param sessionId the {@code session_id} path parameter
     */
    public void deleteSession(final UUID organizationId, final UUID id, final UUID sessionId) {
        deleteSession(organizationId, id, sessionId, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
     *
     * @param organizationId the {@code organization_id} path parameter
     * @param id the {@code id} path parameter
     * @param sessionId the {@code session_id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteSession(
            final UUID organizationId,
            final UUID id,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        exchangeDeleteSession(organizationId, id, sessionId, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteSession(
            final UUID organizationId,
            final UUID id,
            final UUID sessionId,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(organizationId, "organization_id");
        Objects.requireNonNull(id, "id");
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
                        .addPathSegments("ai-agents")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("sessions")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "session_id",
                                        Utils.encodePathParam(
                                                "session_id", sessionId, "simple", false)))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "409")
                .options(requestOptions)
                .returningNothing();
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AiAgentResponse>> list(final UUID organizationId) {
            return list(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AiAgentResponse>> list(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AiAgents.this.exchangeList(organizationId, requestOptions).sendRaw();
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
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentResponse> create(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentResponse> create(
                final UUID organizationId,
                final CreateAiAgentRequest createAiAgentRequest,
                final RequestOptions requestOptions) {
            return AiAgents.this
                    .exchangeCreate(organizationId, createAiAgentRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/capabilities}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentCapabilitiesResponse> listCapabilities(
                final UUID organizationId) {
            return listCapabilities(organizationId, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/capabilities}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentCapabilitiesResponse> listCapabilities(
                final UUID organizationId, final RequestOptions requestOptions) {
            return AiAgents.this.exchangeListCapabilities(organizationId, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentResponse> retrieve(final UUID organizationId, final UUID id) {
            return retrieve(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentResponse> retrieve(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return AiAgents.this.exchangeRetrieve(organizationId, id, requestOptions).sendRaw();
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(final UUID organizationId, final UUID id) {
            return delete(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> delete(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return AiAgents.this.exchangeDelete(organizationId, id, requestOptions).sendRaw();
        }

        /**
         * {@code PATCH /api/v1/organizations/{organization_id}/ai-agents/{id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param updateAiAgentRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentResponse> update(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentResponse> update(
                final UUID organizationId,
                final UUID id,
                final UpdateAiAgentRequest updateAiAgentRequest,
                final RequestOptions requestOptions) {
            return AiAgents.this
                    .exchangeUpdate(organizationId, id, updateAiAgentRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/v1/organizations/{organization_id}/ai-agents/{id}/ask}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param askAiAgentRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<AskAiAgentResponse> ask(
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
         * @return the status, headers and body
         */
        public ApiResponse<AskAiAgentResponse> ask(
                final UUID organizationId,
                final UUID id,
                final AskAiAgentRequest askAiAgentRequest,
                final RequestOptions requestOptions) {
            return AiAgents.this
                    .exchangeAsk(organizationId, id, askAiAgentRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/mail-stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentMailStatsResponse> listMailStats(
                final UUID organizationId, final UUID id) {
            return listMailStats(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/mail-stats}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentMailStatsResponse> listMailStats(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return AiAgents.this
                    .exchangeListMailStats(organizationId, id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/memory}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentMemoryResponse> retrieveMemory(
                final UUID organizationId, final UUID id) {
            return retrieveMemory(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/memory}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentMemoryResponse> retrieveMemory(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return AiAgents.this
                    .exchangeRetrieveMemory(organizationId, id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentSessionsResponse> listSessions(
                final UUID organizationId, final UUID id) {
            return listSessions(organizationId, id, RequestOptions.none());
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentSessionsResponse> listSessions(
                final UUID organizationId, final UUID id, final RequestOptions requestOptions) {
            return AiAgents.this.exchangeListSessions(organizationId, id, requestOptions).sendRaw();
        }

        /**
         * {@code GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentSessionTurnsResponse> retrieveSession(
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
         * @return the status, headers and body
         */
        public ApiResponse<AiAgentSessionTurnsResponse> retrieveSession(
                final UUID organizationId,
                final UUID id,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return AiAgents.this
                    .exchangeRetrieveSession(organizationId, id, sessionId, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE
         * /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}}.
         *
         * @param organizationId the {@code organization_id} path parameter
         * @param id the {@code id} path parameter
         * @param sessionId the {@code session_id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteSession(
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
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteSession(
                final UUID organizationId,
                final UUID id,
                final UUID sessionId,
                final RequestOptions requestOptions) {
            return AiAgents.this
                    .exchangeDeleteSession(organizationId, id, sessionId, requestOptions)
                    .sendRaw();
        }
    }
}
