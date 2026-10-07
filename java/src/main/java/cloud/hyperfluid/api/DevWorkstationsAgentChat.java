// this file is @generated
package cloud.hyperfluid.api;

import cloud.hyperfluid.ApiResponse;
import cloud.hyperfluid.RequestOptions;
import cloud.hyperfluid.internal.HyperfluidHttpClient;
import cloud.hyperfluid.internal.Utils;
import cloud.hyperfluid.models.AgentMode;
import cloud.hyperfluid.models.AgentWorkspaces;
import cloud.hyperfluid.models.CatalogItem;
import cloud.hyperfluid.models.CreateSessionRequest;
import cloud.hyperfluid.models.CreateSessionResponse;
import cloud.hyperfluid.models.ModelOption;
import cloud.hyperfluid.models.NormalizedMessage;
import cloud.hyperfluid.models.PendingPermission;
import cloud.hyperfluid.models.PendingQuestion;
import cloud.hyperfluid.models.PermissionPolicyView;
import cloud.hyperfluid.models.PermissionReplyRequest;
import cloud.hyperfluid.models.PostMessageRequest;
import cloud.hyperfluid.models.QuestionReplyRequest;
import cloud.hyperfluid.models.SessionSummary;
import cloud.hyperfluid.models.SessionWorkspace;
import cloud.hyperfluid.models.SessionWorkspaceRequest;
import cloud.hyperfluid.models.UpdatePermissionPolicyRequest;
import cloud.hyperfluid.models.WorkstationFile;

import com.fasterxml.jackson.core.type.TypeReference;

import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * The {@code dev_workstations_agent_chat} operations, blocking. {@link #withRawResponse()} has the
 * same methods returning the status and headers along with the body.
 */
public final class DevWorkstationsAgentChat {
    private final HyperfluidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public DevWorkstationsAgentChat(HyperfluidHttpClient client) {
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
     * {@code GET /api/dev/workstations/{id}/agent/catalog}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<CatalogItem> listDevWorkstationAgentCatalog(final UUID id) {
        return listDevWorkstationAgentCatalog(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/catalog}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<CatalogItem> listDevWorkstationAgentCatalog(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentCatalog(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<CatalogItem>> exchangeListDevWorkstationAgentCatalog(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/catalog")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(new TypeReference<List<CatalogItem>>() {});
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<WorkstationFile> listDevWorkstationAgentFiles(final UUID id) {
        return listDevWorkstationAgentFiles(
                id,
                DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public List<WorkstationFile> listDevWorkstationAgentFiles(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options) {
        return listDevWorkstationAgentFiles(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<WorkstationFile> listDevWorkstationAgentFiles(
            final UUID id, final RequestOptions requestOptions) {
        return listDevWorkstationAgentFiles(
                id,
                DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/files}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<WorkstationFile> listDevWorkstationAgentFiles(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentFiles(id, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<WorkstationFile>> exchangeListDevWorkstationAgentFiles(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/files");
        String value1 = options.query().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("query", value1);
        }
        String value2 = options.repo().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("repo", value2);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<WorkstationFile>>() {});
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/models}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<ModelOption> listDevWorkstationAgentModels(final UUID id) {
        return listDevWorkstationAgentModels(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/models}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<ModelOption> listDevWorkstationAgentModels(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentModels(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<ModelOption>> exchangeListDevWorkstationAgentModels(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/models")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<ModelOption>>() {});
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/modes}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<AgentMode> listDevWorkstationAgentModes(final UUID id) {
        return listDevWorkstationAgentModes(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/modes}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<AgentMode> listDevWorkstationAgentModes(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentModes(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<AgentMode>> exchangeListDevWorkstationAgentModes(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/modes")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<AgentMode>>() {});
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public PermissionPolicyView retrieveDevWorkstationAgentPermissionPolicy(final UUID id) {
        return retrieveDevWorkstationAgentPermissionPolicy(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PermissionPolicyView retrieveDevWorkstationAgentPermissionPolicy(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeRetrieveDevWorkstationAgentPermissionPolicy(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<PermissionPolicyView>
            exchangeRetrieveDevWorkstationAgentPermissionPolicy(
                    final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/permission-policy")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(PermissionPolicyView.class);
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @param updatePermissionPolicyRequest the request body
     * @return the response body
     */
    public PermissionPolicyView updateDevWorkstationAgentPermissionPolicy(
            final UUID id, final UpdatePermissionPolicyRequest updatePermissionPolicyRequest) {
        return updateDevWorkstationAgentPermissionPolicy(
                id, updatePermissionPolicyRequest, RequestOptions.none());
    }

    /**
     * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
     *
     * @param id the {@code id} path parameter
     * @param updatePermissionPolicyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public PermissionPolicyView updateDevWorkstationAgentPermissionPolicy(
            final UUID id,
            final UpdatePermissionPolicyRequest updatePermissionPolicyRequest,
            final RequestOptions requestOptions) {
        return exchangeUpdateDevWorkstationAgentPermissionPolicy(
                        id, updatePermissionPolicyRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<PermissionPolicyView>
            exchangeUpdateDevWorkstationAgentPermissionPolicy(
                    final UUID id,
                    final UpdatePermissionPolicyRequest updatePermissionPolicyRequest,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(updatePermissionPolicyRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/permission-policy")
                        .build();
        return client.call("PUT", url)
                .json(updatePermissionPolicyRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "502")
                .options(requestOptions)
                .returning(PermissionPolicyView.class);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
     *
     * @param id the {@code id} path parameter
     */
    public void agentPermissionPolicyResetSessionDevWorkstation(final UUID id) {
        agentPermissionPolicyResetSessionDevWorkstation(id, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void agentPermissionPolicyResetSessionDevWorkstation(
            final UUID id, final RequestOptions requestOptions) {
        exchangeAgentPermissionPolicyResetSessionDevWorkstation(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeAgentPermissionPolicyResetSessionDevWorkstation(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/permission-policy/reset-session")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/permissions}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<PendingPermission> listDevWorkstationAgentPermissions(final UUID id) {
        return listDevWorkstationAgentPermissions(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/permissions}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PendingPermission> listDevWorkstationAgentPermissions(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentPermissions(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<PendingPermission>>
            exchangeListDevWorkstationAgentPermissions(
                    final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/permissions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<PendingPermission>>() {});
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/questions}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<PendingQuestion> listDevWorkstationAgentQuestions(final UUID id) {
        return listDevWorkstationAgentQuestions(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/questions}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<PendingQuestion> listDevWorkstationAgentQuestions(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentQuestions(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<PendingQuestion>> exchangeListDevWorkstationAgentQuestions(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/questions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<PendingQuestion>>() {});
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     */
    public void rejectDevWorkstationAgentQuestion(final UUID id, final String rid) {
        rejectDevWorkstationAgentQuestion(id, rid, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void rejectDevWorkstationAgentQuestion(
            final UUID id, final String rid, final RequestOptions requestOptions) {
        exchangeRejectDevWorkstationAgentQuestion(id, rid, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeRejectDevWorkstationAgentQuestion(
            final UUID id, final String rid, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(rid, "rid");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/questions")
                        .addPathSegment(Utils.pathSegment("rid", rid))
                        .addPathSegments("reject")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @param questionReplyRequest the request body
     */
    public void replyDevWorkstationAgentQuestion(
            final UUID id, final String rid, final QuestionReplyRequest questionReplyRequest) {
        replyDevWorkstationAgentQuestion(id, rid, questionReplyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param rid the {@code rid} path parameter
     * @param questionReplyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void replyDevWorkstationAgentQuestion(
            final UUID id,
            final String rid,
            final QuestionReplyRequest questionReplyRequest,
            final RequestOptions requestOptions) {
        exchangeReplyDevWorkstationAgentQuestion(id, rid, questionReplyRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeReplyDevWorkstationAgentQuestion(
            final UUID id,
            final String rid,
            final QuestionReplyRequest questionReplyRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(rid, "rid");
        Objects.requireNonNull(questionReplyRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/questions")
                        .addPathSegment(Utils.pathSegment("rid", rid))
                        .addPathSegments("reply")
                        .build();
        return client.call("POST", url)
                .json(questionReplyRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public List<SessionSummary> listDevWorkstationAgentSessions(final UUID id) {
        return listDevWorkstationAgentSessions(id, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<SessionSummary> listDevWorkstationAgentSessions(
            final UUID id, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentSessions(id, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<SessionSummary>> exchangeListDevWorkstationAgentSessions(
            final UUID id, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<SessionSummary>>() {});
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @param createSessionRequest the request body
     * @return the response body
     */
    public CreateSessionResponse createDevWorkstationAgentSession(
            final UUID id, final CreateSessionRequest createSessionRequest) {
        return createDevWorkstationAgentSession(id, createSessionRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions}.
     *
     * @param id the {@code id} path parameter
     * @param createSessionRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CreateSessionResponse createDevWorkstationAgentSession(
            final UUID id,
            final CreateSessionRequest createSessionRequest,
            final RequestOptions requestOptions) {
        return exchangeCreateDevWorkstationAgentSession(id, createSessionRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<CreateSessionResponse> exchangeCreateDevWorkstationAgentSession(
            final UUID id,
            final CreateSessionRequest createSessionRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(createSessionRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .build();
        return client.call("POST", url)
                .json(createSessionRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "400", "403", "404", "502")
                .options(requestOptions)
                .returning(CreateSessionResponse.class);
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     */
    public void deleteDevWorkstationAgentSession(final UUID id, final String sid) {
        deleteDevWorkstationAgentSession(id, sid, RequestOptions.none());
    }

    /**
     * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void deleteDevWorkstationAgentSession(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        exchangeDeleteDevWorkstationAgentSession(id, sid, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeDeleteDevWorkstationAgentSession(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .build();
        return client.call("DELETE", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     */
    public void abortDevWorkstationAgentSession(final UUID id, final String sid) {
        abortDevWorkstationAgentSession(id, sid, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void abortDevWorkstationAgentSession(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        exchangeAbortDevWorkstationAgentSession(id, sid, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeAbortDevWorkstationAgentSession(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .addPathSegments("abort")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     */
    public void compactDevWorkstationAgentSession(final UUID id, final String sid) {
        compactDevWorkstationAgentSession(id, sid, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     */
    public void compactDevWorkstationAgentSession(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        exchangeCompactDevWorkstationAgentSession(id, sid, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCompactDevWorkstationAgentSession(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .addPathSegments("compact")
                        .build();
        return client.call("POST", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @return the response body
     */
    public List<NormalizedMessage> listDevWorkstationAgentSessionMessages(
            final UUID id, final String sid) {
        return listDevWorkstationAgentSessionMessages(id, sid, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public List<NormalizedMessage> listDevWorkstationAgentSessionMessages(
            final UUID id, final String sid, final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentSessionMessages(id, sid, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<List<NormalizedMessage>>
            exchangeListDevWorkstationAgentSessionMessages(
                    final UUID id, final String sid, final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .addPathSegments("messages")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returning(new TypeReference<List<NormalizedMessage>>() {});
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param postMessageRequest the request body
     */
    public void createDevWorkstationAgentSessionMessage(
            final UUID id, final String sid, final PostMessageRequest postMessageRequest) {
        createDevWorkstationAgentSessionMessage(id, sid, postMessageRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param postMessageRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void createDevWorkstationAgentSessionMessage(
            final UUID id,
            final String sid,
            final PostMessageRequest postMessageRequest,
            final RequestOptions requestOptions) {
        exchangeCreateDevWorkstationAgentSessionMessage(id, sid, postMessageRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeCreateDevWorkstationAgentSessionMessage(
            final UUID id,
            final String sid,
            final PostMessageRequest postMessageRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        Objects.requireNonNull(postMessageRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .addPathSegments("messages")
                        .build();
        return client.call("POST", url)
                .json(postMessageRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET
     * /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param mid the {@code mid} path parameter
     * @param pid the {@code pid} path parameter
     * @return the response body
     */
    public byte[] retrieveDevWorkstationAgentSessionMessagePartContent(
            final UUID id, final String sid, final String mid, final String pid) {
        return retrieveDevWorkstationAgentSessionMessagePartContent(
                id, sid, mid, pid, RequestOptions.none());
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
     * @return the response body
     */
    public byte[] retrieveDevWorkstationAgentSessionMessagePartContent(
            final UUID id,
            final String sid,
            final String mid,
            final String pid,
            final RequestOptions requestOptions) {
        return exchangeRetrieveDevWorkstationAgentSessionMessagePartContent(
                        id, sid, mid, pid, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<byte[]>
            exchangeRetrieveDevWorkstationAgentSessionMessagePartContent(
                    final UUID id,
                    final String sid,
                    final String mid,
                    final String pid,
                    final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        Objects.requireNonNull(mid, "mid");
        Objects.requireNonNull(pid, "pid");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .addPathSegments("messages")
                        .addPathSegment(Utils.pathSegment("mid", mid))
                        .addPathSegments("parts")
                        .addPathSegment(Utils.pathSegment("pid", pid))
                        .addPathSegments("content")
                        .build();
        return client.call("GET", url)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningBytes();
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param rid the {@code rid} path parameter
     * @param permissionReplyRequest the request body
     */
    public void replyDevWorkstationAgentSessionPermission(
            final UUID id,
            final String sid,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest) {
        replyDevWorkstationAgentSessionPermission(
                id, sid, rid, permissionReplyRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
     *
     * @param id the {@code id} path parameter
     * @param sid the {@code sid} path parameter
     * @param rid the {@code rid} path parameter
     * @param permissionReplyRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     */
    public void replyDevWorkstationAgentSessionPermission(
            final UUID id,
            final String sid,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest,
            final RequestOptions requestOptions) {
        exchangeReplyDevWorkstationAgentSessionPermission(
                        id, sid, rid, permissionReplyRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<Void> exchangeReplyDevWorkstationAgentSessionPermission(
            final UUID id,
            final String sid,
            final String rid,
            final PermissionReplyRequest permissionReplyRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sid, "sid");
        Objects.requireNonNull(rid, "rid");
        Objects.requireNonNull(permissionReplyRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/sessions")
                        .addPathSegment(Utils.pathSegment("sid", sid))
                        .addPathSegments("permissions")
                        .addPathSegment(Utils.pathSegment("rid", rid))
                        .addPathSegments("reply")
                        .build();
        return client.call("POST", url)
                .json(permissionReplyRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403", "404", "502")
                .options(requestOptions)
                .returningNothing();
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @return the response body
     */
    public AgentWorkspaces listDevWorkstationAgentWorkspaces(final UUID id) {
        return listDevWorkstationAgentWorkspaces(
                id,
                DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions.none(),
                RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public AgentWorkspaces listDevWorkstationAgentWorkspaces(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions options) {
        return listDevWorkstationAgentWorkspaces(id, options, RequestOptions.none());
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AgentWorkspaces listDevWorkstationAgentWorkspaces(
            final UUID id, final RequestOptions requestOptions) {
        return listDevWorkstationAgentWorkspaces(
                id,
                DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions.none(),
                requestOptions);
    }

    /**
     * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
     *
     * @param id the {@code id} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public AgentWorkspaces listDevWorkstationAgentWorkspaces(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions options,
            final RequestOptions requestOptions) {
        return exchangeListDevWorkstationAgentWorkspaces(id, options, requestOptions).send();
    }

    HyperfluidHttpClient.Exchange<AgentWorkspaces> exchangeListDevWorkstationAgentWorkspaces(
            final UUID id,
            final DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/workspaces");
        String value1 = options.repo().orElse(null);
        if (value1 != null) {
            url.addQueryParameter("repo", value1);
        }
        return client.call("GET", url.build())
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(AgentWorkspaces.class);
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
     *
     * @param id the {@code id} path parameter
     * @param sessionWorkspaceRequest the request body
     * @return the response body
     */
    public SessionWorkspace agentWorkspacesPrepareDevWorkstation(
            final UUID id, final SessionWorkspaceRequest sessionWorkspaceRequest) {
        return agentWorkspacesPrepareDevWorkstation(
                id, sessionWorkspaceRequest, RequestOptions.none());
    }

    /**
     * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
     *
     * @param id the {@code id} path parameter
     * @param sessionWorkspaceRequest the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public SessionWorkspace agentWorkspacesPrepareDevWorkstation(
            final UUID id,
            final SessionWorkspaceRequest sessionWorkspaceRequest,
            final RequestOptions requestOptions) {
        return exchangeAgentWorkspacesPrepareDevWorkstation(
                        id, sessionWorkspaceRequest, requestOptions)
                .send();
    }

    HyperfluidHttpClient.Exchange<SessionWorkspace> exchangeAgentWorkspacesPrepareDevWorkstation(
            final UUID id,
            final SessionWorkspaceRequest sessionWorkspaceRequest,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sessionWorkspaceRequest, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/dev/workstations")
                        .addEncodedPathSegment(
                                Utils.encodedPathSegment(
                                        "id", Utils.encodePathParam("id", id, "simple", false)))
                        .addPathSegments("agent/workspaces/prepare")
                        .build();
        return client.call("POST", url)
                .json(sessionWorkspaceRequest)
                .errors(cloud.hyperfluid.models.ApiErrorBody.class, "403")
                .options(requestOptions)
                .returning(SessionWorkspace.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * {@code GET /api/dev/workstations/{id}/agent/catalog}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<CatalogItem>> listDevWorkstationAgentCatalog(final UUID id) {
            return listDevWorkstationAgentCatalog(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/catalog}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<CatalogItem>> listDevWorkstationAgentCatalog(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentCatalog(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationFile>> listDevWorkstationAgentFiles(final UUID id) {
            return listDevWorkstationAgentFiles(
                    id,
                    DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationFile>> listDevWorkstationAgentFiles(
                final UUID id,
                final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options) {
            return listDevWorkstationAgentFiles(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationFile>> listDevWorkstationAgentFiles(
                final UUID id, final RequestOptions requestOptions) {
            return listDevWorkstationAgentFiles(
                    id,
                    DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/files}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<WorkstationFile>> listDevWorkstationAgentFiles(
                final UUID id,
                final DevWorkstationsAgentChatListDevWorkstationAgentFilesOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentFiles(id, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/models}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelOption>> listDevWorkstationAgentModels(final UUID id) {
            return listDevWorkstationAgentModels(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/models}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<ModelOption>> listDevWorkstationAgentModels(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentModels(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/modes}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<AgentMode>> listDevWorkstationAgentModes(final UUID id) {
            return listDevWorkstationAgentModes(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/modes}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<AgentMode>> listDevWorkstationAgentModes(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentModes(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<PermissionPolicyView> retrieveDevWorkstationAgentPermissionPolicy(
                final UUID id) {
            return retrieveDevWorkstationAgentPermissionPolicy(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PermissionPolicyView> retrieveDevWorkstationAgentPermissionPolicy(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeRetrieveDevWorkstationAgentPermissionPolicy(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @param updatePermissionPolicyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<PermissionPolicyView> updateDevWorkstationAgentPermissionPolicy(
                final UUID id, final UpdatePermissionPolicyRequest updatePermissionPolicyRequest) {
            return updateDevWorkstationAgentPermissionPolicy(
                    id, updatePermissionPolicyRequest, RequestOptions.none());
        }

        /**
         * {@code PUT /api/dev/workstations/{id}/agent/permission-policy}.
         *
         * @param id the {@code id} path parameter
         * @param updatePermissionPolicyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<PermissionPolicyView> updateDevWorkstationAgentPermissionPolicy(
                final UUID id,
                final UpdatePermissionPolicyRequest updatePermissionPolicyRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeUpdateDevWorkstationAgentPermissionPolicy(
                            id, updatePermissionPolicyRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> agentPermissionPolicyResetSessionDevWorkstation(final UUID id) {
            return agentPermissionPolicyResetSessionDevWorkstation(id, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/permission-policy/reset-session}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> agentPermissionPolicyResetSessionDevWorkstation(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeAgentPermissionPolicyResetSessionDevWorkstation(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permissions}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<PendingPermission>> listDevWorkstationAgentPermissions(
                final UUID id) {
            return listDevWorkstationAgentPermissions(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/permissions}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PendingPermission>> listDevWorkstationAgentPermissions(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentPermissions(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/questions}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<PendingQuestion>> listDevWorkstationAgentQuestions(final UUID id) {
            return listDevWorkstationAgentQuestions(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/questions}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<PendingQuestion>> listDevWorkstationAgentQuestions(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentQuestions(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> rejectDevWorkstationAgentQuestion(
                final UUID id, final String rid) {
            return rejectDevWorkstationAgentQuestion(id, rid, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reject}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> rejectDevWorkstationAgentQuestion(
                final UUID id, final String rid, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeRejectDevWorkstationAgentQuestion(id, rid, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @param questionReplyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> replyDevWorkstationAgentQuestion(
                final UUID id, final String rid, final QuestionReplyRequest questionReplyRequest) {
            return replyDevWorkstationAgentQuestion(
                    id, rid, questionReplyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/questions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param rid the {@code rid} path parameter
         * @param questionReplyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> replyDevWorkstationAgentQuestion(
                final UUID id,
                final String rid,
                final QuestionReplyRequest questionReplyRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeReplyDevWorkstationAgentQuestion(
                            id, rid, questionReplyRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<SessionSummary>> listDevWorkstationAgentSessions(final UUID id) {
            return listDevWorkstationAgentSessions(id, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<SessionSummary>> listDevWorkstationAgentSessions(
                final UUID id, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentSessions(id, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @param createSessionRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<CreateSessionResponse> createDevWorkstationAgentSession(
                final UUID id, final CreateSessionRequest createSessionRequest) {
            return createDevWorkstationAgentSession(
                    id, createSessionRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions}.
         *
         * @param id the {@code id} path parameter
         * @param createSessionRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CreateSessionResponse> createDevWorkstationAgentSession(
                final UUID id,
                final CreateSessionRequest createSessionRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeCreateDevWorkstationAgentSession(
                            id, createSessionRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDevWorkstationAgentSession(final UUID id, final String sid) {
            return deleteDevWorkstationAgentSession(id, sid, RequestOptions.none());
        }

        /**
         * {@code DELETE /api/dev/workstations/{id}/agent/sessions/{sid}}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> deleteDevWorkstationAgentSession(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeDeleteDevWorkstationAgentSession(id, sid, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> abortDevWorkstationAgentSession(final UUID id, final String sid) {
            return abortDevWorkstationAgentSession(id, sid, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> abortDevWorkstationAgentSession(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeAbortDevWorkstationAgentSession(id, sid, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Void> compactDevWorkstationAgentSession(
                final UUID id, final String sid) {
            return compactDevWorkstationAgentSession(id, sid, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> compactDevWorkstationAgentSession(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeCompactDevWorkstationAgentSession(id, sid, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<List<NormalizedMessage>> listDevWorkstationAgentSessionMessages(
                final UUID id, final String sid) {
            return listDevWorkstationAgentSessionMessages(id, sid, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<List<NormalizedMessage>> listDevWorkstationAgentSessionMessages(
                final UUID id, final String sid, final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentSessionMessages(id, sid, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param postMessageRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> createDevWorkstationAgentSessionMessage(
                final UUID id, final String sid, final PostMessageRequest postMessageRequest) {
            return createDevWorkstationAgentSessionMessage(
                    id, sid, postMessageRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param postMessageRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> createDevWorkstationAgentSessionMessage(
                final UUID id,
                final String sid,
                final PostMessageRequest postMessageRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeCreateDevWorkstationAgentSessionMessage(
                            id, sid, postMessageRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET
         * /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param mid the {@code mid} path parameter
         * @param pid the {@code pid} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> retrieveDevWorkstationAgentSessionMessagePartContent(
                final UUID id, final String sid, final String mid, final String pid) {
            return retrieveDevWorkstationAgentSessionMessagePartContent(
                    id, sid, mid, pid, RequestOptions.none());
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
         * @return the status, headers and body
         */
        public ApiResponse<byte[]> retrieveDevWorkstationAgentSessionMessagePartContent(
                final UUID id,
                final String sid,
                final String mid,
                final String pid,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeRetrieveDevWorkstationAgentSessionMessagePartContent(
                            id, sid, mid, pid, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param rid the {@code rid} path parameter
         * @param permissionReplyRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<Void> replyDevWorkstationAgentSessionPermission(
                final UUID id,
                final String sid,
                final String rid,
                final PermissionReplyRequest permissionReplyRequest) {
            return replyDevWorkstationAgentSessionPermission(
                    id, sid, rid, permissionReplyRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply}.
         *
         * @param id the {@code id} path parameter
         * @param sid the {@code sid} path parameter
         * @param rid the {@code rid} path parameter
         * @param permissionReplyRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Void> replyDevWorkstationAgentSessionPermission(
                final UUID id,
                final String sid,
                final String rid,
                final PermissionReplyRequest permissionReplyRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeReplyDevWorkstationAgentSessionPermission(
                            id, sid, rid, permissionReplyRequest, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<AgentWorkspaces> listDevWorkstationAgentWorkspaces(final UUID id) {
            return listDevWorkstationAgentWorkspaces(
                    id,
                    DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions.none(),
                    RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<AgentWorkspaces> listDevWorkstationAgentWorkspaces(
                final UUID id,
                final DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions options) {
            return listDevWorkstationAgentWorkspaces(id, options, RequestOptions.none());
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AgentWorkspaces> listDevWorkstationAgentWorkspaces(
                final UUID id, final RequestOptions requestOptions) {
            return listDevWorkstationAgentWorkspaces(
                    id,
                    DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions.none(),
                    requestOptions);
        }

        /**
         * {@code GET /api/dev/workstations/{id}/agent/workspaces}.
         *
         * @param id the {@code id} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<AgentWorkspaces> listDevWorkstationAgentWorkspaces(
                final UUID id,
                final DevWorkstationsAgentChatListDevWorkstationAgentWorkspacesOptions options,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeListDevWorkstationAgentWorkspaces(id, options, requestOptions)
                    .sendRaw();
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
         *
         * @param id the {@code id} path parameter
         * @param sessionWorkspaceRequest the request body
         * @return the status, headers and body
         */
        public ApiResponse<SessionWorkspace> agentWorkspacesPrepareDevWorkstation(
                final UUID id, final SessionWorkspaceRequest sessionWorkspaceRequest) {
            return agentWorkspacesPrepareDevWorkstation(
                    id, sessionWorkspaceRequest, RequestOptions.none());
        }

        /**
         * {@code POST /api/dev/workstations/{id}/agent/workspaces/prepare}.
         *
         * @param id the {@code id} path parameter
         * @param sessionWorkspaceRequest the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<SessionWorkspace> agentWorkspacesPrepareDevWorkstation(
                final UUID id,
                final SessionWorkspaceRequest sessionWorkspaceRequest,
                final RequestOptions requestOptions) {
            return DevWorkstationsAgentChat.this
                    .exchangeAgentWorkspacesPrepareDevWorkstation(
                            id, sessionWorkspaceRequest, requestOptions)
                    .sendRaw();
        }
    }
}
